package org.webrtc;

import org.webrtc.MediaStreamTrack;

/* loaded from: classes6.dex */
public class RtpReceiver {
    private MediaStreamTrack cachedTrack;
    private long nativeObserver;
    private long nativeRtpReceiver;

    public interface Observer {
        void onFirstPacketReceived(MediaStreamTrack.MediaType mediaType);
    }

    public RtpReceiver(long j16) {
        this.nativeRtpReceiver = j16;
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(j16));
    }

    private void checkRtpReceiverExists() {
        if (this.nativeRtpReceiver == 0) {
            throw new IllegalStateException("RtpReceiver has been disposed.");
        }
    }

    private static native String nativeGetId(long j16);

    private static native RtpParameters nativeGetParameters(long j16);

    private static native long nativeGetTrack(long j16);

    private static native void nativeSetFrameDecryptor(long j16, long j17);

    private static native long nativeSetObserver(long j16, Observer observer);

    private static native void nativeUnsetObserver(long j16, long j17);

    public void SetObserver(Observer observer) {
        checkRtpReceiverExists();
        long j16 = this.nativeObserver;
        if (j16 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j16);
        }
        this.nativeObserver = nativeSetObserver(this.nativeRtpReceiver, observer);
    }

    public void dispose() {
        checkRtpReceiverExists();
        this.cachedTrack.dispose();
        long j16 = this.nativeObserver;
        if (j16 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j16);
            this.nativeObserver = 0L;
        }
        JniCommon.nativeReleaseRef(this.nativeRtpReceiver);
        this.nativeRtpReceiver = 0L;
    }

    public RtpParameters getParameters() {
        checkRtpReceiverExists();
        return nativeGetParameters(this.nativeRtpReceiver);
    }

    public String id() {
        checkRtpReceiverExists();
        return nativeGetId(this.nativeRtpReceiver);
    }

    public void setFrameDecryptor(FrameDecryptor frameDecryptor) {
        checkRtpReceiverExists();
        nativeSetFrameDecryptor(this.nativeRtpReceiver, frameDecryptor.getNativeFrameDecryptor());
    }

    public MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
