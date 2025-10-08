package com.tencent.mm.plugin.fav.ui.detail;

/* loaded from: classes3.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f95199d;

    public u1(v1 v1Var) {
        this.f95199d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v1 v1Var = this.f95199d;
        v1Var.f95203a.finish();
        v1Var.f95203a.overridePendingTransition(0, 0);
    }
}
