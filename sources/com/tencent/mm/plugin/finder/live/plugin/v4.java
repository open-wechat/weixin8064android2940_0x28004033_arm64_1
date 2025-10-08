package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.HashMap;
import wq4.jp1;
import wq4.ky1;

/* loaded from: classes.dex */
public final class v4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ky1 f108625a;

    public v4(ky1 ky1Var) {
        this.f108625a = ky1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String str;
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var == null || (str = v0Var.f444185n) == null) {
                str = "";
            }
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            long j18 = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0);
            String string = this.f108625a.getString(0);
            if (string == null) {
                string = "";
            }
            p0Var.getClass();
            HashMap map = new HashMap();
            map.put("finder_username", str);
            map.put("liveId", String.valueOf(j18));
            map.put("bannerid", string);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.r1 r1Var = yc2.r1.V1;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            pp2.qa.w4(qaVar, r1Var, map, strC == null ? "" : strC, "1002", null, null, false, 112, null);
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveHotBannerExposed bannerid=".concat(string), null);
        }
    }
}
