package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        String strOptString = jSONObject.optString("codeString");
        int iOptInt = jSONObject.optInt("codeType");
        int iOptInt2 = jSONObject.optInt("codeVersion");
        Activity activity = (Activity) c();
        dl.s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activity;
        s3Var.f214061i = 40;
        s3Var.f214055c = iOptInt;
        s3Var.f214056d = iOptInt2;
        s3Var.f214053a = strOptString;
        dealQBarStrEvent.e();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
