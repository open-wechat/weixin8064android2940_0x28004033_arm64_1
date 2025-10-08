package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ge implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ je f124247d;

    /* renamed from: e */
    public final /* synthetic */ Context f124248e;

    public ge(je jeVar, Context context) {
        this.f124247d = jeVar;
        this.f124248e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPoiClaimPanel$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        je jeVar = this.f124247d;
        CheckBox checkBox = jeVar.f124433d;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        CheckBox checkBox2 = jeVar.f124433d;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        jeVar.f124437h = checkBox2.isChecked();
        if (jeVar.f124437h) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = jeVar.f124435f;
            if (o3Var == null) {
                kotlin.jvm.internal.o.o("bottomDialog");
                throw null;
            }
            o3Var.v(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_option", "agree");
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            Context context = this.f124248e;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var, 1, "poi_channelclaim_page", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
        } else {
            com.tencent.mm.ui.widget.dialog.o3 o3Var2 = jeVar.f124435f;
            if (o3Var2 == null) {
                kotlin.jvm.internal.o.o("bottomDialog");
                throw null;
            }
            o3Var2.v(1);
            com.tencent.mm.ui.widget.dialog.o3 o3Var3 = jeVar.f124435f;
            if (o3Var3 == null) {
                kotlin.jvm.internal.o.o("bottomDialog");
                throw null;
            }
            o3Var3.x(jeVar.getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPoiClaimPanel$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
