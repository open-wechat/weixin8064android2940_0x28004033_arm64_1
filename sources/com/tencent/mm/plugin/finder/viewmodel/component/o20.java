package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class o20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f127247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kr2 f127248f;

    public o20(t40 t40Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var) {
        this.f127246d = t40Var;
        this.f127247e = raVar;
        this.f127248f = kr2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        kr2 kr2Var;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        t40 t40Var = this.f127246d;
        pp2.qa.te(qaVar, 2, ((wd2.p4) t40Var.O3()).f391033r.f288469b, ((wd2.p4) t40Var.O3()).f391033r.f288470c, null, 8, null);
        pp2.n7 n7VarO3 = t40Var.O3();
        Intent intent = new Intent();
        intent.putExtra("POST_BTN_CLICK_SCENE_KEY", 1);
        x52.nl nlVar = x52.nl.f420402a;
        ((wd2.p4) n7VarO3).C3(intent, ((Number) x52.nl.J4.p()).intValue() == 1);
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
        yc2.h0.f433913i.m(yc2.n3.f434160e);
        bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa qaVar2 = (pp2.qa) mVarC2;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar2, 2L, "", null, 4, null);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f127247e;
        if (raVar != null && (kr2Var = this.f127248f) != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVar, kr2Var, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("finderprofile.startlive");
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("FinderEntrance", new int[]{1010});
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("TLPersonalCenter", new int[]{1010});
            dz0.ra raVar2 = (dz0.ra) bv4.n0.c(dz0.ra.class);
            yc2.a1 a1Var2 = yc2.a1.f433727e;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            lk2 lk2Var = raVar.field_ctrInfo;
            if (lk2Var == null || (str = lk2Var.f404138h) == null) {
                str = "";
            }
            jSONObject.put("reddot_id", str);
            jSONObject.put(oa.b.SOURCE, 1);
            ((f12.d1) raVar2).sa(60L, jSONObject);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPostBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
