package com.tencent.mm.plugin.appbrand.page;

import android.os.Bundle;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;

/* loaded from: classes6.dex */
public class b9 extends ProxyWebViewClientExtension {
    public b9(p9 p9Var) {
    }

    @Override // com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && bundle != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "onMiscCallBack method = %s", str);
            if ("onJavascriptCloseWindow".equals(str)) {
                return Boolean.TRUE;
            }
        }
        return null;
    }
}
