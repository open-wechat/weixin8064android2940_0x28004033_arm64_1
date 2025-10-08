package com.tencent.liteav.videoproducer2.capture;

/* loaded from: classes13.dex */
final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final NativeCameraCaptureListener f28710a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28711b;

    private d(NativeCameraCaptureListener nativeCameraCaptureListener, int i16) {
        this.f28710a = nativeCameraCaptureListener;
        this.f28711b = i16;
    }

    public static Runnable a(NativeCameraCaptureListener nativeCameraCaptureListener, int i16) {
        return new d(nativeCameraCaptureListener, i16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeCameraCaptureListener.nativeOnCameraError(this.f28710a.mNativeHandle, this.f28711b);
    }
}
