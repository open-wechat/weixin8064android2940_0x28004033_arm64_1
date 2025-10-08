package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f95232d;

    public e4(f4 f4Var) {
        this.f95232d = f4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f4 f4Var = this.f95232d;
        f4Var.f95249a.setResult(0);
        f4Var.f95249a.finish();
        f4Var.f95249a.overridePendingTransition(0, 0);
    }
}
