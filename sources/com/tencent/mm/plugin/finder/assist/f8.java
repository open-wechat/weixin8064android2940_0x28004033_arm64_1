package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f96680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(String str, Context context) {
        super(1);
        this.f96680d = str;
        this.f96681e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String url = (String) obj;
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j(this.f96680d, "click ".concat(url), null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        oq4.l.j(this.f96681e, "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
