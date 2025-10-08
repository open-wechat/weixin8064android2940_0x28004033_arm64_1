package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;

/* loaded from: classes6.dex */
public final class o0 implements jh4.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f89017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f89018e;

    public o0(q0 q0Var, String str) {
        this.f89017d = q0Var;
        this.f89018e = str;
    }

    @Override // jh4.r
    public int J() {
        return com.tencent.mm.plugin.webview.webcompt.a.b(this.f89017d.c().N0());
    }

    @Override // jh4.r
    public void N(String func, String message) {
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(message, "message");
    }

    @Override // jh4.r
    public int R() {
        return 0;
    }

    @Override // jh4.r
    @JavascriptInterface
    public String getLocalData(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        String strT = y3.t((y3) ((oh5.n) this.f89017d.f89049c).getValue(), this.f89018e + ':' + key, null, 2, null);
        if (strT == null) {
            strT = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MpWebPrefetcherJsEngineInterceptor", "[TRACE_VIDEO_PRELOAD] getLocalData key = " + key + ", data = " + strT, null);
        return strT;
    }

    @Override // jh4.r
    public gj4.h s() {
        return new n0();
    }

    @Override // jh4.r
    @JavascriptInterface
    public void setLocalData(String key, String data) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MpWebPrefetcherJsEngineInterceptor", "[TRACE_VIDEO_PRELOAD] setLocalData key = " + key + ", data = " + data, null);
        ((r4) ((y3) ((oh5.n) this.f89017d.f89049c).getValue()).i()).A(this.f89018e + ':' + key, data);
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        this.f89017d.c().u(eventType, event, valueCallback);
    }

    @Override // jh4.r
    public boolean y(int i16, String cgiUrl) {
        kotlin.jvm.internal.o.g(cgiUrl, "cgiUrl");
        return false;
    }
}
