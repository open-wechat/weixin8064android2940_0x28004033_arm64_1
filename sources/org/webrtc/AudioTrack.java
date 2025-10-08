package org.webrtc;

/* loaded from: classes6.dex */
public class AudioTrack extends MediaStreamTrack {
    public AudioTrack(long j16) {
        super(j16);
    }

    private static native void nativeSetVolume(long j16, double d16);

    public long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }

    public void setVolume(double d16) {
        nativeSetVolume(getNativeAudioTrack(), d16);
    }
}
