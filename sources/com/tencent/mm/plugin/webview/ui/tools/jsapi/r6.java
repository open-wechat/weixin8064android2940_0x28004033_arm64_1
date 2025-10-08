package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes9.dex */
public class r6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175249d;

    public r6(y0 y0Var, WebViewJSSDKFileItem webViewJSSDKFileItem) {
        this.f175249d = webViewJSSDKFileItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        dl.o8 o8Var = extPlayerEvent.f51552g;
        o8Var.f213746a = 4;
        o8Var.f213747b = this.f175249d.f172709m;
        extPlayerEvent.e();
    }
}
