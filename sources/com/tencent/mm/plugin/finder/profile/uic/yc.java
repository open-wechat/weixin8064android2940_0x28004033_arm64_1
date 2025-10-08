package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class yc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc f117520d;

    public yc(zc zcVar) {
        this.f117520d = zcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dz0.ra raVar = (dz0.ra) bv4.n0.c(dz0.ra.class);
        yc2.a1 a1Var = yc2.a1.f433727e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        jSONObject.put(oa.b.SOURCE, 2);
        ((f12.d1) raVar).da("finder.personalcenter.startlive", 60L, jSONObject);
        bv4.m mVarC = bv4.n0.c(dz0.ra.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        xc2.e.f422337a.c("finder.personalcenter.startlive", false, true);
        yc2.a1 a1Var2 = yc2.a1.f433727e;
        zc zcVar = this.f117520d;
        zcVar.G3((int) 2);
        zcVar.D3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
