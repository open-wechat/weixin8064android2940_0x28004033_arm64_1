package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.openim.model.OpenImKefuStartChattingResultReceiver;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class r5 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r5 f176361d = new r5();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f176362e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f176363f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f176364g;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        f176362e = env;
        f176363f = msg;
        String str = (String) msg.f247333a.get("extInfo");
        if (str == null || str.length() == 0) {
            e(1, "extInfo empty");
            return true;
        }
        Object obj = msg.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        Integer numValueOf = obj instanceof String ? Integer.valueOf(Integer.parseInt((String) obj)) : obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 3;
        yb0.m2 m2VarA = env.a();
        com.tencent.mm.plugin.webview.core.q0 q0Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA : null;
        byte[] bArrB0 = q0Var != null ? q0Var.b0() : null;
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("finder_context", "");
        boolean zB = kotlin.jvm.internal.o.b(msg.f247333a.get("dismissSelf"), "true");
        f176364g = zB;
        boolean z16 = (iIntValue == 3 && zB) || iIntValue == 4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat scene: %s, extInfo: %s, dismissWebView: %s, needShowErrToast: %s", Integer.valueOf(iIntValue), str, Boolean.valueOf(f176364g), Boolean.valueOf(z16));
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat url invalid", null);
            e(1, "url empty");
        } else {
            boolean zB2 = kotlin.jvm.internal.o.b(msg.f247333a.get("halfScreen"), "true");
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
            openIMKefuStartConversationRequest.f68085d = env.f247396a;
            openIMKefuStartConversationRequest.f68087f = iIntValue;
            wq4.k4 k4Var = new wq4.k4();
            k4Var.f402867d = strOptString;
            k4Var.f402868e = strOptString;
            openIMKefuStartConversationRequest.f68090i = k4Var;
            openIMKefuStartConversationRequest.f68089h = zB2 ? 1 : mx0.f0.a(openIMKefuStartConversationRequest.f68087f);
            openIMKefuStartConversationRequest.f68094p = z16;
            openIMKefuStartConversationRequest.f68095q = openIMKefuStartConversationRequest.f68085d.getResources().getString(R.string.hez);
            openIMKefuStartConversationRequest.f68103y = strOptString2;
            Intent intent = new Intent();
            openIMKefuStartConversationRequest.f68101w = intent;
            Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
            kotlin.jvm.internal.o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
            intent.putExtra("key_result_receiver", new OpenImKefuStartChattingResultReceiver(handlerCreateFreeHandler, new q5()));
            openIMKefuStartConversationRequest.f68101w.putExtra("key_spam_context", bArrB0);
            mx0.z zVar = (mx0.z) bv4.n0.c(mx0.z.class);
            if (zVar != null) {
                ((ox0.y1) zVar).da(openIMKefuStartConversationRequest);
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 412;
    }

    @Override // gj4.q2
    public String c() {
        return "openCustomerServiceChat";
    }

    public final void e(int i16, String str) {
        gj4.g gVar;
        HashMap map = new HashMap();
        map.put("err_code", Integer.valueOf(i16));
        gj4.j jVar = f176362e;
        if (jVar != null && (gVar = jVar.f247399d) != null) {
            gj4.y2 y2Var = f176363f;
            String str2 = y2Var != null ? y2Var.f247558c : null;
            StringBuilder sb6 = new StringBuilder();
            gj4.y2 y2Var2 = f176363f;
            sb6.append(y2Var2 != null ? y2Var2.f247564i : null);
            sb6.append(':');
            sb6.append(str);
            gVar.c(str2, sb6.toString(), map);
        }
        gj4.j jVar2 = f176362e;
        Context context = jVar2 != null ? jVar2.f247396a : null;
        if (f176364g && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        f176362e = null;
    }
}
