package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f174109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174110e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174111f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(Context context, String str, String str2) {
        super(0);
        this.f174109d = context;
        this.f174110e = str;
        this.f174111f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f174110e;
        kotlin.jvm.internal.o.d(str);
        Context context = this.f174109d;
        kotlin.jvm.internal.o.g(context, "context");
        String url = this.f174111f;
        kotlin.jvm.internal.o.g(url, "url");
        Uri uri = Uri.parse(url);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(str);
        r1Var.a(true);
        r1Var.b(new g3(uri, context));
        r1Var.e(h3.f174751d);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
