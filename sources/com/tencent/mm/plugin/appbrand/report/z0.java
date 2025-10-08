package com.tencent.mm.plugin.appbrand.report;

/* loaded from: classes4.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f83339d;

    public z0(int i16) {
        this.f83339d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1758, this.f83339d + 100);
    }
}
