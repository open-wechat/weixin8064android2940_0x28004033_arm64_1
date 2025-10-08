package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.jo1;
import wq4.jp1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f110707d;

    public j3(l3 l3Var) {
        this.f110707d = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        jp1 jp1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveGiftWallTopFirstDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.T1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 7);
        l3 l3Var = this.f110707d;
        jo1 jo1Var = l3Var.f110760h;
        if (jo1Var == null || (string = jo1Var.getString(0)) == null) {
            string = "";
        }
        jSONObject.put("gift_id", string);
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        com.tencent.mm.sdk.platformtools.m2.j(l3Var.f110761i, "[modSwitch]", null);
        ms0 ms0VarE = rb2.f1.f343955u.e(true);
        tb2.e eVar = nc.E;
        long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        tb2.e eVar2 = nc.E;
        rb2.f1 f1Var = new rb2.f1(j16, eVar2 != null ? ((zd2.x0) eVar2.a(zd2.x0.class)).f444313m : 0L, 1, ms0VarE);
        qp2.j.r(f1Var, l3Var.f111732d, null, 0L, 6, null);
        f1Var.j().K(new k3(l3Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveGiftWallTopFirstDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
