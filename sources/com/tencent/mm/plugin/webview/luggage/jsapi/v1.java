package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.p7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v1 extends s5 {
    @Override // zc.c
    public String b() {
        return "jumpToBizProfile";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("tousername");
            String strOptString2 = jSONObject.optString("extmsg");
            String strOptString3 = jSONObject.optString("currentUrl");
            Intent intent = new Intent();
            intent.putExtra("toUserName", strOptString);
            intent.putExtra("extInfo", strOptString2);
            intent.putExtra("fromURL", strOptString3);
            intent.putExtra(oa.b.SOURCE, 2);
            u1 u1Var = new u1(this, q5Var);
            qo4.r1 r1Var = wi4.a.f392260a;
            int iHashCode = hashCode() & 65535;
            MMActivity mMActivity = (MMActivity) context;
            ((p7) r1Var).getClass();
            if (mMActivity != null) {
                intent.setClassName(mMActivity, "com.tencent.mm.ui.CheckCanSubscribeBizUI");
                mMActivity.mmStartActivityForResult((v9) u1Var, intent, iHashCode);
            }
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiJumpToBizProfile", "parase json fail", null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
