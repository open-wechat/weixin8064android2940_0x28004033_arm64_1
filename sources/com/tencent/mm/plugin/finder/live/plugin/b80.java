package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b80 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g80 f106070d;

    public b80(g80 g80Var) {
        this.f106070d = g80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveSingSongBannerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qb2.nc ncVar = qb2.nc.f334681a;
        boolean z16 = qb2.nc.f334689e;
        g80 g80Var = this.f106070d;
        if (z16) {
            k72.f fVar = (k72.f) g80Var.T0(k72.f.class);
            if (fVar != null) {
                fVar.T3();
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434015q1;
            JSONObject jSONObject = new JSONObject();
            yc2.c1[] c1VarArr = yc2.c1.f433768d;
            jSONObject.put("type", "2");
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        } else {
            aj0.c.e(g80Var.f106722q, aj0.b.f3777l2, null, 2, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC2;
            yc2.q3 q3Var = yc2.q3.f434386u1;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "2");
            yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveSingSongBannerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
