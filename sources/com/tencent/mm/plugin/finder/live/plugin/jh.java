package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.f14;

/* loaded from: classes3.dex */
public final class jh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f107083d;

    /* renamed from: e */
    public final /* synthetic */ kh f107084e;

    public jh(Object obj, kh khVar) {
        this.f107083d = obj;
        this.f107084e = khVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f107083d;
        f14 f14Var = obj instanceof f14 ? (f14) obj : null;
        if (f14Var != null) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f107084e.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            dz0.pa.Mf((dz0.pa) mVarC, context, f14Var, null, null, 8, null);
        }
    }
}
