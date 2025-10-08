package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class ik0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ mk0 f107014d;

    public ik0(mk0 mk0Var) {
        this.f107014d = mk0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.t6 t6Var = (zd2.t6) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "wishService onChange: " + t6Var, null);
        if (t6Var instanceof zd2.r6) {
            mk0 mk0Var = this.f107014d;
            mk0Var.getClass();
            ld2.u.n(mk0Var, kotlinx.coroutines.p1.f293216c, null, new wj0(mk0Var, false, null), 2, null);
        }
    }
}
