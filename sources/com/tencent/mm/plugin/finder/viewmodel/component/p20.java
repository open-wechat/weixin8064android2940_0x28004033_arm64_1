package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class p20 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f127342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kr2 f127343f;

    public p20(t40 t40Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var) {
        this.f127341d = t40Var;
        this.f127342e = raVar;
        this.f127343f = kr2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        String str;
        kr2 kr2Var;
        String str2;
        lk2 lk2Var;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        boolean z16 = j9Var != null && j9Var.f99557a;
        t40 t40Var = this.f127341d;
        if (!z16) {
            View view = t40Var.f127853r;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$3", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$3", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = t40Var.f127853r;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$3", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$3", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String str3 = "";
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f127342e;
        if (raVar == null || (lk2Var = raVar.field_ctrInfo) == null || (str = lk2Var.f404138h) == null) {
            str = "";
        }
        if (kotlin.jvm.internal.o.b(str, t40Var.M)) {
            return;
        }
        t40Var.M = str;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "createLiveReddot FINDER_SELF_LIVE_ENTRANCE expose, time:" + nt0.kc.c(), null);
        if (raVar == null || (kr2Var = this.f127343f) == null) {
            return;
        }
        fk2.q2 q2Var = fk2.q2.f230565a;
        AppCompatActivity context = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.q2.i(q2Var, "4", raVar, kr2Var, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        pp2.z8.Q0(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), raVar, "finderprofile.startlive", nt0.kc.c(), false, 8, null);
        dz0.ra raVar2 = (dz0.ra) bv4.n0.c(dz0.ra.class);
        yc2.a1 a1Var = yc2.a1.f433727e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        lk2 lk2Var2 = raVar.field_ctrInfo;
        if (lk2Var2 != null && (str2 = lk2Var2.f404138h) != null) {
            str3 = str2;
        }
        jSONObject.put("reddot_id", str3);
        jSONObject.put(oa.b.SOURCE, 1);
        ((f12.d1) raVar2).sa(60L, jSONObject);
    }
}
