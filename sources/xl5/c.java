package xl5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes14.dex */
public final class c implements zl5.e {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f424747a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f424748b;

    public c(X509TrustManager x509TrustManager, Method method) {
        this.f424748b = method;
        this.f424747a = x509TrustManager;
    }

    @Override // zl5.e
    public X509Certificate a(X509Certificate x509Certificate) {
        try {
            TrustAnchor trustAnchor = (TrustAnchor) this.f424748b.invoke(this.f424747a, x509Certificate);
            if (trustAnchor != null) {
                return trustAnchor.getTrustedCert();
            }
            return null;
        } catch (IllegalAccessException e16) {
            throw ql5.e.a("unable to get issues and signature", e16);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f424747a.equals(cVar.f424747a) && this.f424748b.equals(cVar.f424748b);
    }

    public int hashCode() {
        return this.f424747a.hashCode() + (this.f424748b.hashCode() * 31);
    }
}
