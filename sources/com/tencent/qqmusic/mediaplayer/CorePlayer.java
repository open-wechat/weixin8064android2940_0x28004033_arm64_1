package com.tencent.qqmusic.mediaplayer;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import com.tencent.qqmusic.mediaplayer.codec.BaseDecoder;
import com.tencent.qqmusic.mediaplayer.perf.PerformanceTracer;
import com.tencent.qqmusic.mediaplayer.seektable.NativeSeekTable;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import com.tencent.tav.core.AssetExtension;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
class CorePlayer implements Runnable, BaseDecodeDataComponent.HandleDecodeDataCallback {
    private static final AtomicInteger PLAYER_ID_CREATOR = new AtomicInteger(0);
    private static final String TAG = "CorePlayer";
    final List<IAudioListener> mAudioEffectList;
    private final PlayerCallback mCallback;
    private IDataSource mDataSource;
    private final BaseDecoder mDecoder;
    private final Handler mEventHandler;
    private final QMThreadExecutor mExecutor;
    protected AudioInformation mInformation;
    volatile boolean mIsExit;
    private INativeDataSource mNativeDataSource;
    private BaseDecodeDataComponent mPcmCompnent;
    private String mPlayPath;
    private int mPlayerID;
    private int mPlayerMode;
    private Float mSpeedToSet;
    private final PlayerStateRunner mStateRunner;
    final List<IAudioListener> mTerminalAudioEffectList;
    private String mThreadName;
    private PerformanceTracer performanceTracer;
    private int mTargetBitDepth = 2;
    private boolean mIsAudioEffectParamPrepared = false;

    public CorePlayer(IDataSource iDataSource, INativeDataSource iNativeDataSource, PlayerCallback playerCallback, Looper looper, BaseDecoder baseDecoder, QMThreadExecutor qMThreadExecutor) {
        PlayerStateRunner playerStateRunner = new PlayerStateRunner(0);
        this.mStateRunner = playerStateRunner;
        this.mPlayerID = PLAYER_ID_CREATOR.addAndGet(1);
        this.mAudioEffectList = new CopyOnWriteArrayList();
        this.mTerminalAudioEffectList = new CopyOnWriteArrayList();
        this.mSpeedToSet = null;
        this.mThreadName = "Unnamed";
        this.mPlayerMode = 0;
        this.mIsExit = false;
        this.performanceTracer = null;
        this.mPlayPath = null;
        if (iDataSource != null && iNativeDataSource != null) {
            throw new IllegalArgumentException("you can't set IDataSource and INativeDataSource at the same time!");
        }
        if (iDataSource == null && iNativeDataSource == null) {
            throw new IllegalArgumentException("at least on data source is required!");
        }
        this.mEventHandler = new Handler(looper);
        this.mDecoder = baseDecoder;
        this.mDataSource = iDataSource;
        this.mNativeDataSource = iNativeDataSource;
        this.mCallback = playerCallback;
        playerStateRunner.transfer(1);
        this.mExecutor = qMThreadExecutor;
    }

    private String axiliary(String str) {
        return "ID: " + this.mPlayerID + ". " + str;
    }

    private void callExceptionCallback(int i16, int i17) {
        callExceptionCallback(i16, i17, 0);
    }

