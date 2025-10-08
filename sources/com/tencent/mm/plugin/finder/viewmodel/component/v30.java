package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONException;

/* loaded from: classes2.dex */
public final class v30 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128063d;

    public v30(t40 t40Var) {
        this.f128063d = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[SHOW NEW] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        k12.b bVar = k12.b.f285577e;
        t40 t40Var = this.f128063d;
        q12.b bVarT = k12.a.T(bVar, t40Var.f127839d, false, 2, null);
        t40.C3(t40Var, (j9Var != null && j9Var.f99557a) && !(bVarT != null ? bVarT.F0() : false) && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true), j9Var);
    }
}
