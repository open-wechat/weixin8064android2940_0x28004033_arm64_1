package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class kt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f107235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107236e;

    public kt(bu buVar, String str) {
        this.f107235d = buVar;
        this.f107236e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bu buVar = this.f107235d;
        buVar.f106165x0.setVisibility(0);
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().c(new oe2.z3(this.f107236e, com.tencent.mm.plugin.finder.storage.f40.f119621e), buVar.f106149p0, p1Var.h(oe2.o1.I));
    }
}
