package com.tencent.qqmusic.mediaplayer;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.codec.BaseDecoder;
import com.tencent.qqmusic.mediaplayer.codec.MediaCodecDecoder;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.downstream.FileDataSink;
import com.tencent.qqmusic.mediaplayer.network.DefaultMediaHTTPService;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPService;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.FileDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.HttpDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory;
import com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.ListPlayerListenerCallback;
import com.tencent.qqmusic.mediaplayer.upstream.TracerDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.TrackDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.UriLoader;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.Thread;
import java.util.List;

/* loaded from: classes13.dex */
public class CommonPlayer extends BaseMediaPlayer {
    private static final int INIT_STATE_CHECK_TIME = 5000;
    private static final String TAG = "CommonPlayer";
    private int currentState;
    private Looper eventLooper;
    private boolean isMatchHuawei;
    private CorePlayer mAudioPlayer;
    private int mBufferPercentage;
    private final ListPlayerListenerCallback mCallback;
    private long mDuration;
    private final QMThreadExecutor mExecutor;
    private String mLocalPlayPath;
    private boolean mPreferMediaCodecDecode;
    private Float mSpeedToSet;
    private OpenedResources openedResources;

    /* renamed from: com.tencent.qqmusic.mediaplayer.CommonPlayer$1 */
    public class AnonymousClass1 implements QMThreadExecutor {
        @Override // com.tencent.qqmusic.mediaplayer.QMThreadExecutor
        public void execute(Runnable runnable, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread thread = new Thread(runnable, "decoder");
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            thread.start();
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.CommonPlayer$2 */
    public class AnonymousClass2 implements QMThreadExecutor {
        @Override // com.tencent.qqmusic.mediaplayer.QMThreadExecutor
        public void execute(Runnable runnable, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread thread = new Thread(runnable, "decoder");
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            thread.start();
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.CommonPlayer$3 */
    public class AnonymousClass3 implements IDataSourceFactory {
        final /* synthetic */ UriLoader val$uriLoader;

        public AnonymousClass3(UriLoader uriLoader) {
            uriLoader = uriLoader;
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
        public IDataSource createDataSource() {
            return CacheDataSource.Factory.createFromUriLoader(uriLoader, CommonPlayer.this.mCacheDir);
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
        public INativeDataSource createNativeDataSource() {
            return null;
        }
    }

    public class BufferListener implements CacheDataSource.Listener {
        private BufferListener() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Listener
        public void onBufferEnded() {
            Logger.i(CommonPlayer.TAG, CommonPlayer.this.auxiliary("buffer ended."));
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Listener
        public void onBufferStarted(long j16) {
            Logger.i(CommonPlayer.TAG, CommonPlayer.this.auxiliary("buffer started."));
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.TransferListener
        public void onBytesTransferError(long j16, long j17, long j18) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.TransferListener
        public void onBytesTransferred(long j16, long j17) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.TransferListener
        public void onBytesTransferring(long j16, long j17) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Listener
        public long onStreamingError(IOException iOException) {
            Logger.e(CommonPlayer.TAG, CommonPlayer.this.auxiliary("streaming error!"), iOException);
            return -1L;
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Listener
        public void onStreamingFinished() {
            CommonPlayer.this.mBufferPercentage = 100;
            Logger.i(CommonPlayer.TAG, CommonPlayer.this.auxiliary("streaming finished"));
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.TransferListener
        public void onTransferEnd() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.TransferListener
        public void onTransferStart() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Listener
        public void onUpStreamTransfer(long j16, long j17) {
            int iRound;
            if ((CommonPlayer.this.getPlayerState() == 2 || CommonPlayer.this.getPlayerState() == 4) && (iRound = (int) Math.round((j16 / j17) * 100.0d)) != CommonPlayer.this.mBufferPercentage) {
                CommonPlayer.this.mBufferPercentage = iRound;
                ListPlayerListenerCallback listPlayerListenerCallback = CommonPlayer.this.mCallback;
                CommonPlayer commonPlayer = CommonPlayer.this;
                listPlayerListenerCallback.onBufferingUpdate(commonPlayer, commonPlayer.mBufferPercentage);
            }
        }

        public /* synthetic */ BufferListener(CommonPlayer commonPlayer, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class CorePlayerCallback implements PlayerCallback {
        private final IDataSource mDataSource;
        private final IDataSourceFactory mFactory;

        public /* synthetic */ CorePlayerCallback(CommonPlayer commonPlayer, IDataSourceFactory iDataSourceFactory, IDataSource iDataSource, AnonymousClass1 anonymousClass1) {
            this(iDataSourceFactory, iDataSource);
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playThreadStart(CorePlayer corePlayer) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerEnded(CorePlayer corePlayer) {
            if (CommonPlayer.this.mAudioPlayer != corePlayer) {
                Logger.i(CommonPlayer.TAG, "different playerEnded");
                return;
            }
            Logger.i(CommonPlayer.TAG, "playerEnded() callback ended");
            CommonPlayer.this.TransferStateTo(7);
            CommonPlayer.this.mCallback.onCompletion(CommonPlayer.this);
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerException(CorePlayer corePlayer, int i16, int i17, int i18) {
            if (CommonPlayer.this.mAudioPlayer != corePlayer) {
                Logger.i(CommonPlayer.TAG, "different playerException");
                return;
            }
            Logger.e(CommonPlayer.TAG, "playerException() callback exception what = " + i16 + ",extra = " + i17 + " mAudioPlayer:" + CommonPlayer.this.mAudioPlayer);
            if (CommonPlayer.this.mAudioPlayer != null) {
                Logger.e(CommonPlayer.TAG, "handleMessage state = " + CommonPlayer.this.mAudioPlayer.getPlayerState());
                Logger.e(CommonPlayer.TAG, "handleMessage isInit = " + CommonPlayer.this.mAudioPlayer.isInit() + ",isStartDecode = " + CommonPlayer.this.mAudioPlayer.hasDecodeData() + ",decodeSuccess = " + CommonPlayer.this.mAudioPlayer.hasDecodeDataSuccess());
            }
            if (!CommonPlayer.this.mPreferMediaCodecDecode || i16 != 91) {
                CommonPlayer.this.onError(i16, i17, i18);
                return;
            }
            CommonPlayer.this.mPreferMediaCodecDecode = false;
            IDataSourceFactory iDataSourceFactory = this.mFactory;
            if (iDataSourceFactory != null) {
                try {
                    CommonPlayer.this.setDataSource(iDataSourceFactory);
                    CommonPlayer.this.prepare();
                    return;
                } catch (Exception e16) {
                    Logger.e(CommonPlayer.TAG, "retry nativeDecoder", e16);
                    CommonPlayer.this.onError(i16, i17, i18);
                    return;
                }
            }
            IDataSource iDataSource = this.mDataSource;
            if (iDataSource == null) {
                CommonPlayer.this.onError(i16, i17, i18);
            } else {
                CommonPlayer.this.setDataSourceInternal(iDataSource);
                CommonPlayer.this.prepare();
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerPaused(CorePlayer corePlayer) {
            if (CommonPlayer.this.mAudioPlayer == corePlayer) {
                Logger.i(CommonPlayer.TAG, "playerPaused() callback paused");
            } else {
                Logger.i(CommonPlayer.TAG, "different playerPaused");
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerPrepared(CorePlayer corePlayer) {
            if (CommonPlayer.this.mAudioPlayer != corePlayer) {
                Logger.i(CommonPlayer.TAG, "different playerPrepared");
                return;
            }
            Logger.i(CommonPlayer.TAG, "playerPrepared() callback prepared");
            CommonPlayer.this.TransferStateTo(2);
            CommonPlayer.this.mCallback.onPrepared(CommonPlayer.this);
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerSeekCompletion(CorePlayer corePlayer, int i16) {
            if (CommonPlayer.this.mAudioPlayer != corePlayer) {
                Logger.i(CommonPlayer.TAG, "different playerSeekCompletion");
            } else {
                Logger.i(CommonPlayer.TAG, "playerSeekCompletion() callback seek completion");
                CommonPlayer.this.mCallback.onSeekComplete(CommonPlayer.this, i16);
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerStarted(CorePlayer corePlayer) {
            if (CommonPlayer.this.mAudioPlayer != corePlayer) {
                Logger.i(CommonPlayer.TAG, "different playerStarted");
            } else {
                Logger.i(CommonPlayer.TAG, "playerStarted() callback started");
                CommonPlayer.this.mCallback.onStarted(CommonPlayer.this);
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.PlayerCallback
        public void playerStopped(CorePlayer corePlayer) {
            if (CommonPlayer.this.mAudioPlayer == corePlayer) {
                Logger.i(CommonPlayer.TAG, "playerStopped() callback stopped");
            } else {
                Logger.i(CommonPlayer.TAG, "different playerStopped");
            }
        }

        private CorePlayerCallback(IDataSourceFactory iDataSourceFactory, IDataSource iDataSource) {
            this.mFactory = iDataSourceFactory;
            this.mDataSource = iDataSource;
        }
    }

    public static class OpenedResources {
        private File bufferFile;
        private CacheDataSource dataSource;

        private OpenedResources() {
        }

        public /* synthetic */ OpenedResources(AnonymousClass1 anonymousClass1) {
            this();
        }

        public void release() {
            File file = this.bufferFile;
            if (file != null && !file.delete()) {
                Logger.w(CommonPlayer.TAG, "[release] failed to delete buffer file: " + this.bufferFile);
            }
            CacheDataSource cacheDataSource = this.dataSource;
            if (cacheDataSource != null) {
                cacheDataSource.setListener(null);
                this.dataSource.releaseLock();
            }
        }
    }

    public CommonPlayer() {
        this(null, null, false, new QMThreadExecutor() { // from class: com.tencent.qqmusic.mediaplayer.CommonPlayer.1
            @Override // com.tencent.qqmusic.mediaplayer.QMThreadExecutor
            public void execute(Runnable runnable, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
                Thread thread = new Thread(runnable, "decoder");
                thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                thread.start();
            }
        });
    }

    public String auxiliary(String str) {
        CorePlayer corePlayer = this.mAudioPlayer;
        String str2 = this.mPreferMediaCodecDecode ? "[MediaCodec]" : "";
        if (corePlayer == null) {
            return "null";
        }
        return "[" + corePlayer + "]" + str2 + str;
    }

    private void checkToRelease() {
        if (this.currentState == 8) {
            Logger.i(TAG, auxiliary("[checkToRelease]"));
            resetInternal();
            this.mCallback.clear();
        }
    }

    private Looper insureEventLooper() {
        if (this.eventLooper == null) {
            HandlerThread handlerThread = new HandlerThread("CommonPlayer_EventHandler_" + hashCode());
            handlerThread.start();
            this.eventLooper = handlerThread.getLooper();
        }
        return this.eventLooper;
    }

    private void onError(int i16, int i17) {
        onError(i16, i17, 0);
    }

    private synchronized void resetInternal() {
        OpenedResources openedResources = this.openedResources;
        if (openedResources != null) {
            openedResources.release();
            this.openedResources = null;
        }
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.release();
            this.mAudioPlayer = null;
        }
        Looper looper = this.eventLooper;
        if (looper != null && looper != Looper.getMainLooper()) {
            this.eventLooper.quitSafely();
            this.eventLooper = null;
        }
        this.mDuration = 0L;
        this.mBufferPercentage = 0;
        this.mSpeedToSet = null;
    }

    public void setDataSourceInternal(IDataSource iDataSource) {
        TransferStateTo(1);
        BaseDecoder mediaCodecDecoder = this.mPreferMediaCodecDecode ? new MediaCodecDecoder() : new NativeDecoder();
        CorePlayer corePlayer = new CorePlayer(new TracerDataSource(iDataSource), null, new CorePlayerCallback(null, iDataSource), insureEventLooper(), mediaCodecDecoder, this.mExecutor);
        this.mAudioPlayer = corePlayer;
        corePlayer.setThreadName(iDataSource.toString());
        setSpeedToCorePlayerIfNeeded(this.mAudioPlayer);
    }

    private void setSpeedToCorePlayerIfNeeded(CorePlayer corePlayer) {
        Float f16 = this.mSpeedToSet;
        if (f16 != null) {
            corePlayer.setSpeed(f16.floatValue());
            this.mSpeedToSet = null;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void TransferStateTo(int i16) {
        Logger.i("CommonPlayer StateRunner", this.currentState + " -> " + i16);
        this.currentState = i16;
        ListPlayerListenerCallback listPlayerListenerCallback = this.mCallback;
        if (listPlayerListenerCallback != null) {
            listPlayerListenerCallback.onStateChanged(this, i16);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void addAudioListener(IAudioListener iAudioListener) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.addAudioListener(iAudioListener);
        }
    }

    public void addPlayerListenerCallback(PlayerListenerCallback playerListenerCallback) {
        this.mCallback.add(playerListenerCallback);
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public SeekTable createSeekTable() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer == null) {
            return null;
        }
        return corePlayer.createSeekTable();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void flush() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer == null) {
            Logger.e(TAG, "[getCurrentFrame] mAudioPlayer is null!");
        } else {
            corePlayer.flush();
        }
    }

    public int getBufferedPercentage() {
        return this.mBufferPercentage;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public AudioInformation getCurrentAudioInformation() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getCurrentAudioInformation();
        }
        return null;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public long getCurrentPosition() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getCurPosition();
        }
        Logger.e(TAG, "getCurrentPosition() mAudioPlayer is null!");
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public long getCurrentPositionFromFile() {
        return 0L;
    }

    public long getDecodePosition() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getCurPositionByDecoder();
        }
        Logger.e(TAG, "getDecodePosition() ERROR : mAudioPlayer is null!");
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public int getDecoderType() {
        return this.mPreferMediaCodecDecode ? 2 : 1;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public int getDuration() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            long duration = corePlayer.getDuration();
            this.mDuration = duration;
            return (int) duration;
        }
        Logger.e(TAG, "getDuration() mAudioPlayer is null!");
        long j16 = this.mDuration;
        if (j16 <= 0) {
            j16 = 0;
        }
        return (int) j16;
    }

    public int getPlayerMode() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getPlayerMode();
        }
        return 0;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public int getPlayerState() {
        return this.currentState;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public int getSessionId() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getSessionId();
        }
        return 0;
    }

    public float getSpeed() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getSpeed();
        }
        Float f16 = this.mSpeedToSet;
        if (f16 != null) {
            return f16.floatValue();
        }
        return 1.0f;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public boolean isPlaying() {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            return corePlayer.getPlayerState() == 4;
        }
        Logger.e(TAG, "isPlaying() mAudioPlayer is null!");
        return false;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void pause() {
        TransferStateTo(5);
        Logger.i(TAG, auxiliary("[pause]"));
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.pause(false);
        } else {
            Logger.e(TAG, "pause() mAudioPlayer is null!");
        }
        notifyPauseSong();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void pauseRealTime() {
        TransferStateTo(5);
        Logger.i(TAG, auxiliary("[pauseRealTime]"));
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.pause(true);
        } else {
            Logger.e(TAG, "pauseRealTime() mAudioPlayer is null!");
        }
        notifyPauseSong();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void prepare() {
        if (this.currentState == 8) {
            Logger.e(TAG, "prepare already released!");
            return;
        }
        TransferStateTo(3);
        Logger.i(TAG, auxiliary("[prepare]"));
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.prepare();
        } else {
            Logger.e(TAG, "prepare() null mAudioPlayer!");
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void prepareAsync() throws UnSupportMethodException {
        throw new UnSupportMethodException("Soft decode player cannot support prepareAsync");
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void release() {
        TransferStateTo(8);
        Logger.i(TAG, auxiliary("[release]"));
        resetInternal();
        this.mCallback.clear();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void removeAudioListener(IAudioListener iAudioListener) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.removeAudioListener(iAudioListener);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void reset() {
        TransferStateTo(0);
        Logger.i(TAG, auxiliary("[reset]"));
        resetInternal();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void seekTo(int i16) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.seek(i16);
        } else {
            Logger.e(TAG, "seekTo() mAudioPlayer is null!");
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setAudioStreamType(int i16) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setAudioStreamType(i16);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(String str) {
        if (str == null) {
            Logger.e(TAG, "setDataSource() ERROR:the path is null!");
            throw new IllegalArgumentException("the path is null!");
        }
        TransferStateTo(1);
        Logger.i(TAG, "setDataSource, path: " + str);
        this.mBufferPercentage = 100;
        setDataSourceInternal(new FileDataSource(str));
        checkToRelease();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setLeastCommonMultiple(int i16) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setLeastCommonMultiple(i16);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setPlayLocalPath(String str) {
        this.mLocalPlayPath = str;
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setPlayPath(str);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setPlayerListenerCallback(PlayerListenerCallback playerListenerCallback) {
        this.mCallback.clear();
        this.mCallback.add(playerListenerCallback);
    }

    public void setPlayerMode(int i16) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setPlayerMode(i16);
        }
    }

    public void setSpeed(float f16) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setSpeed(f16);
        } else {
            this.mSpeedToSet = Float.valueOf(f16);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setVolume(float f16, float f17) {
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.setVolume(f16, f17);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setWakeMode(Context context, int i16) throws UnSupportMethodException {
        throw new UnSupportMethodException("Soft decode player cannot support setWakeMode");
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void start() {
        TransferStateTo(4);
        Logger.i(TAG, auxiliary("[start]"));
        CorePlayer corePlayer = this.mAudioPlayer;
        if (corePlayer != null) {
            corePlayer.play();
        } else {
            Logger.e(TAG, "start() mAudioPlayer is null!");
        }
        notifyStartPlaySong();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void stop() {
        try {
            TransferStateTo(6);
            Logger.i(TAG, auxiliary("[stop]"));
            CorePlayer corePlayer = this.mAudioPlayer;
            if (corePlayer != null) {
                corePlayer.stop();
            } else {
                Logger.e(TAG, "stop() mAudioPlayer is null!");
            }
        } catch (Exception e16) {
            Logger.e(TAG, e16);
        }
    }

    public CommonPlayer(PlayerListenerCallback playerListenerCallback) {
        this(playerListenerCallback, null, false, new QMThreadExecutor() { // from class: com.tencent.qqmusic.mediaplayer.CommonPlayer.2
            @Override // com.tencent.qqmusic.mediaplayer.QMThreadExecutor
            public void execute(Runnable runnable, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
                Thread thread = new Thread(runnable, "decoder");
                thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                thread.start();
            }
        });
    }

    public void onError(int i16, int i17, int i18) {
        TransferStateTo(9);
        Logger.e(TAG, "onError prefer MediaCodec " + this.mPreferMediaCodecDecode);
        this.mCallback.onError(this, i16, i17, i18);
    }

    public CommonPlayer(PlayerListenerCallback playerListenerCallback, Looper looper, boolean z16, QMThreadExecutor qMThreadExecutor) {
        ListPlayerListenerCallback listPlayerListenerCallback = new ListPlayerListenerCallback();
        this.mCallback = listPlayerListenerCallback;
        this.mAudioPlayer = null;
        boolean z17 = false;
        this.currentState = 0;
        this.mSpeedToSet = null;
        this.mPreferMediaCodecDecode = false;
        this.mLocalPlayPath = null;
        this.isMatchHuawei = false;
        if (playerListenerCallback != null) {
            listPlayerListenerCallback.add(playerListenerCallback);
        }
        this.eventLooper = looper;
        int i16 = Build.VERSION.SDK_INT;
        this.mPreferMediaCodecDecode = z16;
        this.mExecutor = qMThreadExecutor;
        if ((Build.MANUFACTURER + Build.BRAND + Build.MODEL).toLowerCase().contains("huawei") && i16 >= 26) {
            z17 = true;
        }
        this.isMatchHuawei = z17;
        reset();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) throws UnSupportMethodException {
        throw new UnSupportMethodException("Soft decode player cannot support setDataSource by FileDescriptor");
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(Context context, Uri uri) throws IOException {
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            setDataSource(uri.toString());
            return;
        }
        if (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) {
            if (scheme.equalsIgnoreCase("content")) {
                return;
            }
            scheme.equalsIgnoreCase("file");
            return;
        }
        setDataSource(new DefaultMediaHTTPService(), uri);
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(IMediaHTTPService iMediaHTTPService, Uri uri) throws IOException {
        File fileCreateTempFile;
        try {
            String str = this.mCacheDir;
            if (str != null && !str.isEmpty()) {
                fileCreateTempFile = File.createTempFile("mediaHttpCommonPlayer", "tmp", new File(this.mCacheDir));
            } else {
                fileCreateTempFile = File.createTempFile("mediaHttpCommonPlayer", "tmp");
            }
            fileCreateTempFile.delete();
            if (!fileCreateTempFile.createNewFile()) {
                onError(90, 103, 0);
                return;
            }
            String absolutePath = fileCreateTempFile.getAbsolutePath();
            CacheDataSource cacheDataSource = new CacheDataSource(new HttpDataSource(uri, null, iMediaHTTPService), new FileDataSource(absolutePath), new FileDataSink(absolutePath), insureEventLooper());
            OpenedResources openedResources = new OpenedResources();
            this.openedResources = openedResources;
            openedResources.bufferFile = fileCreateTempFile;
            this.openedResources.dataSource = cacheDataSource;
            cacheDataSource.setListener(new BufferListener());
            setDataSourceInternal(cacheDataSource);
            checkToRelease();
        } catch (IOException unused) {
            onError(90, 103, 0);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(IDataSourceFactory iDataSourceFactory) {
        if (iDataSourceFactory != null) {
            TransferStateTo(1);
            CorePlayerCallback corePlayerCallback = new CorePlayerCallback(iDataSourceFactory, null);
            if (this.mPreferMediaCodecDecode) {
                this.mAudioPlayer = new CorePlayer(iDataSourceFactory.createDataSource(), null, corePlayerCallback, insureEventLooper(), new MediaCodecDecoder(), this.mExecutor);
            } else {
                INativeDataSource iNativeDataSourceCreateNativeDataSource = iDataSourceFactory.createNativeDataSource();
                if (iNativeDataSourceCreateNativeDataSource != null) {
                    this.mAudioPlayer = new CorePlayer(null, iNativeDataSourceCreateNativeDataSource, corePlayerCallback, insureEventLooper(), new NativeDecoder(), this.mExecutor);
                } else {
                    this.mAudioPlayer = new CorePlayer(iDataSourceFactory.createDataSource(), null, corePlayerCallback, insureEventLooper(), new NativeDecoder(), this.mExecutor);
                }
            }
            this.mAudioPlayer.setThreadName(iDataSourceFactory.toString());
            setSpeedToCorePlayerIfNeeded(this.mAudioPlayer);
            String str = this.mLocalPlayPath;
            if (str != null) {
                this.mAudioPlayer.setPlayPath(str);
            }
            checkToRelease();
            return;
        }
        throw new IllegalArgumentException("dataSourceFactory is null!");
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(TrackInfo trackInfo) {
        TransferStateTo(1);
        Logger.i(TAG, "setDataSource, trackInfo.getUri: " + trackInfo.getUri());
        Logger.i(TAG, "setDataSource, trackInfo.range: " + trackInfo.getRange().toString());
        this.mBufferPercentage = 100;
        TrackDataSource trackDataSource = new TrackDataSource(trackInfo);
        List<PlayerListenerCallback> collection = this.mCallback.toCollection();
        this.mCallback.clear();
        this.mCallback.add(trackDataSource);
        this.mCallback.addAll(collection);
        TransferStateTo(1);
        TracerDataSource tracerDataSource = new TracerDataSource(trackDataSource);
        TrackCorePlayer trackCorePlayer = new TrackCorePlayer(tracerDataSource, new CorePlayerCallback(null, tracerDataSource), insureEventLooper(), this.mExecutor);
        this.mAudioPlayer = trackCorePlayer;
        trackDataSource.setTrackStateCallback(trackCorePlayer);
        this.mAudioPlayer.setThreadName(trackDataSource.toString());
        setSpeedToCorePlayerIfNeeded(this.mAudioPlayer);
        checkToRelease();
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseMediaPlayer
    public void setDataSource(Context context, UriLoader uriLoader) {
        setDataSource(new IDataSourceFactory() { // from class: com.tencent.qqmusic.mediaplayer.CommonPlayer.3
            final /* synthetic */ UriLoader val$uriLoader;

            public AnonymousClass3(UriLoader uriLoader2) {
                uriLoader = uriLoader2;
            }

            @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
            public IDataSource createDataSource() {
                return CacheDataSource.Factory.createFromUriLoader(uriLoader, CommonPlayer.this.mCacheDir);
            }

            @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
            public INativeDataSource createNativeDataSource() {
                return null;
            }
        });
    }
}
