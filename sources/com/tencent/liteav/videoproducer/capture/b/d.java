package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CaptureRequest;
import com.tencent.liteav.videoproducer.capture.b.a;

/* loaded from: classes13.dex */
final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a.AnonymousClass4 f28603a;

    /* renamed from: b, reason: collision with root package name */
    private final CaptureRequest f28604b;

    private d(a.AnonymousClass4 anonymousClass4, CaptureRequest captureRequest) {
        this.f28603a = anonymousClass4;
        this.f28604b = captureRequest;
    }

    public static Runnable a(a.AnonymousClass4 anonymousClass4, CaptureRequest captureRequest) {
        return new d(anonymousClass4, captureRequest);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.AnonymousClass4.a(this.f28603a, this.f28604b);
    }
}
