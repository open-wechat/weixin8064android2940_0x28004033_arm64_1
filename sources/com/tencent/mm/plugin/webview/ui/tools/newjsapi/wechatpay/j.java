package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.plugin.lite.r;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f176492b;

    public j(gj4.j jVar, y2 y2Var) {
        this.f176491a = jVar;
        this.f176492b = y2Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        m2.j("MicroMsg.JsApiRequestMerchantTransfer", "actionName:" + str + " data:" + obj, null);
        boolean zB = o.b(str, "reportMerchantTransferResult");
        gj4.j jVar = this.f176491a;
        y2 y2Var = this.f176492b;
        if (!zB) {
            m2.e("MicroMsg.JsApiRequestMerchantTransfer", "wrong actionName", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            boolean z16 = true;
            try {
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string = jSONObject.has("result") ? jSONObject.getString("result") : null;
            if (o.b(string, oa.b.SUCCESS)) {
                m2.j("MicroMsg.JsApiRequestMerchantTransfer", oa.b.SUCCESS, null);
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", i.b(jSONObject));
            } else {
                try {
                    if (!jSONObject.has("result")) {
                        z16 = false;
                    }
                } catch (Exception e17) {
                    m2.m("safeGetString", "", e17);
                }
                String string2 = z16 ? jSONObject.getString("result") : null;
                if (o.b(string2, "cancel")) {
                    m2.j("MicroMsg.JsApiRequestMerchantTransfer", "cancel", null);
                    jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":cancel", i.b(jSONObject));
                } else {
                    m2.e("MicroMsg.JsApiRequestMerchantTransfer", "fail", null);
                    jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", i.b(jSONObject));
                }
            }
        } else {
            m2.e("MicroMsg.JsApiRequestMerchantTransfer", "wrong data", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
        return false;
    }
}
