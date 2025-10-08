package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class z0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (x8.K0(iPCString.f64406d)) {
            return null;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(iPCString.f64406d);
        webViewJSSDKFileItemD.f172716t = true;
        webViewJSSDKFileItemD.f172710n = 1;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
        return new IPCString(webViewJSSDKFileItemD.f172704e);
    }
}
