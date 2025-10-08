package com.tencent.mm.plugin.webview.core;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f171733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f171734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f171735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f171736g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f171737h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f171738i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f171739m;

    public b1(String str, int i16, g1 g1Var, String str2, String str3, int i17, int i18) {
        this.f171733d = str;
        this.f171734e = i16;
        this.f171735f = g1Var;
        this.f171736g = str2;
        this.f171737h = str3;
        this.f171738i = i17;
        this.f171739m = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        String host;
        String str = this.f171733d;
        try {
            uri = Uri.parse(str);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPageErrorMonitor", "onReceivedError, parse uri error:" + str, null);
            uri = null;
        }
        if (uri == null || (host = uri.getHost()) == null) {
            host = "";
        }
        String str2 = host;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(this.f171734e);
        g1 g1Var = this.f171735f;
        g0Var.c(22086, 4, numValueOf, str2, g1.a(g1Var, str), g1.a(g1Var, this.f171736g), 1, this.f171737h, Integer.valueOf(this.f171738i), Integer.valueOf(this.f171739m));
    }
}
