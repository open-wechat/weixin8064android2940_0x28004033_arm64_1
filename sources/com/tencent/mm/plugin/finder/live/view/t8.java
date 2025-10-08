package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes3.dex */
public final class t8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f110297d;

    /* renamed from: e */
    public final /* synthetic */ w8 f110298e;

    public t8(String str, w8 w8Var) {
        this.f110297d = str;
        this.f110298e = w8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(this.f110297d, f40.f119621e), p1Var.h(oe2.o1.f319037s));
        s8 s8Var = new s8(this.f110298e);
        cVarB.getClass();
        cVarB.f247285d = s8Var;
        cVarB.a();
    }
}
