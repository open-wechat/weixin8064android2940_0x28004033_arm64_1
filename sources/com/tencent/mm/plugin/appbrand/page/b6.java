package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f81388e;

    public b6(p5 p5Var, String str) {
        this.f81388e = p5Var;
        this.f81387d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f81388e;
        rd1.b bVar = p5Var.H;
        if (bVar == null) {
            return;
        }
        String str = this.f81387d;
        bVar.setForegroundStyle(str);
        p5Var.M1(str);
    }
}
