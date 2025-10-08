package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.api.TingMembershipSubscribeResultReceiver;
import com.tencent.mm.plugin.ting.TingMembershipTransparentUI;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONObject;
import vj.z8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/k5;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class k5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShowTingWecoinPayPanel", "showTingWecoinPayPanel appId: " + str + ", data: " + jSONObject + ", isFromView: " + z16, null);
        TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = new TingMemberShipSubscribeRequest();
        tingMemberShipSubscribeRequest.f50565f = true;
        tingMemberShipSubscribeRequest.f50563d = 3;
        String strOptString = jSONObject != null ? jSONObject.optString("session_id") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        tingMemberShipSubscribeRequest.f50566g = strOptString;
        tingMemberShipSubscribeRequest.f50567h = 2100;
        Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
        j5 j5Var = new j5(this);
        z8 z8Var = (z8) bv4.n0.c(z8.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        kotlin.jvm.internal.o.d(handlerCreateFreeHandler);
        TingMembershipSubscribeResultReceiver tingMembershipSubscribeResultReceiver = new TingMembershipSubscribeResultReceiver(handlerCreateFreeHandler, j5Var);
        ((pa0.p3) z8Var).getClass();
        Intent intent = new Intent();
        intent.putExtra("key_result_receiver", tingMembershipSubscribeResultReceiver);
        intent.putExtra("key_membership_request", tingMemberShipSubscribeRequest);
        intent.setClass(contextC, TingMembershipTransparentUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/feature/ting/TingMembershipService", "startMembershipSubscribeForResult", "(Landroid/content/Context;Lcom/tencent/mm/api/TingMemberShipSubscribeRequest;Landroid/os/ResultReceiver;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/feature/ting/TingMembershipService", "startMembershipSubscribeForResult", "(Landroid/content/Context;Lcom/tencent/mm/api/TingMemberShipSubscribeRequest;Landroid/os/ResultReceiver;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
