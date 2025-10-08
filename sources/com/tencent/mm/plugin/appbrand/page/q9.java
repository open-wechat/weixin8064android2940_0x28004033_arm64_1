package com.tencent.mm.plugin.appbrand.page;

import android.net.http.SslCertificate;
import java.lang.reflect.Field;
import java.security.cert.X509Certificate;

/* loaded from: classes6.dex */
public class q9 {

    /* renamed from: a */
    public p5 f81936a;

    /* renamed from: b */
    public ia1.y0 f81937b;

    /* renamed from: c */
    public volatile String f81938c;

    /* renamed from: d */
    public final r9 f81939d = new q9$$a();

    public q9(p5 p5Var) {
        this.f81936a = p5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse a(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.q9.a(java.lang.String):android.webkit.WebResourceResponse");
    }

    public boolean b(SslCertificate sslCertificate) throws NoSuchFieldException, SecurityException {
        boolean z16 = false;
        if (this.f81936a.getRuntime() == null) {
            return false;
        }
        if (this.f81937b == null) {
            this.f81937b = ia1.j0.q((ia1.a) this.f81936a.getRuntime().b(ia1.a.class));
        }
        if (this.f81937b == null) {
            return false;
        }
        sslCertificate.getIssuedTo().getDName();
        try {
            Field declaredField = sslCertificate.getClass().getDeclaredField("mX509Certificate");
            declaredField.setAccessible(true);
            try {
                this.f81937b.checkServerTrusted(new X509Certificate[]{(X509Certificate) declaredField.get(sslCertificate)}, "generic");
                z16 = true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandWebViewClient", "Certificate check failed: " + e16, null);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandWebViewClient", "Certificate check failed: ", e17);
        }
        return z16;
    }

    public void c(String str) {
    }
}
