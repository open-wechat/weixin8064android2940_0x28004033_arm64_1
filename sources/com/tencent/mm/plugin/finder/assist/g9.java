package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class g9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i9 f96706d;

    public g9(i9 i9Var) {
        this.f96706d = i9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("begin() show loadingCount:");
        i9 i9Var = this.f96706d;
        sb6.append(i9Var.f96778e);
        com.tencent.mm.sdk.platformtools.m2.j("MultiDelayLoadingComponent", sb6.toString(), null);
        qp2.s sVar = i9Var.f338742b;
        if (sVar != null) {
            sVar.a();
        }
        qp2.s sVar2 = i9Var.f338742b;
        if (sVar2 != null) {
            sVar2.b();
        }
    }
}
