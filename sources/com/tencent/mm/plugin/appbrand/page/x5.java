package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f82151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f82152e;

    public x5(p5 p5Var, double d16) {
        this.f82152e = p5Var;
        this.f82151d = d16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rd1.b bVar = this.f82152e.H;
        if (bVar == null) {
            return;
        }
        bVar.setBackgroundAlpha(this.f82151d);
    }
}
