package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes14.dex */
public final class g0 {

    /* renamed from: a */
    public final e1 f328469a;

    /* renamed from: b */
    public final r f328470b;

    /* renamed from: c */
    public final List f328471c;

    /* renamed from: d */
    public final List f328472d;

    public g0(e1 e1Var, r rVar, List list, List list2) {
        this.f328469a = e1Var;
        this.f328470b = rVar;
        this.f328471c = list;
        this.f328472d = list2;
    }

    public static g0 a(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        r rVarA = r.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        e1 e1VarA = e1.a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listM = peerCertificates != null ? ql5.e.m(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new g0(e1VarA, rVarA, listM, localCertificates != null ? ql5.e.m(localCertificates) : Collections.emptyList());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f328469a.equals(g0Var.f328469a) && this.f328470b.equals(g0Var.f328470b) && this.f328471c.equals(g0Var.f328471c) && this.f328472d.equals(g0Var.f328472d);
    }

    public int hashCode() {
        return ((((((u5.CTRL_INDEX + this.f328469a.hashCode()) * 31) + this.f328470b.hashCode()) * 31) + this.f328471c.hashCode()) * 31) + this.f328472d.hashCode();
    }
}
