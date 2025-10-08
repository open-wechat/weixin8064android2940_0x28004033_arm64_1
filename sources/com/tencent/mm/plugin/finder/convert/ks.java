package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.FinderFlowClickStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.gm6;
import wq4.vr2;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class ks implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ms f98223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f98224f;

    public ks(c75.s0 s0Var, ms msVar, RecyclerView recyclerView) {
        this.f98222d = s0Var;
        this.f98223e = msVar;
        this.f98224f = recyclerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        gm6 gm6Var;
        gm6 gm6Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileTemplateConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f98222d;
        sf2.c5 c5Var = (sf2.c5) s0Var.f20435i;
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String string = c5Var.f355295d.getString(0);
        String str = string == null ? "" : string;
        vr2 vr2Var = c5Var.f355295d;
        long j16 = vr2Var.getLong(1);
        wt2 wt2Var = (wt2) vr2Var.getCustom(23);
        String str2 = (wt2Var == null || (gm6Var2 = (gm6) wt2Var.getCustom(1)) == null) ? null : gm6Var2.f400051d;
        t2Var.T(context, 1, str, j16, 0L, str2 == null ? "" : str2);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            this.f98223e.getClass();
            oh5.g gVarA = oh5.h.a(new js(s0Var));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("page_type", "profile_mj_template");
                wt2 wt2Var2 = (wt2) vr2Var.getCustom(23);
                String str3 = (wt2Var2 == null || (gm6Var = (gm6) wt2Var2.getCustom(1)) == null) ? null : gm6Var.f400051d;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put("templateid", str3);
                jSONObject.put("finderusername", (String) ((oh5.n) gVarA).getValue());
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ProfileTemplateConvert", e16.getMessage(), null);
            }
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            String strR = wk5.i0.r(string2, ",", ";", false);
            RecyclerView recyclerView = this.f98224f;
            kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
            FinderFlowClickStruct finderFlowClickStruct = new FinderFlowClickStruct();
            finderFlowClickStruct.f54019d = al2VarJ3.getInteger(5);
            finderFlowClickStruct.f54020e = finderFlowClickStruct.b("SessionId", al2VarJ3.getString(0), true);
            finderFlowClickStruct.f54021f = finderFlowClickStruct.b("ContextId", al2VarJ3.getString(1), true);
            finderFlowClickStruct.f54022g = finderFlowClickStruct.b("ClickTabContextId", al2VarJ3.getString(2), true);
            finderFlowClickStruct.f54026k = nt0.kc.c();
            String string3 = al2VarJ3.getString(9);
            finderFlowClickStruct.f54027l = finderFlowClickStruct.b("PageTag", string3 != null ? wk5.i0.r(string3, ",", ";", false) : "", true);
            String string4 = f3Var.ae().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            finderFlowClickStruct.f54030o = finderFlowClickStruct.b("ScreenInfo", wk5.i0.r(string4, ",", ";", false), true);
            String string5 = f3Var.Kd(recyclerView).toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            finderFlowClickStruct.f54024i = finderFlowClickStruct.b("AllFeedInfo", wk5.i0.r(string5, ",", ";", false), true);
            finderFlowClickStruct.f54025j = qp2.j.f338748r.b(al2VarJ3.getInteger(5));
            finderFlowClickStruct.f54038w = finderFlowClickStruct.b("jump_id", al2VarJ3.getString(16), true);
            finderFlowClickStruct.f54039x = finderFlowClickStruct.b("udf_kv", wk5.i0.r(strR, ",", ";", false), true);
            finderFlowClickStruct.f54040y = 0L;
            finderFlowClickStruct.k();
            f3Var.Dg(finderFlowClickStruct);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileTemplateConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
