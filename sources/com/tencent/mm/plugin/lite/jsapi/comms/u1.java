package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/u1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class u1 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public String f135173g = "";

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject != null ? jSONObject.optString("pid") : null;
        if (strOptString == null || strOptString.length() == 0) {
            this.f134947f.a("emoticonUsePackInChat:fail_missing arguments");
            return;
        }
        this.f135173g = strOptString;
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 0);
        intent.putExtra("callback_id", vz2.j.a(this));
        intent.putExtra("webview_params", new HashMap());
        intent.putExtra("Select_Conv_Type", 259);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonUsePackInChat", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonUsePackInChat", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void v(int i16, int i17, Intent intent) {
        String member = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
        if (member == null || member.length() == 0) {
            return;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        String pid = this.f135173g;
        com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
        r3Var.getClass();
        kotlin.jvm.internal.o.g(pid, "pid");
        kotlin.jvm.internal.o.g(member, "member");
        com.tencent.mm.sdk.platformtools.m2.j(r3Var.f62610d, "usePackInChat, pid=".concat(pid), null);
        if (contextC instanceof Activity) {
            Activity activity = (Activity) contextC;
            if (x8.K0(member)) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("Chat_User", member);
            intent2.putExtra("smiley_product_id", pid);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent2, activity);
        }
    }
}
