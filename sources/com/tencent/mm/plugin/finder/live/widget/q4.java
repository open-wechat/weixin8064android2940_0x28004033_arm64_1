package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.gk1;
import wq4.jy2;
import wq4.ox2;
import wq4.qs3;

/* loaded from: classes3.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f112889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gk1 f112890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(r4 r4Var, gk1 gk1Var) {
        super(2);
        this.f112889d = r4Var;
        this.f112890e = gk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qs3 it = (qs3) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(it, "it");
        r4 r4Var = this.f112889d;
        String str = r4Var.f112991d;
        StringBuilder sb6 = new StringBuilder("gamteam select value:");
        sb6.append(it.getInteger(1));
        sb6.append(", tip:");
        sb6.append(it.getString(0));
        sb6.append(", expose:");
        String string = it.getString(0);
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        gk1 gk1Var = this.f112890e;
        Integer numValueOf = gk1Var != null ? Integer.valueOf(gk1Var.getInteger(1)) : null;
        ox2 ox2Var = new ox2();
        ox2Var.f406867d = it.getInteger(1);
        jy2 jy2Var = new jy2();
        jy2 jy2Var2 = (jy2) it.getCustom(2);
        jy2Var.set(0, Integer.valueOf(jy2Var2 != null ? jy2Var2.getInteger(0) : 0));
        jy2 jy2Var3 = (jy2) it.getCustom(2);
        jy2Var.set(2, jy2Var3 != null ? jy2Var3.getList(2) : null);
        jy2Var.set(1, Integer.valueOf(iIntValue));
        ox2Var.f406868e = jy2Var;
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = r4Var.f112990c;
        qb2.dd ddVarJ = ncVar.j(iVar.R0());
        if (ddVarJ != null) {
            Context context = r4Var.f112988a.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long j16 = ((zd2.x0) iVar.S0().a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) iVar.S0().a(zd2.x0.class)).f444313m;
            p4 p4Var = new p4(this.f112889d, it, this.f112890e, iIntValue, numValueOf);
            qb2.e4 e4Var = (qb2.e4) ddVarJ;
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "setGameTeamMode liveId:" + j16 + " objectId:" + j17 + " gameTeamMode:" + ox2Var, null);
            i62.g gVar = new i62.g(j16, j17, ((zd2.v0) e4Var.l(zd2.v0.class)).f444195p, np2.c.e(context), 0, null, ox2Var, null, null, 0L, new qb2.b3(p4Var, context), null, 2480, null);
            gVar.q(context, context.getResources().getString(R.string.f9y), 500L);
            ma5.g gVarJ = gVar.j();
            if (context instanceof MMActivity) {
                gVarJ.m((c65.b) context);
            }
        }
        return oh5.f0.f319900a;
    }
}
