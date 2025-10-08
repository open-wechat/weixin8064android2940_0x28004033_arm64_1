package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f81421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f81422e;

    public c6(p5 p5Var, int i16) {
        this.f81422e = p5Var;
        this.f81421d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f81422e;
        rd1.b bVar = p5Var.H;
        if (bVar == null) {
            return;
        }
        int i16 = this.f81421d;
        bVar.setForegroundColor(i16);
        p5Var.M1((i16 == -1 ? rd1.j0.WHITE : rd1.j0.BLACK).name());
    }
}
