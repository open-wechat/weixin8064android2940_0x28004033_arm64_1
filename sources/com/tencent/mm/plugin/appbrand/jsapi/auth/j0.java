package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class j0 extends l0 {

    /* renamed from: b, reason: collision with root package name */
    public final Context f75128b;

    /* renamed from: c, reason: collision with root package name */
    public final String f75129c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, String url) {
        super(null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        this.f75128b = context;
        this.f75129c = url;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.l0
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f75129c);
        oq4.l.j(this.f75128b, "webview", ".ui.tools.WebViewUI", intent.putExtra("forceHideShare", true), null);
    }
}
