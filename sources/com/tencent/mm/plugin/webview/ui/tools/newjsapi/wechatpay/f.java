package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.plugin.lite.r;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f176487b;

    public f(gj4.j jVar, y2 y2Var) {
        this.f176486a = jVar;
        this.f176487b = y2Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        boolean z16;
        m2.j("MicroMsg.JsApiRequestMedicalInsurancePay", "actionName:" + str + " data:" + obj, null);
        boolean zB = o.b(str, "reportPayResult");
        gj4.j jVar = this.f176486a;
        y2 y2Var = this.f176487b;
        if (!zB) {
            m2.e("MicroMsg.JsApiRequestMedicalInsurancePay", "wrong actionName", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            try {
                z16 = true;
                if (!jSONObject.has("result")) {
                    z16 = false;
                }
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string = z16 ? jSONObject.getString("result") : null;
            if (o.b(string, oa.b.SUCCESS)) {
                m2.j("MicroMsg.JsApiRequestMedicalInsurancePay", oa.b.SUCCESS, null);
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", i.b(jSONObject));
            } else {
                m2.e("MicroMsg.JsApiRequestMedicalInsurancePay", "fail", null);
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", i.b(jSONObject));
            }
        } else {
            m2.e("MicroMsg.JsApiRequestMedicalInsurancePay", "wrong data", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
        return false;
    }
}
