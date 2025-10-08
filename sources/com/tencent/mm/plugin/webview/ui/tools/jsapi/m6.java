package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExtSimpleRecordEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes9.dex */
public class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175160e;

    public m6(y0 y0Var, WebViewJSSDKFileItem webViewJSSDKFileItem) {
        this.f175160e = y0Var;
        this.f175159d = webViewJSSDKFileItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtSimpleRecordEvent extSimpleRecordEvent = new ExtSimpleRecordEvent();
        dl.s8 s8Var = extSimpleRecordEvent.f51556g;
        s8Var.f214078a = 2;
        s8Var.f214079b = this.f175159d.f172706g;
        extSimpleRecordEvent.e();
        this.f175160e.Y = null;
    }
}
