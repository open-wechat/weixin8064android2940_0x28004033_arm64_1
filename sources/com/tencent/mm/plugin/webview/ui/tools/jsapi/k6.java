package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExtSimpleRecordEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes9.dex */
public class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175112f;

    public k6(y0 y0Var, WebViewJSSDKFileItem webViewJSSDKFileItem, gj4.y2 y2Var) {
        this.f175112f = y0Var;
        this.f175110d = webViewJSSDKFileItem;
        this.f175111e = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtSimpleRecordEvent extSimpleRecordEvent = new ExtSimpleRecordEvent();
        dl.s8 s8Var = extSimpleRecordEvent.f51556g;
        s8Var.f214078a = 1;
        s8Var.f214079b = this.f175110d.f172706g;
        s8Var.f214080c = com.tencent.mm.sdk.platformtools.x8.O((String) this.f175111e.f247333a.get("duration"), 60);
        s8Var.f214081d = new j6(this, extSimpleRecordEvent);
        extSimpleRecordEvent.e();
    }
}
