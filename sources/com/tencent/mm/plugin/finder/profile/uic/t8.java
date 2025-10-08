package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import gf5.jx;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class t8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx f117348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f117349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vc0 f117350f;

    public t8(jx jxVar, lb lbVar, vc0 vc0Var) {
        this.f117348d = jxVar;
        this.f117349e = lbVar;
        this.f117350f = vc0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleRadioPlayBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x74.e eVar = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
        eVar.f421297c = this.f117350f.f245476d;
        x74.f fVar = eVar.f421313s;
        Map map = fVar.f421321d;
        lb lbVar = this.f117349e;
        map.put("finderusername", lbVar.getUsername());
        fVar.f421320c = x74.l.f421331a.i(lbVar.getContext());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "handleRadioPlayBtn play categoryId: " + this.f117348d.c() + ", userName: " + lbVar.getUsername(), null);
        if (lbVar.getFragmentMode()) {
            ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).sb(null, null, this.f117348d, null, eVar);
        } else {
            vj.h9.d(((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka(), lbVar.getContext(), true, null, eVar, this.f117348d, null, this.f117350f, null, 164, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleRadioPlayBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
