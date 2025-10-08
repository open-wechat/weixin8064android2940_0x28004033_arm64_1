package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONException;

/* loaded from: classes2.dex */
public final class u30 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127975d;

    public u30(t40 t40Var) {
        this.f127975d = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("noAccount [SHOW NEW] red=");
        boolean z16 = false;
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        if ((j9Var != null && j9Var.f99557a) && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) {
            z16 = true;
        }
        t40.C3(this.f127975d, z16, j9Var);
    }
}
