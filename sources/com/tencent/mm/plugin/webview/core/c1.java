package com.tencent.mm.plugin.webview.core;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f171743d;

    /* renamed from: e */
    public final /* synthetic */ int f171744e;

    /* renamed from: f */
    public final /* synthetic */ g1 f171745f;

    /* renamed from: g */
    public final /* synthetic */ String f171746g;

    /* renamed from: h */
    public final /* synthetic */ boolean f171747h;

    /* renamed from: i */
    public final /* synthetic */ String f171748i;

    /* renamed from: m */
    public final /* synthetic */ int f171749m;

    /* renamed from: n */
    public final /* synthetic */ int f171750n;

    public c1(String str, int i16, g1 g1Var, String str2, boolean z16, String str3, int i17, int i18) {
        this.f171743d = str;
        this.f171744e = i16;
        this.f171745f = g1Var;
        this.f171746g = str2;
        this.f171747h = z16;
        this.f171748i = str3;
        this.f171749m = i17;
        this.f171750n = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        String host;
        String str = this.f171743d;
        try {
            uri = Uri.parse(str);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPageErrorMonitor", "onReceivedError, parse uri error:" + str, null);
            uri = null;
        }
        if (uri == null || (host = uri.getHost()) == null) {
            host = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g1 g1Var = this.f171745f;
        g0Var.c(22086, 1, Integer.valueOf(this.f171744e), host, g1.a(g1Var, str), g1.a(g1Var, this.f171746g), Integer.valueOf(this.f171747h ? 1 : 0), this.f171748i, Integer.valueOf(this.f171749m), Integer.valueOf(this.f171750n));
    }
}
