package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f81582e;

    public g6(p5 p5Var, String str) {
        this.f81582e = p5Var;
        this.f81581d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        rd1.l lVar = this.f81582e.G;
        if (lVar == null) {
            return;
        }
        lVar.setStatusBarForegroundStyle(rd1.j0.a(this.f81581d) == rd1.j0.BLACK);
    }
}
