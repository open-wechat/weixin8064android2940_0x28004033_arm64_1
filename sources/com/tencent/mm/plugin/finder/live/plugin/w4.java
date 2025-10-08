package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.ky1;

/* loaded from: classes.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f108796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ky1 f108797e;

    public w4(x4 x4Var, ky1 ky1Var) {
        this.f108796d = x4Var;
        this.f108797e = ky1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        jp1 jp1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCloseBannerAdapter$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x4 x4Var = this.f108796d;
        String str2 = x4Var.f108950e;
        StringBuilder sb6 = new StringBuilder(" click, activityICon:");
        ky1 ky1Var = this.f108797e;
        sb6.append(ky1Var.getString(1));
        sb6.append(", action_url:");
        sb6.append(ky1Var.getString(4));
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var == null || (str = v0Var.f444185n) == null) {
            str = "";
        }
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        long j16 = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0);
        String string = ky1Var.getString(0);
        if (string == null) {
            string = "";
        }
        p0Var.getClass();
        HashMap map = new HashMap();
        map.put("finder_username", str);
        map.put("liveId", String.valueOf(j16));
        map.put("bannerid", string);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434280d2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        pp2.qa.j5(qaVar, q1Var, map, strC == null ? "" : strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveHotBannerClick bannerid=".concat(string), null);
        dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
        Context context = x4Var.f108949d;
        String string2 = ky1Var.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).ef(context, null, 4, string2);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = 4;
        objArr[1] = 2;
        objArr[2] = Long.valueOf(nt0.kc.c());
        objArr[3] = np2.c.e(x4Var.f108949d);
        objArr[4] = "";
        String string3 = ky1Var.getString(0);
        if (string3 == null) {
            string3 = "";
        }
        objArr[5] = string3;
        g0Var.c(22748, objArr);
        if (ky1Var.getInteger(7) == 1) {
            wq4.hj0 hj0Var = new wq4.hj0();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedActionType", 70);
            String string4 = ky1Var.getString(0);
            jSONObject.put(gl.d4.COL_ID, string4 != null ? string4 : "");
            hj0Var.set(3, jSONObject.toString());
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).yc(null, 18054, hj0Var);
        } else {
            String string5 = ky1Var.getString(0);
            if (string5 != null) {
                String str3 = string5.length() > 0 ? string5 : null;
                if (str3 != null) {
                    new i62.d(str3).j();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCloseBannerAdapter$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
