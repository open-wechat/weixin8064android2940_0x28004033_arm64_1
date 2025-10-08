package xl5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes14.dex */
public final class b extends zl5.c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f424745a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f424746b;

    public b(Object obj, Method method) {
        this.f424745a = obj;
        this.f424746b = method;
    }

    @Override // zl5.c
    public List a(List list, String str) throws SSLPeerUnverifiedException {
        try {
            return (List) this.f424746b.invoke(this.f424745a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
        } catch (IllegalAccessException e16) {
            throw new AssertionError(e16);
        } catch (InvocationTargetException e17) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e17.getMessage());
            sSLPeerUnverifiedException.initCause(e17);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return obj instanceof b;
    }

    public int hashCode() {
        return 0;
    }
}