    private void decodeEndOrFailed(int i16, int i17) {
        Logger.d(TAG, axiliary("decodeEndOrFailed"));
        try {
            if (this.mPcmCompnent == null) {
                Logger.e(TAG, axiliary("mPcmCompnent null! Exiting"));
                return;
            }
            if (this.mInformation != null) {
                Logger.i(TAG, axiliary(String.format("current: %d, duration: %d, isExit: %b, decodeSucc: %b", Long.valueOf(this.mDecoder.getCurrentTime()), Long.valueOf(this.mInformation.getDuration()), Boolean.valueOf(this.mIsExit), Boolean.valueOf(this.mPcmCompnent.hasDecodeDataSuccess()))));
                i16 &= this.mDecoder.getErrorCodeMask();
            }
            int i18 = 68;
            if (!this.mIsExit && this.mPcmCompnent.hasDecodeDataSuccess()) {
                if (getCurPositionByDecoder() >= getDuration() - 5000) {
                    if (i17 == 92) {
                        Logger.i(TAG, axiliary("Decode ended! Exiting."));
                        this.mStateRunner.transfer(7);
                        return;
                    }
                    return;
                }
                Logger.e(TAG, axiliary("Decode failed! Exiting."));
                if (TextUtils.isEmpty(this.mPlayPath) || !isPathExternalStorage(this.mPlayPath)) {
                    i18 = 67;
                }
                callExceptionCallback(i17, i18, i16);
                this.mStateRunner.transfer(6);
                return;
            }
            Logger.i(TAG, axiliary("\u4e0d\u7559\u75d5\u8ff9\u7684\u9000\u51fa \u65f6\u673a\uff1a\u89e3\u7801\u65f6\u9000\u51fa  step = 4"));
            exitNotCallback();
            this.mStateRunner.transfer(9);
            if (TextUtils.isEmpty(this.mPlayPath) || !isPathExternalStorage(this.mPlayPath)) {
                i18 = 67;
            }
            callExceptionCallback(i17, i18, i16);
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
        }
    }

    private void exitNotCallback() {
        Logger.i(TAG, axiliary("exitNotCallback"));
        this.mIsExit = true;
    }

    private boolean isPathExternalStorage(String str) {
        return (str.contains("emulated/0") || str.contains("sdcard0")) ? false : true;
    }

    public void addAudioListener(IAudioListener iAudioListener) {
        long jOnPlayerReady;
        if (iAudioListener.isTerminal()) {
            if (!this.mTerminalAudioEffectList.contains(iAudioListener)) {
                this.mTerminalAudioEffectList.add(iAudioListener);
                Logger.i(TAG, "[addAudioListener] terminal audio added: " + iAudioListener);
            }
        } else if (!this.mAudioEffectList.contains(iAudioListener)) {
            this.mAudioEffectList.add(iAudioListener);
            Logger.i(TAG, "[addAudioListener] audio added: " + iAudioListener);
        }
        if (!this.mIsAudioEffectParamPrepared) {
            Logger.i(TAG, "[addAudioListener] audio information not ready. init will be delayed.");
            return;
        }
        try {
            jOnPlayerReady = iAudioListener.onPlayerReady(this.mTargetBitDepth, this.mInformation, getCurPosition());
        } catch (Throwable th6) {
            Logger.e(TAG, "[addAudioListener] failed to init audio: " + iAudioListener, th6);
            jOnPlayerReady = 0L;
        }
        if (jOnPlayerReady != 0) {
            Logger.e(TAG, "[addAudioListener] failed to init audio %s, ret: %d", iAudioListener, Long.valueOf(jOnPlayerReady));
        }
    }

