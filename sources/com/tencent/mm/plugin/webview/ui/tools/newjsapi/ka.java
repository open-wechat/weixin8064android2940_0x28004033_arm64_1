package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ka extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ka f176184d = new ka();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException, NumberFormatException {
        int intExtra;
        long j16;
        long j17;
        String str;
        long j18;
        long jLongValue;
        long jLongValue2;
        Intent intent;
        Intent intent2;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendMessageToLiteApp", "JsApiSendMessageToLiteApp", null);
        Object obj = ((HashMap) msg.f247333a).get("target");
        String str2 = obj instanceof String ? (String) obj : null;
        JSONObject jSONObject = str2 != null ? new JSONObject(str2) : new JSONObject();
        String strOptString = jSONObject.optString("type", "");
        if (kotlin.jvm.internal.o.b(strOptString, oa.b.SOURCE)) {
            Context context = env.f247396a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            Long lValueOf = (activity == null || (intent2 = activity.getIntent()) == null) ? null : Long.valueOf(intent2.getLongExtra("liteAppUuid", 0L));
            Long lValueOf2 = (activity == null || (intent = activity.getIntent()) == null) ? null : Long.valueOf(intent.getLongExtra("liteAppPageId", 0L));
            if (lValueOf != null && lValueOf2 != null) {
                jLongValue = lValueOf.longValue();
                jLongValue2 = lValueOf2.longValue();
                j16 = jLongValue;
                intExtra = 0;
                j18 = 0;
                str = "app.postmessage";
                j17 = jLongValue2;
            }
            intExtra = 0;
            str = "app.postmessage";
            j18 = 0;
            j16 = 0;
            j17 = 0;
        } else {
            if (kotlin.jvm.internal.o.b(strOptString, "liteapp")) {
                String strOptString2 = jSONObject.optString(gl.d4.COL_ID, "");
                kotlin.jvm.internal.o.d(strOptString2);
                List listB0 = wk5.n0.b0(strOptString2, new String[]{"_"}, false, 0, 6, null);
                if (listB0.size() == 2) {
                    jLongValue = Long.parseLong((String) listB0.get(0));
                    jLongValue2 = Long.parseLong((String) listB0.get(1));
                    j16 = jLongValue;
                    intExtra = 0;
                    j18 = 0;
                    str = "app.postmessage";
                    j17 = jLongValue2;
                }
            } else if (strOptString.equals("parent")) {
                yb0.m2 m2VarA = env.a();
                com.tencent.mm.plugin.webview.core.q0 q0Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA : null;
                long intExtra2 = q0Var != null ? q0Var.d0().getIntExtra("liteAppAppUuid", 0) : 0L;
                long intExtra3 = q0Var != null ? q0Var.d0().getIntExtra("liteAppPageId", 0) : 0L;
                intExtra = q0Var != null ? q0Var.d0().getIntExtra("liteAppNodeId", 0) : 0;
                j16 = intExtra2;
                j17 = intExtra3;
                str = StateEvent.Name.MESSAGE;
                j18 = 0;
            }
            intExtra = 0;
            str = "app.postmessage";
            j18 = 0;
            j16 = 0;
            j17 = 0;
        }
        gj4.g gVar = env.f247399d;
        if (j16 == j18 || j17 == j18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendMessageToLiteApp", "appUuid or pageId is 0", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "webview");
        jSONObject3.put(gl.d4.COL_ID, String.valueOf(gVar.getBinderID()));
        jSONObject2.put(oa.b.SOURCE, jSONObject3);
        Object obj2 = ((HashMap) msg.f247333a).get("data");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        jSONObject2.put("data", str3 != null ? new JSONObject(str3) : new JSONObject());
        if (str.equals("app.postmessage")) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(j16, j17, str, jSONObject2);
        } else if (str.equals(StateEvent.Name.MESSAGE)) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            com.tencent.mm.plugin.lite.w.initLib();
            LiteAppCenter.publishEventToNode(j16, j17, intExtra, str, jSONObject2);
        }
        gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 525;
    }

    @Override // gj4.q2
    public String c() {
        return "sendMessageToLiteApp";
    }
}
