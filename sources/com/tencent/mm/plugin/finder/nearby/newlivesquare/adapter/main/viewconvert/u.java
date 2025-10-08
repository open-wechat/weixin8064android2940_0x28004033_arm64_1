package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.f14;
import wq4.h91;
import wq4.i91;
import wq4.yw3;
import wq4.z81;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f115010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z81 f115011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i91 f115012f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115013g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ug2.g f115014h;

    public u(v vVar, z81 z81Var, i91 i91Var, c75.s0 s0Var, ug2.g gVar) {
        this.f115010d = vVar;
        this.f115011e = z81Var;
        this.f115012f = i91Var;
        this.f115013g = s0Var;
        this.f115014h = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        yw3 lite_app_info;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = this.f115011e.C;
        i91 i91Var = this.f115012f;
        String str = i91Var.f401419h;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        v vVar = this.f115010d;
        vVar.getClass();
        if (finderJumpInfo != null && (lite_app_info = finderJumpInfo.getLite_app_info()) != null && (string = lite_app_info.getString(2)) != null) {
            str2 = string;
        }
        try {
            JSONObject jSONObject = str2.length() > 0 ? new JSONObject(str2) : new JSONObject();
            jSONObject.put("jump_bypass_buffer", str);
            yw3 lite_app_info2 = finderJumpInfo != null ? finderJumpInfo.getLite_app_info() : null;
            if (lite_app_info2 != null) {
                lite_app_info2.set(2, jSONObject.toString());
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(vVar.f115032g, e16, "addBufferToQuery ", new Object[0]);
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        c75.s0 s0Var = this.f115013g;
        Context context = s0Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        f14Var.set(1, this.f115014h.f372848e.C);
        f14Var.set(4, 1);
        pa.Mf(paVar, context, f14Var, null, null, 8, null);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        vVar.getClass();
        d05.z zVar = d05.z.f207384a;
        boolean z16 = context2 instanceof AppCompatActivity;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
        al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("topic_id", vVar.f115030e);
        LinkedList product_item = i91Var.f401417f;
        kotlin.jvm.internal.o.f(product_item, "product_item");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(product_item, 10));
        Iterator it = product_item.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((h91) it.next()).f400627i));
        }
        jSONObject2.put("product_id_list", ph5.n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null));
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        String strR = wk5.i0.r(string2, ",", ";", false);
        d05.z zVar2 = d05.z.f207384a;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qh2.w wVar = (qh2.w) zVar2.a(appCompatActivity).a(qh2.w.class);
        if (wVar != null) {
            wVar.D3(al2VarJ3.getString(1), "main_page_topic_card", strR);
        }
        com.tencent.mm.sdk.platformtools.m2.j(vVar.f115032g, "report click with json ".concat(strR), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
