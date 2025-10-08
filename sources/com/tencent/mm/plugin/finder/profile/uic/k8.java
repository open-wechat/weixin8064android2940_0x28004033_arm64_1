package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class k8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f117023e;

    public k8(lb lbVar, y42.l0 l0Var) {
        this.f117022d = lbVar;
        this.f117023e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleMessageBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        lb lbVar = this.f117022d;
        y42.t2.g(t2Var, lbVar.getContext(), this.f117023e, 0, null, 12, null);
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        mj2.b bVar = mj2.g.f305610e;
        Activity context2 = lbVar.getContext();
        y42.l0 l0Var = this.f117023e;
        JSONObject jSONObjectA = bVar.a(context2, l0Var.f429607a);
        b32.s1 s1Var = l0Var.f429621k;
        jSONObjectA.put("finderusername", s1Var != null ? s1Var.O0() : "");
        fk2.p5.e(fk2.p5.f230556a, al2VarJ3, "menu", 1, jSONObjectA, false, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleMessageBtn$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
