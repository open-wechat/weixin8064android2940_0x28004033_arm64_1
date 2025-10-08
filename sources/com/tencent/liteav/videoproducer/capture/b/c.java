package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import com.tencent.liteav.videoproducer.capture.b.a;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a.AnonymousClass4 f28600a;

    /* renamed from: b, reason: collision with root package name */
    private final TotalCaptureResult f28601b;

    /* renamed from: c, reason: collision with root package name */
    private final CaptureRequest f28602c;

    private c(a.AnonymousClass4 anonymousClass4, TotalCaptureResult totalCaptureResult, CaptureRequest captureRequest) {
        this.f28600a = anonymousClass4;
        this.f28601b = totalCaptureResult;
        this.f28602c = captureRequest;
    }

    public static Runnable a(a.AnonymousClass4 anonymousClass4, TotalCaptureResult totalCaptureResult, CaptureRequest captureRequest) {
        return new c(anonymousClass4, totalCaptureResult, captureRequest);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.AnonymousClass4.a(this.f28600a, this.f28601b, this.f28602c);
    }
}