    public void changePlayThreadPriorityImmediately() {
        Logger.d(TAG, axiliary("changePlayThreadPriorityImmediately"));
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return;
        }
        baseDecodeDataComponent.changePlayThreadPriorityImmediately();
    }

    public SeekTable createSeekTable() {
        BaseDecoder baseDecoder = this.mDecoder;
        if (baseDecoder != null) {
            return new NativeSeekTable(baseDecoder);
        }
        throw new IllegalStateException("please setDataSource before creating seek table!");
    }

    public void flush() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.flush();
        }
    }

    public long getCurPosition() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return 0L;
        }
        return baseDecodeDataComponent.getCurPosition();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public long getCurPositionByDecoder() {
        try {
            return this.mDecoder.getCurrentTime();
        } catch (SoNotFindException e16) {
            Logger.e(TAG, e16);
            return 0L;
        } catch (Throwable th6) {
            Logger.e(TAG, "Strange Exception!", th6);
            return 0L;
        }
    }

    public AudioInformation getCurrentAudioInformation() {
        return this.mInformation;
    }

    public long getDuration() {
        AudioInformation audioInformation = this.mInformation;
        if (audioInformation == null) {
            return 0L;
        }
        try {
            return audioInformation.getDuration();
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
            return 0L;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public long getMinPcmBufferSize() {
        return this.mDecoder.getMinBufferSize();
    }

    public int getPlayerMode() {
        return this.mPlayerMode;
    }

    public int getPlayerState() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return 0;
        }
        return baseDecodeDataComponent.getPlayerState();
    }

    public int getSessionId() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            return baseDecodeDataComponent.getSessionId();
        }
        return 0;
    }

    public float getSpeed() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            return baseDecodeDataComponent.getSpeed();
        }
        Float f16 = this.mSpeedToSet;
        if (f16 != null) {
            return f16.floatValue();
        }
        return 1.0f;
    }

    public synchronized boolean hasDecodeData() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return false;
        }
        return baseDecodeDataComponent.hasDecodeData();
    }

    public synchronized boolean hasDecodeDataSuccess() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return false;
        }
        return baseDecodeDataComponent.hasDecodeDataSuccess();
    }

    public boolean isInit() {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return false;
        }
        return baseDecodeDataComponent.isInit();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public void onAudioTrackChanged(AudioTrack audioTrack) {
        this.mDecoder.setAudioTrack(audioTrack);
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public void onPullDecodeDataEndOrFailed(int i16, int i17) {
        decodeEndOrFailed(i16, i17);
    }

    public void pause(boolean z16) {
        Logger.i(TAG, axiliary("pause"));
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return;
        }
        baseDecodeDataComponent.pause(z16);
    }

    public void play() {
        Logger.i(TAG, axiliary(AssetExtension.SCENE_PLAY));
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            return;
        }
        baseDecodeDataComponent.play();
    }

    public void prepare() {
        Logger.i(TAG, axiliary("prepare"));
        this.mStateRunner.transfer(3);
        this.mExecutor.execute(this, null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public int pullDecodeData(int i16, byte[] bArr) {
        return this.mDecoder.decodeData(i16, bArr);
    }

    public void release() {
        Logger.i(TAG, axiliary("release"));
        this.mEventHandler.removeCallbacksAndMessages(null);
        exitNotCallback();
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.releaseNotify();
        }
        this.mStateRunner.transfer(8);
    }

    public void removeAudioListener(IAudioListener iAudioListener) {
        if (this.mAudioEffectList.remove(iAudioListener)) {
            Logger.i(TAG, "[removeAudioListener] audio removed: " + iAudioListener);
        }
        if (this.mTerminalAudioEffectList.remove(iAudioListener)) {
            Logger.i(TAG, "[removeAudioListener] terminal audio removed: " + iAudioListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0225  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [int] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1161
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.CorePlayer.run():void");
    }

    public void seek(int i16) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.seek(i16);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent.HandleDecodeDataCallback
    public int seekTo(int i16) {
        return this.mDecoder.seekTo(i16);
    }

    public void setAudioStreamType(int i16) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.setAudioStreamType(i16);
        }
    }

    public void setLeastCommonMultiple(int i16) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.setLeastCommonMultiple(i16);
        }
    }

    public void setPlayPath(String str) {
        this.mPlayPath = str;
    }

    public void setPlayerMode(int i16) {
        this.mPlayerMode = i16;
    }

    public void setSpeed(float f16) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            this.mSpeedToSet = Float.valueOf(f16);
        } else {
            baseDecodeDataComponent.setSpeed(f16);
        }
    }

    public void setThreadName(String str) {
        this.mThreadName = str;
    }

    public void setVolume(float f16, float f17) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.setVolume(f16, f17);
        }
    }

    public void setVolumeForHuawei(float f16, float f17) {
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent != null) {
            baseDecodeDataComponent.setVolumeForHuawei(f16, f17);
        }
    }

    public void stop() {
        Logger.i(TAG, axiliary("stop"));
        BaseDecodeDataComponent baseDecodeDataComponent = this.mPcmCompnent;
        if (baseDecodeDataComponent == null) {
            exitNotCallback();
        } else {
            baseDecodeDataComponent.stop();
        }
    }

    private void callExceptionCallback(int i16, int i17, int i18) {
        this.mCallback.playerException(this, i16, i17, i18);
    }

    public class AudioListenerDelegate implements IAudioListener {
        private final boolean mIsTerminal;

        public AudioListenerDelegate(boolean z16) {
            this.mIsTerminal = z16;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public long getActualTime(long j16) {
            Iterator<IAudioListener> it = getAudioListeners().iterator();
            while (it.hasNext()) {
                j16 = it.next().getActualTime(j16);
            }
            return j16;
        }

        public List<IAudioListener> getAudioListeners() {
            return this.mIsTerminal ? CorePlayer.this.mTerminalAudioEffectList : CorePlayer.this.mAudioEffectList;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public boolean isEnabled() {
            Iterator<IAudioListener> it = getAudioListeners().iterator();
            while (it.hasNext()) {
                if (it.next().isEnabled()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public boolean isTerminal() {
            return this.mIsTerminal;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public boolean onPcm(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16) {
            BufferInfo bufferInfo3;
            boolean zOnPcm;
            boolean zOnPcm2 = false;
            if (this.mIsTerminal) {
                List<IAudioListener> list = CorePlayer.this.mTerminalAudioEffectList;
                if (list.size() == 0) {
                    bufferInfo.fillInto(bufferInfo2);
                } else {
                    int size = list.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        IAudioListener iAudioListener = list.get(size);
                        if (iAudioListener.isEnabled()) {
                            try {
                                bufferInfo2.setByteBufferCapacity(bufferInfo.bufferSize);
                                zOnPcm2 = iAudioListener.onPcm(bufferInfo, bufferInfo2, j16);
                            } catch (Throwable th6) {
                                Logger.e(CorePlayer.TAG, "[onPcm] failed. audio: " + iAudioListener + " e: " + th6);
                            }
                            if (zOnPcm2) {
                                bufferInfo3 = bufferInfo2;
                            } else {
                                bufferInfo.fillInto(bufferInfo2);
                            }
                        } else {
                            bufferInfo.fillInto(bufferInfo2);
                            size--;
                        }
                    }
                    bufferInfo3 = bufferInfo;
                    if (bufferInfo3 == bufferInfo) {
                        bufferInfo.fillInto(bufferInfo2);
                    }
                }
            } else {
                List<IAudioListener> list2 = CorePlayer.this.mAudioEffectList;
                if (list2.size() == 0) {
                    bufferInfo.fillInto(bufferInfo2);
                } else {
                    BufferInfo bufferInfo4 = bufferInfo;
                    BufferInfo bufferInfo5 = bufferInfo2;
                    for (IAudioListener iAudioListener2 : list2) {
                        if (iAudioListener2.isEnabled()) {
                            try {
                                bufferInfo5.setByteBufferCapacity(bufferInfo4.bufferSize);
                                zOnPcm = iAudioListener2.onPcm(bufferInfo4, bufferInfo5, j16);
                            } catch (Throwable th7) {
                                Logger.e(CorePlayer.TAG, "[onPcm] failed. audio: " + iAudioListener2 + " e: " + th7);
                                zOnPcm = false;
                            }
                            if (zOnPcm) {
                                BufferInfo bufferInfo6 = bufferInfo5;
                                bufferInfo5 = bufferInfo4;
                                bufferInfo4 = bufferInfo6;
                            } else {
                                bufferInfo4.fillInto(bufferInfo5);
                            }
                        } else {
                            bufferInfo4.fillInto(bufferInfo5);
                        }
                        int i16 = bufferInfo5.bufferSize;
                    }
                    if (bufferInfo4 == bufferInfo) {
                        bufferInfo.fillInto(bufferInfo2);
                    }
                }
            }
            return true;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public long onPlayerReady(int i16, AudioInformation audioInformation, long j16) {
            CorePlayer.this.mTargetBitDepth = i16;
            CorePlayer.this.mIsAudioEffectParamPrepared = true;
            Iterator<IAudioListener> it = getAudioListeners().iterator();
            while (it.hasNext()) {
                it.next().onPlayerReady(i16, audioInformation, j16);
            }
            return 0L;
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public void onPlayerSeekComplete(long j16) {
            Iterator<IAudioListener> it = getAudioListeners().iterator();
            while (it.hasNext()) {
                it.next().onPlayerSeekComplete(j16);
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public void onPlayerStopped() {
            Iterator<IAudioListener> it = getAudioListeners().iterator();
            while (it.hasNext()) {
                it.next().onPlayerStopped();
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
        public boolean onPcm(FloatBufferInfo floatBufferInfo, FloatBufferInfo floatBufferInfo2, long j16) {
            FloatBufferInfo floatBufferInfo3;
            boolean zOnPcm;
            boolean zOnPcm2 = false;
            if (!this.mIsTerminal) {
                List<IAudioListener> list = CorePlayer.this.mAudioEffectList;
                if (list.size() == 0) {
                    floatBufferInfo.copy(floatBufferInfo2);
                } else {
                    FloatBufferInfo floatBufferInfo4 = floatBufferInfo;
                    FloatBufferInfo floatBufferInfo5 = floatBufferInfo2;
                    for (IAudioListener iAudioListener : list) {
                        if (iAudioListener.isEnabled()) {
                            try {
                                floatBufferInfo5.setFloatBufferCapacity(floatBufferInfo4.bufferSize);
                                zOnPcm = iAudioListener.onPcm(floatBufferInfo4, floatBufferInfo5, j16);
                            } catch (Throwable th6) {
                                Logger.e(CorePlayer.TAG, "[onPcm] failed. audio: " + iAudioListener + " e: " + th6);
                                zOnPcm = false;
                            }
                            if (zOnPcm) {
                                FloatBufferInfo floatBufferInfo6 = floatBufferInfo5;
                                floatBufferInfo5 = floatBufferInfo4;
                                floatBufferInfo4 = floatBufferInfo6;
                            } else {
                                floatBufferInfo4.copy(floatBufferInfo5);
                            }
                        } else {
                            floatBufferInfo4.copy(floatBufferInfo5);
                        }
                        int i16 = floatBufferInfo5.bufferSize;
                    }
                    if (floatBufferInfo4 == floatBufferInfo) {
                        floatBufferInfo.copy(floatBufferInfo2);
                    }
                }
            } else {
                List<IAudioListener> list2 = CorePlayer.this.mTerminalAudioEffectList;
                if (list2.size() == 0) {
                    floatBufferInfo.copy(floatBufferInfo2);
                } else {
                    int size = list2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        IAudioListener iAudioListener2 = list2.get(size);
                        if (iAudioListener2.isEnabled()) {
                            try {
                                floatBufferInfo2.setFloatBufferCapacity(floatBufferInfo.bufferSize);
                                zOnPcm2 = iAudioListener2.onPcm(floatBufferInfo, floatBufferInfo2, j16);
                            } catch (Throwable th7) {
                                Logger.e(CorePlayer.TAG, "[onPcm] failed. audio: " + iAudioListener2 + " e: " + th7);
                            }
                            if (zOnPcm2) {
                                floatBufferInfo3 = floatBufferInfo2;
                            } else {
                                floatBufferInfo.copy(floatBufferInfo2);
                            }
                        } else {
                            floatBufferInfo.copy(floatBufferInfo2);
                            size--;
                        }
                    }
                    floatBufferInfo3 = floatBufferInfo;
                    if (floatBufferInfo3 == floatBufferInfo) {
                        floatBufferInfo.copy(floatBufferInfo2);
                    }
                }
            }
            return true;
        }
    }
}
