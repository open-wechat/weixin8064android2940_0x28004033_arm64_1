package com.tencent.mm.plugin.webview.core;

import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;

/* loaded from: classes6.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SslError f171793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f171794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f171795f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f171796g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f171797h;

    public e1(SslError sslError, g1 g1Var, String str, int i16, int i17) {
        this.f171793d = sslError;
        this.f171794e = g1Var;
        this.f171795f = str;
        this.f171796g = i16;
        this.f171797h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        String host;
        SslError sslError = this.f171793d;
        String url = sslError.getUrl();
        if (url == null) {
            url = "";
        }
        try {
            uri = Uri.parse(url);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPageErrorMonitor", "onReceivedError, parse uri error:".concat(url), null);
            uri = null;
        }
        String str = (uri == null || (host = uri.getHost()) == null) ? "" : host;
        int primaryError = sslError.getPrimaryError();
        SslCertificate certificate = sslError.getCertificate();
        String string = certificate != null ? certificate.toString() : null;
        g1 g1Var = this.f171794e;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22086, 3, Integer.valueOf(primaryError), str, g1.a(g1Var, url), g1.a(g1Var, string), 1, this.f171795f, Integer.valueOf(this.f171796g), Integer.valueOf(this.f171797h));
    }
}
