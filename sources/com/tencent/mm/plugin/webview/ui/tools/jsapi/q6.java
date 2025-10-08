package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes9.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175231d;

    public q6(y0 y0Var, WebViewJSSDKFileItem webViewJSSDKFileItem) {
        this.f175231d = webViewJSSDKFileItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        dl.o8 o8Var = extPlayerEvent.f51552g;
        o8Var.f213746a = 2;
        o8Var.f213747b = this.f175231d.f172709m;
        extPlayerEvent.e();
    }
}
