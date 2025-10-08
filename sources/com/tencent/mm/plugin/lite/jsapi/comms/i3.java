package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.openim.model.OpenImKefuStartChattingResultReceiver;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mp4;
import wq4.ro4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/i3;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class i3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("extInfo");
        boolean z17 = true;
        if (strOptString == null || strOptString.length() == 0) {
            this.f134947f.a("extInfo is null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject(strOptString);
        String strOptString2 = jSONObject2.optString("url");
        if (strOptString2 != null && strOptString2.length() != 0) {
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiOpenCustomerServiceChatForFakeNative", "url is null", null);
            this.f134947f.a("url is null");
            return;
        }
        int iOptInt = jSONObject2.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        long jCurrentTimeMillis = System.currentTimeMillis();
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        openIMKefuStartConversationRequest.f68085d = c();
        openIMKefuStartConversationRequest.f68086e = jCurrentTimeMillis;
        openIMKefuStartConversationRequest.f68087f = iOptInt;
        wq4.k4 k4Var = new wq4.k4();
        k4Var.f402867d = strOptString2;
        ro4 ro4Var = new ro4();
        ro4Var.f409205f = strOptString2;
        ro4Var.f409203d = openIMKefuStartConversationRequest.f68087f;
        ro4Var.f409204e = jSONObject2.optString("entity", "");
        k4Var.f402870g = ro4Var;
        openIMKefuStartConversationRequest.f68090i = k4Var;
        openIMKefuStartConversationRequest.f68089h = mx0.f0.a(openIMKefuStartConversationRequest.f68087f);
        mp4 mp4Var = new mp4();
        mp4Var.f405076e = jSONObject.optString("sendMessageTitle");
        mp4Var.f405077f = jSONObject.optString("sendMessagePath");
        mp4Var.f405078g = jSONObject.optString("sendMessageImg");
        mp4Var.f405079h = false;
        Intent intent = new Intent();
        openIMKefuStartConversationRequest.f68101w = intent;
        Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
        kotlin.jvm.internal.o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
        intent.putExtra("key_result_receiver", new OpenImKefuStartChattingResultReceiver(handlerCreateFreeHandler, new h3(this)));
        mx0.z zVar = (mx0.z) bv4.n0.c(mx0.z.class);
        if (zVar != null) {
            ((ox0.y1) zVar).da(openIMKefuStartConversationRequest);
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenCustomerServiceChatForFakeNative", "openCustomerServiceChat scene: %s, data: %s", Integer.valueOf(iOptInt), jSONObject);
    }
}
