package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y7 extends f {
    public static final int CTRL_INDEX = 154;
    public static final String NAME = "makeVoIPCall";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        String strOptString = jSONObject.optString("context");
        String strOptString2 = jSONObject.optString("avatarUrl");
        boolean zOptBoolean = jSONObject.optBoolean("showOther");
        boolean zOptBoolean2 = jSONObject.optBoolean("allowBackCamera");
        String strOptString3 = jSONObject.optString("toUserName");
        String strOptString4 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strOptString5 = jSONObject.optString("type");
        String str = strOptString5 != null ? strOptString5 : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString3)) {
            strOptString3 = c0Var.I0().a0().f28810x;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(c0Var.getAppId()) || com.tencent.mm.sdk.platformtools.x8.K0(strOptString3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiMakeVoIPCall", "appId or toUserName invalid!", null);
            c0Var.a(i16, o("fail"));
            return;
        }
        new JsApiMakeVoIPCall$StartVoIPCall(this, c0Var, i16).d();
        Intent intent = new Intent();
        intent.putExtra("voipCSBizId", strOptString3);
        intent.putExtra("voipCSAppId", c0Var.getAppId());
        intent.putExtra("voipCSAllowBackCamera", zOptBoolean2 ? "1" : "0");
        intent.putExtra("voipCSShowOther", zOptBoolean ? "1" : "0");
        intent.putExtra("voipCSAvatarUrl", strOptString2);
        intent.putExtra("voipCSContext", strOptString);
        intent.putExtra("voipCSScene", strOptString4);
        intent.putExtra("voipCSType", str);
        intent.putExtra("launch_from_appbrand", true);
        intent.setClassName(c0Var.getF139119d(), "com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI");
        Context f139119d = c0Var.getF139119d();
        int i17 = AppBrandProcessProxyUI.f73934q;
        if (!(f139119d instanceof AppBrandUI) || (f139119d instanceof AppBrandPluginUI)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(f139119d, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "proxyLaunchByAppBrandUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f139119d.startActivity((Intent) arrayList.get(0));
            ie0.a.f(f139119d, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "proxyLaunchByAppBrandUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Intent intentAddFlags = new Intent(f139119d, (Class<?>) AppBrandProcessProxyUI.class).putExtra("key_running_mode", 10000).putExtra("key_proxy_launch_target_intent", intent).putExtra("key_proxy_launch_appbrand_ui_class", f139119d.getClass()).addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentAddFlags);
        Collections.reverse(arrayList2);
        ie0.a.d(f139119d, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "proxyLaunchByAppBrandUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        f139119d.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(f139119d, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "proxyLaunchByAppBrandUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
