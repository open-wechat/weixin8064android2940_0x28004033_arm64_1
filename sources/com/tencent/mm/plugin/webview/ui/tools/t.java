package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.util.Base64;
import android.webkit.URLUtil;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.webview.RepairerConfigWebViewSslErrorDialog;
import com.tencent.xweb.WebView;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes6.dex */
public class t implements m {

    /* renamed from: a, reason: collision with root package name */
    public Context f176706a;

    /* renamed from: b, reason: collision with root package name */
    public WebView f176707b;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f176710e = null;

    /* renamed from: f, reason: collision with root package name */
    public List f176711f = null;

    /* renamed from: g, reason: collision with root package name */
    public KeyStore f176712g = null;

    /* renamed from: h, reason: collision with root package name */
    public final SimpleDateFormat f176713h = new SimpleDateFormat("yyyy-MM-dd HH:mmZ", Locale.getDefault());

    /* renamed from: c, reason: collision with root package name */
    public final Map f176708c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f176709d = new HashMap();

    public t(Context context, WebView webView) {
        this.f176706a = context;
        this.f176707b = webView;
    }

    public boolean a(SslCertificate sslCertificate) throws NoSuchFieldException, NoSuchAlgorithmException, SignatureException, SecurityException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException {
        if (sslCertificate == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "isUserCertificates sslCertificate is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "isUserCertificates dnName = %s", sslCertificate.getIssuedBy().getDName());
        try {
            Field declaredField = sslCertificate.getClass().getDeclaredField("mX509Certificate");
            declaredField.setAccessible(true);
            X509Certificate x509Certificate = (X509Certificate) declaredField.get(sslCertificate);
            if (this.f176712g == null) {
                KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                this.f176712g = keyStore;
                keyStore.load(null, null);
            }
            if (this.f176711f == null) {
                this.f176711f = new ArrayList();
                Enumeration<String> enumerationAliases = this.f176712g.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    String strNextElement = enumerationAliases.nextElement();
                    if (strNextElement != null && strNextElement.startsWith("user:")) {
                        this.f176711f.add(strNextElement);
                    }
                }
            }
            Iterator it = this.f176711f.iterator();
            while (it.hasNext()) {
                try {
                    x509Certificate.verify(((X509Certificate) this.f176712g.getCertificate((String) it.next())).getPublicKey());
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "isUserCertificates ex %s", e16.getMessage());
            return false;
        }
    }

    public void b(String str, com.tencent.xweb.l0 l0Var, SslError sslError) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError, currentUrl = %s", str);
        if (this.f176707b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError fail, has been detached", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            l0Var.cancel();
            return;
        }
        if (sslError == null || !com.tencent.mm.pluginsdk.ui.tools.c9.a(str).equals(com.tencent.mm.pluginsdk.ui.tools.c9.a(sslError.getUrl()))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError fail, error url not match", null);
            l0Var.a();
            this.f176707b.clearSslPreferences();
            return;
        }
        Map map = this.f176709d;
        Boolean bool = (Boolean) ((HashMap) map).get(str);
        if (bool != null) {
            if (bool.booleanValue()) {
                l0Var.a();
                return;
            } else {
                l0Var.cancel();
                return;
            }
        }
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_skip_user_cert, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError skipUserCert = %d", Integer.valueOf(iSa));
            if (iSa == 1 && a(sslError.getCertificate())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError use user certificatess", null);
                ((HashMap) map).put(str, Boolean.TRUE);
                l0Var.a();
                return;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceiveSslError : " + e16.getLocalizedMessage(), null);
        }
        try {
            URL url = new URL(str);
            if (qy1.d.g().c(new RepairerConfigWebViewSslErrorDialog()) != 1 || ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(str) || !URLUtil.isHttpsUrl(str)) {
                url.getHost();
                l0Var.cancel();
                return;
            }
            Map map2 = this.f176708c;
            List list = (List) ((HashMap) map2).get(str);
            if (list != null && list.size() != 0) {
                list.add(l0Var);
                return;
            }
            c(str, sslError);
            ArrayList arrayList = new ArrayList();
            arrayList.add(l0Var);
            ((HashMap) map2).put(str, arrayList);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f176710e;
            if (g0Var != null && g0Var.isShowing()) {
                l0Var.cancel();
            } else {
                Context context = this.f176706a;
                this.f176710e = tw4.e1.J(context, false, context.getString(R.string.obg, url.getHost()), this.f176706a.getString(R.string.obh), this.f176706a.getString(R.string.f46329sq), this.f176706a.getString(R.string.f46319sg), new r(this, str), new s(this, str));
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "create url fail : " + e17.getLocalizedMessage(), null);
        }
    }

    public final void c(String str, SslError sslError) {
        String string;
        StringBuilder sb6 = new StringBuilder("1,");
        try {
            StringBuilder sb7 = new StringBuilder("<sslerror><primaryerror>");
            sb7.append(sslError == null ? "-1" : Integer.valueOf(sslError.getPrimaryError()));
            sb7.append("</primaryerror><clienttime>");
            sb7.append(Base64.encodeToString(this.f176713h.format(new Date()).getBytes(), 0));
            sb7.append("</clienttime><currenturl>");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                sb7.append(com.tencent.mm.sdk.platformtools.x8.p(str));
            }
            sb7.append("</currenturl>");
            SslCertificate certificate = sslError == null ? null : sslError.getCertificate();
            if (certificate != null) {
                SslCertificate.DName issuedBy = certificate.getIssuedBy();
                if (issuedBy != null) {
                    sb7.append("<issuedby>");
                    if (issuedBy.getDName() != null) {
                        sb7.append(Base64.encodeToString(issuedBy.getDName().getBytes(), 0));
                    }
                    sb7.append("</issuedby>");
                }
                SslCertificate.DName issuedTo = certificate.getIssuedTo();
                if (issuedTo != null) {
                    sb7.append("<issuedto>");
                    if (issuedTo.getDName() != null) {
                        sb7.append(Base64.encodeToString(issuedTo.getDName().getBytes(), 0));
                    }
                    sb7.append("</issuedto>");
                }
                String validNotAfter = certificate.getValidNotAfter();
                if (validNotAfter != null) {
                    sb7.append("<getvalidnotafter>");
                    sb7.append(Base64.encodeToString(validNotAfter.getBytes(), 0));
                    sb7.append("</getvalidnotafter>");
                }
                String validNotBefore = certificate.getValidNotBefore();
                if (validNotBefore != null) {
                    sb7.append("<getvalidnotbefore>");
                    sb7.append(Base64.encodeToString(validNotBefore.getBytes(), 0));
                    sb7.append("</getvalidnotbefore>");
                }
            }
            sb7.append("</sslerror>");
            string = sb7.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebView.MMSslErrorHandler", "buildXml ex = %s", e16.getMessage());
            string = "";
        }
        sb6.append(string);
        String string2 = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "reportWebViewSslError, value = %s", string2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(11098, string2);
    }
}
