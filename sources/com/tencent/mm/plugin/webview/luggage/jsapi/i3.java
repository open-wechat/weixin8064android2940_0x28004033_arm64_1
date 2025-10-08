package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.au;
import nt0.w6;
import nt0.x7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i3 extends s5 {
    @Override // zc.c
    public String b() {
        return Scopes.PROFILE;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
            if (strOptString == null || strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiProfile", "doProfile fail, username is null", null);
                q5Var.a("fail", null);
                return;
            }
            if (x8.K0(strOptString)) {
                com.tencent.mm.ipcinvoker.w0.c(true, new e3(this));
                q5Var.a("fail", null);
                return;
            }
            if (!rg0.j1.b().n()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiProfile", "doProfile, MMCore.hasCfgDefaultUin() is false", null);
                q5Var.a("fail", null);
                return;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strOptString, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(strOptString);
            }
            Intent intent = new Intent();
            String strOptString2 = jSONObject.optString("profileReportInfo");
            if (!x8.K0(strOptString2)) {
                intent.putExtra("key_add_contact_report_info", strOptString2);
            }
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, new f3(this, strOptString, q5Var));
                ((w6) x7.a()).a(strOptString, "", new h3(this, context, q5Var, r3VarP, intent));
                return;
            }
            intent.addFlags(268435456);
            intent.putExtra("Contact_User", d3VarN.h1());
            if (d3VarN.o2()) {
                intent.putExtra("Contact_Scene", 42);
            }
            if (d3VarN.u2()) {
                SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                au auVar = setLocalQQMobileEvent.f52108g;
                auVar.f212339a = intent;
                auVar.f212340b = d3VarN.h1();
                setLocalQQMobileEvent.e();
            }
            ((p7) wi4.a.f392260a).i(intent, context);
            q5Var.a(null, null);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiProfile", "parase json fail", null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
