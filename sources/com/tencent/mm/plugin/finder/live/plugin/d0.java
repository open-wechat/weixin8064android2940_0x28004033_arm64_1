package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class d0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n0 f106302d;

    public d0(n0 n0Var) {
        this.f106302d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "liveToNormalMode : " + ((Integer) obj), null);
        this.f106302d.s1();
    }
}
