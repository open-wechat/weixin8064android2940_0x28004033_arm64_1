package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.nx4;

/* loaded from: classes2.dex */
public final class ie implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ je f124354a;

    /* renamed from: b */
    public final /* synthetic */ Context f124355b;

    public ie(je jeVar, Context context) {
        this.f124354a = jeVar;
        this.f124355b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() throws JSONException {
        je jeVar = this.f124354a;
        if (jeVar.f124437h) {
            nx4 nx4Var = jeVar.f124436g;
            if (nx4Var != null) {
                if (nx4Var.getInteger(2) != 0 && nx4Var.getInteger(3) != 0 && nx4Var.getInteger(4) != 1) {
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    Context context = jeVar.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    fk2.f3.Ma(f3Var, 0, "poi_channelclaim_submitbutton", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", nx4Var.getString(5));
                oq4.l.j(jeVar.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
            com.tencent.mm.ui.widget.dialog.o3 o3Var = jeVar.f124435f;
            if (o3Var == null) {
                kotlin.jvm.internal.o.o("bottomDialog");
                throw null;
            }
            o3Var.z();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_option", "nextstep");
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            fk2.f3 f3Var2 = (fk2.f3) mVarC2;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            Context context2 = this.f124355b;
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            fk2.f3.Ma(f3Var2, 1, "poi_channelclaim_page", strR, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
        }
    }
}
