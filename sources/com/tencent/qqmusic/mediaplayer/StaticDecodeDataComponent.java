package com.tencent.qqmusic.mediaplayer;

import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import com.tencent.qqmusic.mediaplayer.util.WaitNotify;
import com.tencent.qqmusic.mediaplayer.utils.AudioUtil;
import com.tencent.rtmp.TXLiveConstants;
import java.util.List;

/* loaded from: classes15.dex */
class StaticDecodeDataComponent extends BaseDecodeDataComponent {
    private static final String TAG = "StaticDecodeDataComponent";
    private int mAllBufferSize;
    private List<BufferInfo> mAllPcmBufferList;
    private boolean mHasTerminal;
    private boolean mIsfirstStarted;

    /* renamed from: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StaticDecodeDataComponent.this.getPlayerState() == 8) {
                Logger.w(StaticDecodeDataComponent.TAG, "[run] state changed to END during postRunnable!");
            } else {
                StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
                staticDecodeDataComponent.mCallback.playerPrepared(staticDecodeDataComponent.mCorePlayer);
            }
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent$2 */
    public class AnonymousClass2 implements WaitNotify.WaitListener {
        public AnonymousClass2() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.util.WaitNotify.WaitListener
        public boolean keepWaiting() {
            return StaticDecodeDataComponent.this.getPlayerState() == 2;
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
            staticDecodeDataComponent.mCallback.playerPaused(staticDecodeDataComponent.mCorePlayer);
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
            staticDecodeDataComponent.mCallback.playerStopped(staticDecodeDataComponent.mCorePlayer);
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
            staticDecodeDataComponent.mCallback.playerEnded(staticDecodeDataComponent.mCorePlayer);
        }
    }

    public StaticDecodeDataComponent(CorePlayer corePlayer, PlayerStateRunner playerStateRunner, AudioInformation audioInformation, PlayerCallback playerCallback, BaseDecodeDataComponent.HandleDecodeDataCallback handleDecodeDataCallback, Handler handler, int i16, IAudioListener iAudioListener, IAudioListener iAudioListener2) {
        super(corePlayer, playerStateRunner, audioInformation, playerCallback, handleDecodeDataCallback, handler, i16, iAudioListener, iAudioListener2);
        this.mHasTerminal = false;
        this.mBuffSize = 8192;
    }

