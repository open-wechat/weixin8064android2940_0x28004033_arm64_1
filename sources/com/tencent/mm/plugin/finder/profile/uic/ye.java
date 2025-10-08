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
public final class ye implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ bf f117522d;

    /* renamed from: e */
    public final /* synthetic */ mj2.a f117523e;

    public ye(bf bfVar, mj2.a aVar) {
        this.f117522d = bfVar;
        this.f117523e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileServiceMenuUIC$refreshMenu$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        bf bfVar = this.f117522d;
        Activity context = bfVar.getContext();
        mj2.a aVar = this.f117523e;
        y42.t2.g(t2Var, context, aVar.f305602d, 0, null, 12, null);
        Activity context2 = bfVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObjectA = mj2.g.f305610e.a(bfVar.getContext(), aVar.f305602d.f429607a);
        b32.s1 s1Var = aVar.f305602d.f429621k;
        jSONObjectA.put("finderusername", s1Var != null ? s1Var.O0() : "");
        fk2.p5.e(fk2.p5.f230556a, al2VarJ3, "menu", 1, jSONObjectA, false, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileServiceMenuUIC$refreshMenu$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
