package com.tencent.mm.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.lite.jsapi.comms.j5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import vj.ha;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/api/TingMembershipSubscribeResultReceiver;", "Landroid/os/ResultReceiver;", "vj/ha", "ting-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class TingMembershipSubscribeResultReceiver extends ResultReceiver {

    /* renamed from: d */
    public final ha f50568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingMembershipSubscribeResultReceiver(Handler handler, ha callback) {
        super(handler);
        o.g(handler, "handler");
        o.g(callback, "callback");
        this.f50568d = callback;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) throws JSONException {
        j5 j5Var = (j5) this.f50568d;
        j5Var.getClass();
        if (bundle != null) {
            int i17 = bundle.getInt("key_result_status");
            m2.j("MicroMsg.LiteAppJsApiShowTingWecoinPayPanel", "showTingWecoinPayPanel onResult: " + i17, null);
            com.tencent.mm.plugin.lite.api.o oVar = j5Var.f135095a.f134947f;
            if (oVar != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", i17);
                oVar.d(jSONObject, false);
            }
        }
    }
}
