package gj4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class c3 implements i {

    /* renamed from: b, reason: collision with root package name */
    public static final c3 f247353b = new c3();

    /* renamed from: c, reason: collision with root package name */
    public static Map f247354c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final l f247355d = new l();

    @Override // gj4.i
    public boolean a(j env, y2 msg) {
        boolean zA;
        String strI;
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!f247354c.containsKey(msg.f247564i)) {
            return false;
        }
        Object obj = f247354c.get(msg.f247564i);
        kotlin.jvm.internal.o.d(obj);
        jj4.a aVar = (jj4.a) obj;
        int iB = aVar.b();
        l lVar = f247355d;
        boolean zA2 = lVar.a(iB);
        g gVar = env.f247399d;
        if (zA2) {
            gVar.c(msg.f247558c, "system:too_frequent", null);
            Object obj2 = env.f247396a;
            if (obj2 instanceof com.tencent.mm.plugin.webview.core.v0) {
                lVar.b(aVar.b(), aVar.c(), ((WebViewUI) ((com.tencent.mm.plugin.webview.core.v0) obj2)).l7());
            }
            return true;
        }
        int iB2 = aVar.b();
        JsapiPermissionWrapper jsapiPermissionWrapper = env.f247397b;
        boolean zF = jsapiPermissionWrapper != null ? jsapiPermissionWrapper.f(iB2) : false;
        if (zF) {
            zA = aVar.a(env, msg);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJsApiPool", "handleMsg access denied func: " + msg.f247564i, null);
            if (!kotlin.jvm.internal.o.b(msg.f247564i, "log")) {
                gVar.c(msg.f247558c, "system:access_denied", null);
            }
            zA = false;
        }
        if (!zA && aVar.d() && zF) {
            return false;
        }
        Object obj3 = env.f247396a;
        if (obj3 instanceof com.tencent.mm.plugin.webview.core.v0) {
            com.tencent.mm.plugin.webview.core.v0 v0Var = (com.tencent.mm.plugin.webview.core.v0) obj3;
            WebViewUI webViewUI = (WebViewUI) v0Var;
            String strT7 = webViewUI.t7();
            String strL7 = webViewUI.l7();
            String stringExtra = v0Var.getIntent().getStringExtra("srcUsername");
            e3.f247373b = strT7;
            e3.f247374c = strL7;
            e3.f247375d = stringExtra;
        } else {
            yb0.m2 m2VarA = env.a();
            if (m2VarA == null || (strI = m2VarA.i()) == null) {
                strI = "";
            }
            yb0.m2 m2VarA2 = env.a();
            if (m2VarA2 == null || (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA2).a0()) == null) {
                strA0 = "";
            }
            if (strA0.length() == 0) {
                strA0 = strI;
            }
            com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
            String strV9 = z0VarB != null ? z0VarB.v9() : null;
            if (strV9 == null) {
                strV9 = "";
            }
            e3.f247373b = strI;
            e3.f247374c = strA0;
            e3.f247375d = strV9;
        }
        int iD = jsapiPermissionWrapper != null ? jsapiPermissionWrapper.d(aVar.b()) : 0;
        String str2 = msg.f247564i;
        Map map = msg.f247563h;
        Object obj4 = ((HashMap) msg.f247333a).get("key_webview_init_url");
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        Object obj5 = ((HashMap) msg.f247333a).get("key_wxapp_id");
        String str4 = obj5 instanceof String ? (String) obj5 : null;
        if (str4 == null) {
            str4 = "";
        }
        Object obj6 = ((HashMap) msg.f247333a).get("key_wxapp_path");
        String str5 = obj6 instanceof String ? (String) obj6 : null;
        String str6 = str5 != null ? str5 : "";
        if (map != null) {
            HashMap map2 = (HashMap) map;
            map2.put("isSuccess", Boolean.valueOf(zA));
            map2.put("report_initUrl", str3);
            map2.put("containerEnv", str4);
            map2.put("miniProgramPath", str6);
            map2.put("permissionValue", Integer.valueOf(iD));
        }
        e3.b(str2, map);
        return true;
    }

    @Override // gj4.i
    public boolean b(j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        return f247354c.containsKey(msg.f247564i);
    }
}
