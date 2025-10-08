package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class o1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f176279d = new o1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) ((HashMap) msg.f247333a).get("appId");
        if (str == null) {
            str = "";
        }
        boolean z16 = str.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail. invalid appId", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLiteAppPackageInfo", "appid:%s", str);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        WxaLiteAppInfo wxaLiteAppInfoY = com.tencent.mm.plugin.lite.logic.z0.r().y(str);
        if (wxaLiteAppInfoY == null) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail. cannot find app", null);
            return true;
        }
        String strHc = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hc(wxaLiteAppInfoY.path, str, wxaLiteAppInfoY.signatureKey);
        HashMap map = new HashMap();
        map.put("appId", str);
        map.put("patchId", wxaLiteAppInfoY.patchId);
        map.put("type", wxaLiteAppInfoY.type);
        map.put(gl.d4.COL_UPDATETIME, Long.valueOf(wxaLiteAppInfoY.updateTime));
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, strHc);
        gVar.c(msg.f247558c, msg.f247564i + ":success", map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 524;
    }

    @Override // gj4.q2
    public String c() {
        return "getLiteAppPackageInfo";
    }
}
