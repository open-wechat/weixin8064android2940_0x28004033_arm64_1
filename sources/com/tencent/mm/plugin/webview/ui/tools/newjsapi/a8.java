package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public final class a8 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final a8 f175869a = new a8();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenUrlWithExtraWebview", "onPageStateChange resultCallback:" + ((String) obj), null);
    }
}
