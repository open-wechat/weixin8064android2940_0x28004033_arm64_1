package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class jw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f107111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107112e;

    public jw(yw ywVar, String str) {
        this.f107111d = ywVar;
        this.f107112e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw ywVar = this.f107111d;
        ywVar.U.setVisibility(0);
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().c(new oe2.z3(this.f107112e, com.tencent.mm.plugin.finder.storage.f40.f119621e), ywVar.T, p1Var.h(oe2.o1.I));
    }
}
