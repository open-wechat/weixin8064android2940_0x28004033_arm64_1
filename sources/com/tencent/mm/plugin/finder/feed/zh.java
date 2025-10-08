package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class zh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ei f105431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(ei eiVar) {
        super(1);
        this.f105431d = eiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qb2.k4 k4Var;
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveProfileWidgetJumpEmptyUIC", "goToFinderLive to:" + str, null);
        xd2.n nVar = qb2.nc.D;
        if (nVar != null && (k4Var = nVar.f422710f) != null) {
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            ei eiVar = this.f105431d;
            Activity context = eiVar.getContext();
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Activity context2 = eiVar.getContext();
            ((v52.f1) e0Var).fa(context, null, str2, context2 instanceof MMActivity ? (MMActivity) context2 : null, k4Var, null);
        }
        return oh5.f0.f319900a;
    }
}