    private boolean createAudioTrack() {
        int i16;
        Logger.d(TAG, axiliary("createAudioTrack"));
        if (this.mInformation == null) {
            Logger.e(TAG, axiliary("\u4e0d\u7559\u75d5\u8ff9\u7684\u9000\u51fa \u65f6\u673a\uff1a\u83b7\u53d6Information\u65f6 step = 3"));
            this.mStateRunner.transfer(9);
            callExceptionCallback(91, 63);
            return false;
        }
        if (!this.mStateRunner.isEqual(3)) {
            Logger.e(TAG, axiliary("mState is not preparing"));
            callExceptionCallback(91, 54);
            return false;
        }
        if (this.mInformation.getSampleRate() <= 0) {
            Logger.e(TAG, axiliary("mInformation.getSampleRate() failed"));
            callExceptionCallback(91, 64);
            return false;
        }
        int channels = this.mInformation.getChannels();
        if (channels == 1) {
            i16 = 4;
        } else {
            int i17 = 12;
            if (channels != 2) {
                if (channels == 6) {
                    i17 = 252;
                } else if (channels == 8) {
                    i17 = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
                }
            }
            i16 = i17;
        }
        this.mTargetPlaySample = this.mInformation.getSampleRate();
        int bitDepth = this.mInformation.getBitDepth();
        while (this.mTargetPlaySample > getMaxSupportSampleRate()) {
            this.mTargetPlaySample /= 2;
        }
        if (isSupportHighBitDepth() && bitDepth >= 3) {
            this.mTargetBitDepth = bitDepth;
            this.isUseFloatForHighDepth = true;
            if (this.mTargetPlaySample != this.mInformation.getSampleRate()) {
                Logger.i(TAG, axiliary("will use float resampled pcm for Hi-Res, bitDept: " + bitDepth + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
            } else {
                Logger.i(TAG, axiliary("will use float pcm for Hi-Res, bitDept: " + bitDepth + ", sample rate: " + this.mTargetPlaySample));
            }
        } else if (isSupportHighBitDepth() || bitDepth < 3) {
            this.mTargetBitDepth = bitDepth;
            Logger.i(TAG, axiliary("will use byte pcm resampled, bitDept: " + bitDepth + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
        } else {
            this.mTargetBitDepth = 2;
            if (this.mTargetPlaySample != this.mInformation.getSampleRate()) {
                Logger.i(TAG, axiliary("will use byte pcm resampled and bitDept converted, origin bitDept: " + bitDepth + ", target bitDept: " + this.mTargetBitDepth + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
            } else {
                Logger.i(TAG, axiliary("will use byte pcm with bitDept converted, origin bitDept: " + bitDepth + ", target bitDept: " + this.mTargetBitDepth));
            }
        }
        int i18 = bitDepth == 1 ? 3 : (bitDepth != 2 && this.isUseFloatForHighDepth) ? 4 : 2;
        Logger.d(TAG, axiliary(String.format("mTargetPlaySample: %d, playChannel: %d", Long.valueOf(this.mTargetPlaySample), Integer.valueOf(channels))));
        try {
            setAudioTrack(BaseDecodeDataComponent.instantiateAudioTrackCompat(this.mAudioStreamType, (int) this.mTargetPlaySample, i16, i18, this.mAllBufferSize, 0));
            if (this.mSpeedToSet != null) {
                Logger.i(TAG, axiliary("setSpeed:" + this.mSpeedToSet));
                PlaybackParams playbackParams = this.mAudioTrack.getPlaybackParams();
                playbackParams.setSpeed(this.mSpeedToSet.floatValue());
                this.mSpeedToSet = null;
                this.mAudioTrack.setPlaybackParams(playbackParams);
            }
            if (this.mAudioTrack.getState() == 2) {
                Logger.d(TAG, axiliary("new AudioTrack succeed"));
            }
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null && audioTrack.getState() == 2) {
            Logger.d(TAG, axiliary("create audioTrack success"));
            return true;
        }
        this.mCreateAudioTrackFail = true;
        Logger.e(TAG, axiliary("create audioTrack fail mCreateAudioTrackFail = true"));
        setAudioTrack(null);
        this.mStateRunner.transfer(9);
        callExceptionCallback(91, 66);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x007e, code lost:
    
        if (r9.mAllPcmBufferList.isEmpty() != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0080, code lost:
    
        r0 = r9.mAllPcmBufferList.iterator();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008b, code lost:
    
        if (r0.hasNext() == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x008d, code lost:
    
        r4 = r4 + r0.next().bufferSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0097, code lost:
    
        com.tencent.qqmusic.mediaplayer.util.Logger.i(com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.TAG, "static totalBufferSize = " + r4);
        r9.mDecodeBufferInfo.setByteBufferCapacity(r4);
        r0 = r9.mAllPcmBufferList.iterator();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b8, code lost:
    
        if (r0.hasNext() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ba, code lost:
    
        r4 = r0.next();
        java.lang.System.arraycopy(r4.byteBuffer, 0, r9.mDecodeBufferInfo.byteBuffer, r2, r4.bufferSize);
        r5 = r4.bufferSize;
        r2 = r2 + r5;
        r9.mDecodeBufferInfo.bufferSize += r5;
        r9.mAllBufferSize += r4.bufferSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00dd, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean decodeAllData() {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.mAllPcmBufferList = r0
        L7:
            com.tencent.qqmusic.mediaplayer.CorePlayer r0 = r9.mCorePlayer
            boolean r0 = r0.mIsExit
            r1 = 1
            java.lang.String r2 = "StaticDecodeDataComponent"
            r3 = 0
            if (r0 != 0) goto L78
            com.tencent.qqmusic.mediaplayer.BufferInfo r0 = new com.tencent.qqmusic.mediaplayer.BufferInfo
            r0.<init>()
            int r4 = r9.mBuffSize
            r0.setByteBufferCapacity(r4)
            r4 = 9
            r5 = 91
            com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent$HandleDecodeDataCallback r6 = r9.mHandleDecodeDataCallback     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            int r7 = r9.mBuffSize     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            byte[] r8 = r0.byteBuffer     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            int r6 = r6.pullDecodeData(r7, r8)     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            r9.mHasDecode = r1     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            if (r6 <= 0) goto L3b
            r0.bufferSize = r6     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            java.util.List<com.tencent.qqmusic.mediaplayer.BufferInfo> r6 = r9.mAllPcmBufferList     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            r6.add(r0)     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            boolean r0 = r9.mHasDecodeSuccess     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            if (r0 != 0) goto L7
            r9.mHasDecodeSuccess = r1     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            goto L7
        L3b:
            if (r6 != 0) goto L4c
            int r6 = r9.mBuffSize     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            r0.bufferSize = r6     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            java.util.List<com.tencent.qqmusic.mediaplayer.BufferInfo> r6 = r9.mAllPcmBufferList     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            r6.add(r0)     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            java.lang.String r0 = "static decode end"
            com.tencent.qqmusic.mediaplayer.util.Logger.i(r2, r0)     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            goto L78
        L4c:
            com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent$HandleDecodeDataCallback r0 = r9.mHandleDecodeDataCallback     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            r0.onPullDecodeDataEndOrFailed(r6, r5)     // Catch: java.lang.Throwable -> L52 com.tencent.qqmusic.mediaplayer.SoNotFindException -> L65
            return r3
        L52:
            r0 = move-exception
            com.tencent.qqmusic.mediaplayer.util.Logger.e(r2, r0)
            com.tencent.qqmusic.mediaplayer.PlayerStateRunner r0 = r9.mStateRunner
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.transfer(r1)
            r0 = 67
            r9.callExceptionCallback(r5, r0)
            return r3
        L65:
            r0 = move-exception
            com.tencent.qqmusic.mediaplayer.util.Logger.e(r2, r0)
            com.tencent.qqmusic.mediaplayer.PlayerStateRunner r0 = r9.mStateRunner
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.transfer(r1)
            r0 = 62
            r9.callExceptionCallback(r5, r0)
            return r3
        L78:
            java.util.List<com.tencent.qqmusic.mediaplayer.BufferInfo> r0 = r9.mAllPcmBufferList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ldd
            java.util.List<com.tencent.qqmusic.mediaplayer.BufferInfo> r0 = r9.mAllPcmBufferList
            java.util.Iterator r0 = r0.iterator()
            r4 = r3
        L87:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L97
            java.lang.Object r5 = r0.next()
            com.tencent.qqmusic.mediaplayer.BufferInfo r5 = (com.tencent.qqmusic.mediaplayer.BufferInfo) r5
            int r5 = r5.bufferSize
            int r4 = r4 + r5
            goto L87
        L97:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "static totalBufferSize = "
            r0.<init>(r5)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.qqmusic.mediaplayer.util.Logger.i(r2, r0)
            com.tencent.qqmusic.mediaplayer.BufferInfo r0 = r9.mDecodeBufferInfo
            r0.setByteBufferCapacity(r4)
            java.util.List<com.tencent.qqmusic.mediaplayer.BufferInfo> r0 = r9.mAllPcmBufferList
            java.util.Iterator r0 = r0.iterator()
            r2 = r3
        Lb4:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Ldd
            java.lang.Object r4 = r0.next()
            com.tencent.qqmusic.mediaplayer.BufferInfo r4 = (com.tencent.qqmusic.mediaplayer.BufferInfo) r4
            byte[] r5 = r4.byteBuffer
            com.tencent.qqmusic.mediaplayer.BufferInfo r6 = r9.mDecodeBufferInfo
            byte[] r6 = r6.byteBuffer
            int r7 = r4.bufferSize
            java.lang.System.arraycopy(r5, r3, r6, r2, r7)
            int r5 = r4.bufferSize
            int r2 = r2 + r5
            com.tencent.qqmusic.mediaplayer.BufferInfo r6 = r9.mDecodeBufferInfo
            int r7 = r6.bufferSize
            int r7 = r7 + r5
            r6.bufferSize = r7
            int r5 = r9.mAllBufferSize
            int r4 = r4.bufferSize
            int r5 = r5 + r4
            r9.mAllBufferSize = r5
            goto Lb4
        Ldd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.decodeAllData():boolean");
    }

    private void playAudioTrack() throws IllegalStateException {
        this.mAudioTrack.reloadStaticData();
        while (!this.mCorePlayer.mIsExit) {
            if (isPaused()) {
                if (this.mAudioTrack.getPlayState() != 2) {
                    this.mAudioTrack.pause();
                }
                postRunnable(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.3
                    public AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
                        staticDecodeDataComponent.mCallback.playerPaused(staticDecodeDataComponent.mCorePlayer);
                    }
                }, 20);
                doWaitForPaused();
            } else {
                if (isIdle()) {
                    return;
                }
                if (isError()) {
                    Logger.e(TAG, "static play error");
                    return;
                }
                if (isStopped()) {
                    if (this.mAudioTrack.getPlayState() != 1) {
                        this.mAudioTrack.stop();
                    }
                    postRunnable(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.4
                        public AnonymousClass4() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
                            staticDecodeDataComponent.mCallback.playerStopped(staticDecodeDataComponent.mCorePlayer);
                        }
                    }, 20);
                    return;
                } else {
                    if (isCompleted()) {
                        this.mCorePlayer.mIsExit = true;
                        return;
                    }
                    if (isPlaying()) {
                        if (this.mAudioTrack.getPlayState() == 2) {
                            this.mAudioTrack.play();
                        } else if (this.mAudioTrack.getPlayState() == 1) {
                            if (!this.mIsfirstStarted) {
                                this.mIsfirstStarted = true;
                                this.mAudioTrack.play();
                                this.mCallback.playerStarted(this.mCorePlayer);
                            }
                        } else if (AudioUtil.getPlaybackHeadPositionSafely(this.mAudioTrack) * this.mInformation.getChannels() * this.mTargetBitDepth >= this.mAllBufferSize) {
                            this.mStateRunner.transfer(7);
                            Logger.i(TAG, "static play completed");
                            postRunnable(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.5
                                public AnonymousClass5() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
                                    staticDecodeDataComponent.mCallback.playerEnded(staticDecodeDataComponent.mCorePlayer);
                                }
                            }, 20);
                        }
                    }
                }
            }
        }
    }

    private boolean writeAudioTrack() {
        BufferInfo bufferInfo = new BufferInfo();
        if (this.mDecodeBufferInfo.byteBuffer != null && this.mAudioTrack != null) {
            if (this.mTargetBitDepth != this.mInformation.getBitDepth()) {
                handleHighBitDepth(this.mDecodeBufferInfo, bufferInfo);
                this.mDecodeBufferInfo.fillInto(bufferInfo);
            }
            if (this.mTargetPlaySample != this.mInformation.getSampleRate()) {
                handleHighSample(this.mDecodeBufferInfo, bufferInfo);
                this.mDecodeBufferInfo.fillInto(bufferInfo);
            }
            if (this.isUseFloatForHighDepth) {
                convertBytePcmToFloatPcm(this.mDecodeBufferInfo, this.mFloatBufferInfo);
                IAudioListener iAudioListener = this.mAudioEffectListener;
                FloatBufferInfo floatBufferInfo = this.mFloatBufferInfo;
                iAudioListener.onPcm(floatBufferInfo, floatBufferInfo, this.mCorePlayer.getCurPositionByDecoder());
            } else {
                this.mAudioEffectListener.onPcm(this.mDecodeBufferInfo, bufferInfo, this.mCorePlayer.getCurPositionByDecoder());
                this.mDecodeBufferInfo.fillInto(bufferInfo);
            }
            this.mHasTerminal = false;
            if (this.mTerminalAudioEffectListener.isEnabled()) {
                if (this.isUseFloatForHighDepth) {
                    IAudioListener iAudioListener2 = this.mTerminalAudioEffectListener;
                    FloatBufferInfo floatBufferInfo2 = this.mFloatBufferInfo;
                    iAudioListener2.onPcm(floatBufferInfo2, floatBufferInfo2, this.mCorePlayer.getCurPositionByDecoder());
                } else {
                    IAudioListener iAudioListener3 = this.mTerminalAudioEffectListener;
                    BufferInfo bufferInfo2 = this.mDecodeBufferInfo;
                    iAudioListener3.onPcm(bufferInfo2, bufferInfo2, this.mCorePlayer.getCurPositionByDecoder());
                }
                this.mHasTerminal = true;
            }
            if (!this.mHasTerminal) {
                if (this.isUseFloatForHighDepth) {
                    AudioTrack audioTrack = this.mAudioTrack;
                    FloatBufferInfo floatBufferInfo3 = this.mFloatBufferInfo;
                    int iWrite = audioTrack.write(floatBufferInfo3.floatBuffer, 0, floatBufferInfo3.bufferSize, 0);
                    if (iWrite < 0) {
                        Logger.e(TAG, axiliary("mAudioTrack write float failed: " + iWrite + ", expect: " + this.mFloatBufferInfo.bufferSize));
                        this.mStateRunner.transfer(9);
                        callExceptionCallback(91, 102);
                        return false;
                    }
                    if (iWrite != this.mFloatBufferInfo.bufferSize) {
                        Logger.w(TAG, axiliary("mAudioTrack write float not equal: " + iWrite + ", expect: " + this.mFloatBufferInfo.bufferSize));
                    }
                    int i16 = this.mFloatBufferInfo.bufferSize;
                } else {
                    AudioTrack audioTrack2 = this.mAudioTrack;
                    BufferInfo bufferInfo3 = this.mDecodeBufferInfo;
                    int iWrite2 = audioTrack2.write(bufferInfo3.byteBuffer, 0, bufferInfo3.bufferSize);
                    if (iWrite2 < 0) {
                        Logger.e(TAG, axiliary("mAudioTrack write bytes failed: " + iWrite2 + ", expect: " + this.mDecodeBufferInfo.bufferSize));
                        this.mStateRunner.transfer(9);
                        callExceptionCallback(91, 102);
                        return false;
                    }
                    if (iWrite2 != this.mDecodeBufferInfo.bufferSize) {
                        Logger.w(TAG, axiliary("mAudioTrack write bytes not equal: " + iWrite2 + ", expect: " + this.mDecodeBufferInfo.bufferSize));
                    }
                    int i17 = this.mDecodeBufferInfo.bufferSize;
                }
                return true;
            }
            Logger.i(TAG, "mTerminalAudioEffectList has blocked");
        }
        return false;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public int getAudioStreamType() {
        return 3;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public long getCurPosition() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || audioTrack.getState() == 0) {
            return this.mCurPosition;
        }
        long audioTrackPosition = BaseDecodeDataComponent.getAudioTrackPosition(0L, audioTrack);
        this.mCurPosition = audioTrackPosition;
        return audioTrackPosition;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void handleDecodeData() throws IllegalStateException {
        AudioInformation audioInformation = this.mInformation;
        if (audioInformation == null) {
            Logger.e(TAG, axiliary("\u4e0d\u7559\u75d5\u8ff9\u7684\u9000\u51fa \u65f6\u673a\uff1a\u83b7\u53d6Information\u65f6 step = 3"));
            this.mStateRunner.transfer(9);
            callExceptionCallback(91, 63);
            return;
        }
        try {
        } catch (SoNotFindException e16) {
            Logger.e(TAG, e16);
        }
        if (0 >= audioInformation.getSampleRate()) {
            Logger.e(TAG, "failed to getSampleRate");
            this.mStateRunner.transfer(9);
            callExceptionCallback(91, 63);
            return;
        }
        if (this.mInformation.getChannels() <= 0) {
            Logger.e(TAG, "failed to getChannels");
            this.mStateRunner.transfer(9);
            callExceptionCallback(91, 63);
            return;
        }
        this.mHasInit = true;
        if (!decodeAllData()) {
            Logger.e(TAG, "failed to decodeAllData");
            this.mStateRunner.transfer(9);
            return;
        }
        if (!createAudioTrack()) {
            Logger.e(TAG, "failed to createAudioTrack");
            this.mStateRunner.transfer(9);
            return;
        }
        initAudioListeners(this.mTargetBitDepth, this.mInformation, getCurPosition());
        if (!writeAudioTrack() && !this.mHasTerminal) {
            Logger.e(TAG, "failed to writeAudioTrack");
            this.mStateRunner.transfer(9);
            return;
        }
        if (this.mHasTerminal) {
            this.mStateRunner.transfer(7);
            return;
        }
        if (!this.mStateRunner.transfer(2, 3)) {
            Logger.e(TAG, "failed to transfer to PREPARED because cur State is NOT PREPARING!!");
            return;
        }
        this.mIsfirstStarted = false;
        postRunnable(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (StaticDecodeDataComponent.this.getPlayerState() == 8) {
                    Logger.w(StaticDecodeDataComponent.TAG, "[run] state changed to END during postRunnable!");
                } else {
                    StaticDecodeDataComponent staticDecodeDataComponent = StaticDecodeDataComponent.this;
                    staticDecodeDataComponent.mCallback.playerPrepared(staticDecodeDataComponent.mCorePlayer);
                }
            }
        }, 0);
        Logger.i(TAG, axiliary("prepared. waiting..."));
        this.mSignalControl.doWait(20L, 100, new WaitNotify.WaitListener() { // from class: com.tencent.qqmusic.mediaplayer.StaticDecodeDataComponent.2
            public AnonymousClass2() {
            }

            @Override // com.tencent.qqmusic.mediaplayer.util.WaitNotify.WaitListener
            public boolean keepWaiting() {
                return StaticDecodeDataComponent.this.getPlayerState() == 2;
            }
        });
        Logger.i(TAG, axiliary("woke after preparing"));
        playAudioTrack();
    }
}
