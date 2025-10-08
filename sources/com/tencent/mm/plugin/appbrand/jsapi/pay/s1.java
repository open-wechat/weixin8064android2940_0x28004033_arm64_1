package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.util.SparseArray;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.jsapi.base.ReportSubmitFormTask;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class s1 extends com.tencent.mm.plugin.appbrand.jsapi.f implements com.tencent.mm.plugin.appbrand.jsapi.g {
    public static final int CTRL_INDEX = 57;
    public static final String NAME = "requestPayment";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, JSONObject jSONObject, int i16) {
        throw new UnsupportedOperationException();
    }

    public void D(oe oeVar, int i16) throws JSONException {
        Object obj;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) oeVar.f77595b;
        int i17 = oeVar.f77598e;
        JSONObject jSONObject = oeVar.f77597d;
        JSONObject jSONObject2 = oeVar.f77596c;
        if (jSONObject2 == null) {
            E(i16, 4);
            c0Var.a(i17, o("fail:invalid data"));
            return;
        }
        k6 k6Var = (k6) c0Var.getRuntime();
        Activity activityU = k6Var.U();
        if (activityU == null) {
            E(i16, 4);
            c0Var.a(i17, o("fail:internal error invalid android context"));
            return;
        }
        String strT = ym5.l.t(k6Var.d0().getCurrentUrl(), 0, 1024);
        String str = k6Var.a0().f28810x;
        String str2 = k6Var.a0().f72848d;
        try {
            if (!f.d(c0Var, jSONObject2, jSONObject, true)) {
                E(i16, 4);
                c0Var.a(i17, o("fail illegal appId"));
                return;
            }
            jSONObject2.put("key_appbrand_from_path", strT);
            WCPaySessionInfoRecorder$JsApiPayInfo wCPaySessionInfoRecorder$JsApiPayInfo = (WCPaySessionInfoRecorder$JsApiPayInfo) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(String.format("%s,%s", str, c0Var.getAppId())), q1.class);
            if (wCPaySessionInfoRecorder$JsApiPayInfo != null) {
                jSONObject2.put("key_chat_type", wCPaySessionInfoRecorder$JsApiPayInfo.f170804d.f170905d);
                jSONObject2.put("key_send_type", wCPaySessionInfoRecorder$JsApiPayInfo.f170805e.f170947d);
                jSONObject2.put("key_qrcode_session_type", wCPaySessionInfoRecorder$JsApiPayInfo.f170806f.f170931d);
                jSONObject2.put("key_qrcode_session_name", wCPaySessionInfoRecorder$JsApiPayInfo.f170807g);
                jSONObject2.put("key_qrcode_timeline_objid", wCPaySessionInfoRecorder$JsApiPayInfo.f170808h);
                jSONObject2.put("key_qrcode_msg_svrid", wCPaySessionInfoRecorder$JsApiPayInfo.f170809i);
                jSONObject2.put("key_qrcode_msg_send_user", wCPaySessionInfoRecorder$JsApiPayInfo.f170810m);
            }
            PString pString = new PString();
            SparseArray sparseArray = ((k6) c0Var.getRuntime()).f79154b2.f342747a;
            synchronized (sparseArray) {
                obj = sparseArray.get(i17, null);
            }
            r61.g gVar = (r61.g) obj;
            String strOptString = jSONObject2.optString("requestId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "requestId:%s", strOptString);
            E(i16, 5);
            if (!AppBrandJsApiPayService.INSTANCE.startPay(activityU, c0Var, k6Var.H1(), jSONObject2, new p1(this, c0Var, i17, gVar, strOptString), pString)) {
                c0Var.a(i17, o("fail"));
                return;
            }
            if (jSONObject2.optBoolean("grantMessageQuota", true)) {
                p5 p5VarL0 = c0Var instanceof p5 ? (p5) c0Var : ((t8) c0Var).l0();
                String str3 = pString.value;
                if (p5VarL0 == null) {
                    return;
                }
                ReportSubmitFormTask reportSubmitFormTask = new ReportSubmitFormTask(p5VarL0.getRuntime().i0());
                reportSubmitFormTask.f75384f = 0;
                reportSubmitFormTask.f75386h = str3.replace("prepay_id=", "");
                reportSubmitFormTask.f75387i = p5VarL0.e1();
                reportSubmitFormTask.d();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestPayment", e16.getMessage(), null);
            E(i16, 4);
            c0Var.a(i17, o("fail"));
        }
    }

    public final void E(int i16, int i17) {
        if (i16 == 84) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29733, Integer.valueOf(i17), 2);
        }
    }

    public void i(oe oeVar) throws JSONException {
        D(oeVar, 0);
    }
}
