package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class a3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f99567d;

    public a3(c3 c3Var) {
        this.f99567d = c3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j9 j9Var = (j9) obj;
        if ((j9Var == null || j9Var.f99557a) ? false : true) {
            c3 c3Var = this.f99567d;
            c3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", "clearCheckDoSync", null);
            c3Var.f99625e.post(z2.f100263d);
        }
    }
}
