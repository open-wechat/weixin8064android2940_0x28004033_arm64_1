package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        super(1);
        this.f104475d = finderLiveDelManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qb2.k4 k4Var;
        String str = (String) obj;
        FinderLiveDelManagerUI finderLiveDelManagerUI = this.f104475d;
        finderLiveDelManagerUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDelManagerUI", "goToFinderLive to:" + str, null);
        xd2.n nVar = qb2.nc.D;
        if (nVar != null && (k4Var = nVar.f422710f) != null) {
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            AppCompatActivity context = finderLiveDelManagerUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (str == null) {
                str = "";
            }
            ((v52.f1) e0Var).fa(context, null, str, finderLiveDelManagerUI, k4Var, null);
        }
        return oh5.f0.f319900a;
    }
}
