package a51;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.openim.model.OpenImKefuStartChattingResultReceiver;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.d2;
import com.tencent.mm.ui.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import mx0.f0;
import mx0.z;
import org.json.JSONException;
import org.json.JSONObject;
import ox0.x1;
import ox0.y1;
import wq4.k4;
import wq4.mp4;
import wq4.ro4;

/* loaded from: classes7.dex */
public class d extends f {
    private static final int CTRL_INDEX = 1040;
    private static final String NAME = "openCustomerServiceChat";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        k6 k6VarT1;
        String strOptString = data != null ? data.optString("extInfo") : null;
        m2.j("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat extInfo: %s", strOptString);
        if (strOptString == null || strOptString.length() == 0) {
            F(lVar, i16, 1, "extInfo empty");
            return;
        }
        JSONObject jSONObject = new JSONObject(strOptString);
        String strOptString2 = jSONObject.optString("url");
        if (strOptString2 == null || strOptString2.length() == 0) {
            m2.e("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat url invalid", null);
            F(lVar, i16, 1, "url empty");
            return;
        }
        o.g(data, "data");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 8);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strOptString3 = jSONObject.optString("url", "");
        String strOptString4 = jSONObject.optString("finder_context", "");
        ts4.a aVar = new ts4.a(2);
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        openIMKefuStartConversationRequest.f68085d = lVar != null ? lVar.getContext() : null;
        openIMKefuStartConversationRequest.f68086e = jCurrentTimeMillis;
        openIMKefuStartConversationRequest.f68087f = iOptInt;
        openIMKefuStartConversationRequest.f68103y = strOptString4;
        k4 k4Var = new k4();
        k4Var.f402867d = strOptString3;
        ro4 ro4Var = new ro4();
        ro4Var.f409205f = strOptString3;
        ro4Var.f409203d = openIMKefuStartConversationRequest.f68087f;
        ro4Var.f409204e = G(lVar, jSONObject, data);
        k4Var.f402870g = ro4Var;
        openIMKefuStartConversationRequest.f68090i = k4Var;
        openIMKefuStartConversationRequest.f68089h = f0.a(openIMKefuStartConversationRequest.f68087f);
        mp4 mp4Var = new mp4();
        boolean zOptBoolean = data.optBoolean("showMessageCard", false);
        mp4Var.f405075d = zOptBoolean;
        if (zOptBoolean) {
            mp4Var.f405076e = data.optString("sendMessageTitle");
            mp4Var.f405077f = data.optString("sendMessagePath");
            String strOptString5 = data.optString("sendMessageImg");
            mp4Var.f405078g = strOptString5;
            mp4Var.f405079h = x8.K0(strOptString5);
            if (lVar instanceof c0) {
                mp4Var.f405080i = j2.b(j2.e(((c0) lVar).l0(), mp4Var.f405078g, true));
            }
            if (D()) {
                mp4Var.f405091w = data.optString("sendMessageHintTitle");
                JSONObject jSONObjectOptJSONObject = data.optJSONObject("sendMessageParam");
                mp4Var.f405092x = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
            }
        }
        if (lVar instanceof c0) {
            h7 h7VarL0 = ((c0) lVar).l0();
            AppBrandSysConfigWC appBrandSysConfigWCI0 = (h7VarL0 == null || (k6VarT1 = h7VarL0.T1()) == null) ? null : k6VarT1.i0();
            if (appBrandSysConfigWCI0 != null) {
                mp4Var.f405081m = h7VarL0.getAppId();
                mp4Var.f405082n = AppBrandRuntimeWCAccessible.a(lVar);
                mp4Var.f405083o = appBrandSysConfigWCI0.f258266d;
                mp4Var.f405084p = appBrandSysConfigWCI0.f258268f;
                mp4Var.f405085q = appBrandSysConfigWCI0.f258277r.f71036d;
                mp4Var.f405086r = appBrandSysConfigWCI0.f258277r.pkgVersion;
                mp4Var.f405087s = appBrandSysConfigWCI0.f258277r.f71012md5;
                mp4Var.f405089u = h7VarL0.e1();
                mp4Var.f405090v = l9.b(h7VarL0.getAppId());
            }
        }
        openIMKefuStartConversationRequest.f68102x.putExtra("key_appbrand_chat_info", mp4Var.toByteArray());
        Intent intent = openIMKefuStartConversationRequest.f68102x;
        String appId = lVar != null ? lVar.getAppId() : null;
        data.put("appId", appId != null ? appId : "");
        intent.putExtra("key_appbrand_check_bind_info", data.toString());
        Intent intent2 = new Intent();
        openIMKefuStartConversationRequest.f68101w = intent2;
        Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
        o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
        intent2.putExtra("key_result_receiver", new OpenImKefuStartChattingResultReceiver(handlerCreateFreeHandler, new c(this, lVar, i16, aVar)));
        C(openIMKefuStartConversationRequest);
        if (lVar instanceof x) {
            int iA = je.a.a(this);
            z zVar = (z) n0.c(z.class);
            if (zVar != null) {
                a aVar2 = new a(iA, aVar);
                ((y1) zVar).aa(openIMKefuStartConversationRequest);
                m2.j("MicroMsg.OpenIMKefuStartConversationService", "startConversationForRequest %s", openIMKefuStartConversationRequest);
                Intent intent3 = openIMKefuStartConversationRequest.f68101w;
                if (intent3 == null) {
                    intent3 = new Intent();
                }
                intent3.putExtra("key_start_conversation_request", openIMKefuStartConversationRequest);
                intent3.putExtras(openIMKefuStartConversationRequest.f68102x);
                intent3.setClassName(openIMKefuStartConversationRequest.f68085d, "com.tencent.mm.openim.ui.OpenIMKefuConfirmUI");
                if (!(openIMKefuStartConversationRequest.f68085d instanceof Activity)) {
                    intent3.addFlags(268435456);
                }
                if (d2.a(openIMKefuStartConversationRequest.f68085d, true, new Intent[]{intent3}, new Object[0])) {
                    m2.e("MicroMsg.OpenIMKefuStartConversationService", "startConversationForResult hit duplicated start", null);
                } else {
                    Context context = openIMKefuStartConversationRequest.f68085d;
                    if (context instanceof MMActivity) {
                        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                        ((MMActivity) context).mmStartActivityForResult((v9) aVar2, intent3, iA);
                    } else if (context instanceof MMFragmentActivity) {
                        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                        ((MMFragmentActivity) context).mmStartActivityForResult(new x1(aVar2), intent3, iA);
                    } else {
                        m2.e("MicroMsg.OpenIMKefuStartConversationService", "startConversationForRequest context is not MMActivity or MMFragmentActivity", null);
                        intent3.addFlags(268435456);
                        Context context2 = openIMKefuStartConversationRequest.f68085d;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent3);
                        Collections.reverse(arrayList);
                        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/openim/model/OpenIMKefuStartConversationService", "startConversationForResult", "(Lcom/tencent/mm/openim/api/OpenIMKefuStartConversationRequest;ILcom/tencent/mm/ui/MMActivity$IMMOnActivityResult;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context2.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context2, "com/tencent/mm/openim/model/OpenIMKefuStartConversationService", "startConversationForResult", "(Lcom/tencent/mm/openim/api/OpenIMKefuStartConversationRequest;ILcom/tencent/mm/ui/MMActivity$IMMOnActivityResult;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        Intent intent4 = new Intent();
                        intent4.putExtra("key_result_err_code", 0);
                        intent4.putExtra("key_result_err_msg", "ok");
                        aVar2.mmOnActivityResult(iA, 1, intent4);
                    }
                }
            }
        } else {
            aVar.b();
            z zVar2 = (z) n0.c(z.class);
            if (zVar2 != null) {
                ((y1) zVar2).da(openIMKefuStartConversationRequest);
            }
        }
        m2.j("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat scene: %s, data: %s", Integer.valueOf(iOptInt), data);
    }

    public void C(OpenIMKefuStartConversationRequest request) {
        o.g(request, "request");
    }

    public boolean D() {
        return false;
    }

    public final String E(int i16, String str) {
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        if (i16 == 0) {
            String strR = r("ok", map);
            o.d(strR);
            return strR;
        }
        String strR2 = r("fail " + str, map);
        o.d(strR2);
        return strR2;
    }

    public final void F(l lVar, int i16, int i17, String str) {
        if (lVar != null) {
            lVar.a(i16, E(i17, str));
        }
    }

    public String G(l lVar, JSONObject extInfo, JSONObject data) {
        o.g(extInfo, "extInfo");
        o.g(data, "data");
        String appId = lVar != null ? lVar.getAppId() : null;
        return appId == null ? "" : appId;
    }
}
