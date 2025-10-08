package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f82186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f82187e;

    public y5(p5 p5Var, int i16) {
        this.f82187e = p5Var;
        this.f82186d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rd1.b bVar = this.f82187e.H;
        if (bVar == null) {
            return;
        }
        bVar.setBackgroundColor(this.f82186d);
    }
}
