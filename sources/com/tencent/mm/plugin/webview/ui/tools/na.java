package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class na implements uk4.u {

    /* renamed from: a */
    public final /* synthetic */ WebViewUI f175813a;

    public na(WebViewUI webViewUI) {
        this.f175813a = webViewUI;
    }

    public void a(String text) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard onTextCancel, text = %s", text);
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.f175813a.C1;
        if (c3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "controller == null", null);
            return;
        }
        gj4.m jsApiHandler = c3Var.g0();
        kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
        kotlin.jvm.internal.o.g(text, "text");
        if (com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowKeyBoard", "callbackID == null, return", null);
            return;
        }
        HashMap map = new HashMap();
        map.put(MimeTypes.BASE_TYPE_TEXT, text);
        jsApiHandler.c(com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e, "showKeyboard:cancel", map);
        com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e = null;
    }
}
