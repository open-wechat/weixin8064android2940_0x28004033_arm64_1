package com.tencent.liteav.videoproducer2.capture;

/* loaded from: classes13.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final NativeCameraCaptureListener f28704a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28705b;

    private a(NativeCameraCaptureListener nativeCameraCaptureListener, int i16) {
        this.f28704a = nativeCameraCaptureListener;
        this.f28705b = i16;
    }

    public static Runnable a(NativeCameraCaptureListener nativeCameraCaptureListener, int i16) {
        return new a(nativeCameraCaptureListener, i16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeCameraCaptureListener nativeCameraCaptureListener = this.f28704a;
        nativeCameraCaptureListener.runInNative(d.a(nativeCameraCaptureListener, this.f28705b));
    }
}
