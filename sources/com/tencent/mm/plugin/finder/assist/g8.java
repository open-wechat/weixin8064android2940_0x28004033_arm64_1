package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f96703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f96704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f96705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(String str, Intent intent, Context context) {
        super(1);
        this.f96703d = str;
        this.f96704e = intent;
        this.f96705f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String url = (String) obj;
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j(this.f96703d, "click ".concat(url), null);
        Intent intent = this.f96704e;
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("rawUrl", url);
        oq4.l.j(this.f96705f, "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
