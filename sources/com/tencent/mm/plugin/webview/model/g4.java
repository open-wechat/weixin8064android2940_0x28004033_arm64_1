package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;

/* loaded from: classes.dex */
public class g4 {

    /* renamed from: b */
    public static final g4 f172862b = new g4();

    /* renamed from: a */
    public final HashMap f172863a = new HashMap();

    public g4() {
        String strC = c();
        if (w6.k(strC) || w6.v(strC)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "checkJSSDKFileTempDirectory mkdirs failed", null);
    }

    public static String c() {
        if (!rg0.j1.a()) {
            return new r6(new r6(z7.a("wcf://temp")), "jsapi_temp/").o();
        }
        return rg0.j1.u().e() + "jsapi_temp/";
    }

    public void a(WebViewJSSDKFileItem webViewJSSDKFileItem) {
        if (webViewJSSDKFileItem == null || x8.K0(webViewJSSDKFileItem.f172704e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "item is null or local id is null, ignore this add", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewJSSDKFileItemManager", "add jssdk file item, local id : %s, file path : %s", webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172706g);
            this.f172863a.put(webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem);
        }
    }

    public WebViewJSSDKFileItem b(String str) {
        if (!x8.K0(str)) {
            return (WebViewJSSDKFileItem) this.f172863a.get(str);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "get by local id error, local id is null or nil", null);
        return null;
    }
}
