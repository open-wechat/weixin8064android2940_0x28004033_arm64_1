package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import wq4.a04;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class ly extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ cz f107373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly(cz czVar) {
        super(1);
        this.f107373d = czVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qb2.k4 k4Var;
        kn knVar;
        dm dmVar;
        String str;
        String str2 = (String) obj;
        StringBuilder sb6 = new StringBuilder("goToFinderLive from:");
        cz czVar = this.f107373d;
        sb6.append(((zd2.v0) czVar.P0(zd2.v0.class)).f444185n);
        sb6.append(" to:");
        sb6.append(str2);
        String string = sb6.toString();
        String str3 = czVar.f106287q;
        com.tencent.mm.sdk.platformtools.m2.j(str3, string, null);
        xd2.n nVar = qb2.nc.D;
        if (nVar != null && (k4Var = nVar.f422710f) != null) {
            if (k4Var.f334560z == null) {
                k4Var.f334560z = new a04();
            }
            a04 a04Var = k4Var.f334560z;
            if (a04Var != null) {
                xd2.p pVarV3 = ((zd2.d4) czVar.P0(zd2.d4.class)).V3();
                if (pVarV3 == null || (str = pVarV3.f422721c) == null) {
                    str = "";
                }
                a04Var.set(9, str);
            }
            if (czVar.R && (knVar = (kn) czVar.W0(kn.class)) != null) {
                String sdkUserId = czVar.I;
                kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
                String strD1 = knVar.D1(sdkUserId, ((zd2.p2) knVar.P0(zd2.p2.class)).f443983m);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "getShowingBulletLiveMsgByUserId key:" + strD1, null);
                ViewGroup viewGroup = (ViewGroup) knVar.F.get(strD1);
                xa1 xa1Var = (viewGroup == null || (dmVar = (dm) knVar.A.get(viewGroup)) == null || !dmVar.f106402d.get()) ? null : dmVar.f106418t;
                if (xa1Var != null) {
                    a04 a04Var2 = k4Var.f334560z;
                    if (a04Var2 != null) {
                        a04Var2.set(16, j42.b.a(xa1Var));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str3, "goToFinderLive replayGift:" + xa1Var.hashCode(), null);
                }
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            String str4 = ex1.a.f224471n;
            kotlin.jvm.internal.o.f(str4, "getCurCommentscene(...)");
            h4Var.getClass();
            h4Var.f433939a = str4;
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            ViewGroup viewGroup2 = czVar.f3734d;
            Context context = viewGroup2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str5 = str2 == null ? "" : str2;
            Context context2 = viewGroup2.getContext();
            ((v52.f1) e0Var).fa(context, null, str5, context2 instanceof MMActivity ? (MMActivity) context2 : null, k4Var, null);
        }
        return oh5.f0.f319900a;
    }
}
