package com.tencent.liteav.trtc;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.trtc.TRTCCloudDef;

@JNINamespace("liteav::trtc")
/* loaded from: classes14.dex */
public class AudioVodTrackJni {
    private long mNativeAudioVodTrackJni;

    public static class AudioFrame {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCAudioFrame f28097a;

        public AudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
            this.f28097a = tRTCAudioFrame;
        }

        public int getChannel() {
            return this.f28097a.channel;
        }

        public byte[] getData() {
            return this.f28097a.data;
        }

        public int getSampleRate() {
            return this.f28097a.sampleRate;
        }

        public long getTimestamp() {
            return this.f28097a.timestamp;
        }
    }

    public AudioVodTrackJni() {
        this.mNativeAudioVodTrackJni = 0L;
        this.mNativeAudioVodTrackJni = nativeCreateAudioVodTrackJni(this);
    }

    private static native void nativeClean(long j16);

    private static native long nativeCreateAudioVodTrackJni(AudioVodTrackJni audioVodTrackJni);

    private static native void nativeEnablePlayout(long j16, boolean z16);

    private static native void nativePause(long j16);

    private static native void nativeResume(long j16);

    private static native void nativeSeek(long j16);

    private static native void nativeSetPlayoutVolume(long j16, int i16);

    private static native int nativeWriteData(long j16, AudioFrame audioFrame);

    public synchronized void clean() {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativeClean(j16);
        }
    }

    public synchronized void enablePlayout(boolean z16) {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativeEnablePlayout(j16, z16);
        }
    }

    public synchronized void pause() {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativePause(j16);
        }
    }

    public synchronized void resume() {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativeResume(j16);
        }
    }

    public synchronized void seek() {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativeSeek(j16);
        }
    }

    public synchronized void setPlayoutVolume(int i16) {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 != 0) {
            nativeSetPlayoutVolume(j16, i16);
        }
    }

    public synchronized int writeData(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        long j16 = this.mNativeAudioVodTrackJni;
        if (j16 == 0) {
            return -1;
        }
        return nativeWriteData(j16, new AudioFrame(tRTCAudioFrame));
    }
}
