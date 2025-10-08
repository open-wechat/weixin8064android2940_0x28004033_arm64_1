package pl5;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes14.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f328532c = new p(new LinkedHashSet(new ArrayList()), null);

    /* renamed from: a, reason: collision with root package name */
    public final Set f328533a;

    /* renamed from: b, reason: collision with root package name */
    public final zl5.c f328534b;

    public p(Set set, zl5.c cVar) {
        this.f328533a = set;
        this.f328534b = cVar;
    }

    public static String b(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + bm5.o.p(((X509Certificate) certificate).getPublicKey().getEncoded()).k("SHA-256").h();
    }

    public void a(String str, List list) {
        List listEmptyList = Collections.emptyList();
        Iterator it = this.f328533a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        zl5.c cVar = this.f328534b;
        if (cVar != null) {
            list = cVar.a(list, str);
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (listEmptyList.size() > 0) {
                s.e.a(listEmptyList.get(0));
                throw null;
            }
        }
        StringBuilder sb6 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i17 = 0; i17 < size2; i17++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i17);
            sb6.append("\n    ");
            sb6.append(b(x509Certificate));
            sb6.append(": ");
            sb6.append(x509Certificate.getSubjectDN().getName());
        }
        sb6.append("\n  Pinned certificates for ");
        sb6.append(str);
        sb6.append(":");
        int size3 = listEmptyList.size();
        for (int i18 = 0; i18 < size3; i18++) {
            s.e.a(listEmptyList.get(i18));
            sb6.append("\n    null");
        }
        throw new SSLPeerUnverifiedException(sb6.toString());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (ql5.e.i(this.f328534b, pVar.f328534b) && this.f328533a.equals(pVar.f328533a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        zl5.c cVar = this.f328534b;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f328533a.hashCode();
    }
}
