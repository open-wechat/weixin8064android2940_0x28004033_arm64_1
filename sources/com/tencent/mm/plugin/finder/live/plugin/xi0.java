package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.wo1;

/* loaded from: classes.dex */
public final class xi0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ lj0 f109013d;

    public xi0(lj0 lj0Var) {
        this.f109013d = lj0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveWishBannerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434340z1, this.f109013d.u1(), null, null, null, null, false, 124, null);
        int i16 = this.f109013d.f107339r;
        int size = this.f109013d.f107343v.size() - 1;
        if (i16 > size) {
            i16 = size;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        boolean z16 = ((aj0) this.f109013d.f107343v.get(i16)).f105984a instanceof wo1;
        ((zd2.v6) this.f109013d.P0(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, z16 ? xb5.t.f422310f : xb5.t.f422308d));
        if (z16) {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC2;
            yc2.q3 q3Var = yc2.q3.T1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWishBannerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
