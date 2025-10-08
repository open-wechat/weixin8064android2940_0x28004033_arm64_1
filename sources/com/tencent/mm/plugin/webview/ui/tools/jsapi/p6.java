package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes13.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175214f;

    public p6(y0 y0Var, WebViewJSSDKFileItem webViewJSSDKFileItem, String str) {
        this.f175214f = y0Var;
        this.f175212d = webViewJSSDKFileItem;
        this.f175213e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        dl.o8 o8Var = extPlayerEvent.f51552g;
        o8Var.f213746a = 1;
        o8Var.f213747b = this.f175212d.f172709m;
        o8Var.f213749d = true;
        o8Var.f213750e = new n6(this);
        o8Var.f213751f = new o6(this);
        extPlayerEvent.e();
    }
}
