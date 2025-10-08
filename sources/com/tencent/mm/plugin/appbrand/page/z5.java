package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f82208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f82209e;

    public z5(p5 p5Var, String str) {
        this.f82209e = p5Var;
        this.f82208d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        rd1.b bVar = this.f82209e.H;
        if (bVar == null) {
            return;
        }
        bVar.setMainTitle(this.f82208d);
    }
}
