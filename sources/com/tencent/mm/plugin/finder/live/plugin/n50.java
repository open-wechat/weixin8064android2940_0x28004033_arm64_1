package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class n50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w50 f107517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n50(w50 w50Var) {
        super(0);
        this.f107517d = w50Var;
    }

    @Override // di5.a
    public Object invoke() {
        w50 w50Var = this.f107517d;
        wl0 wl0Var = w50Var.f108804q;
        wl0 wl0Var2 = wl0.f108900d;
        if (wl0Var == wl0Var2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "hideStatePanel: curState is Hide", null);
        } else {
            w50Var.f108804q = wl0Var2;
            w50Var.f108805r.e(new m50(w50Var));
        }
        return oh5.f0.f319900a;
    }
}
