package xl5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes14.dex */
public class i extends k {

    /* renamed from: c */
    public final Method f424762c;

    /* renamed from: d */
    public final Method f424763d;

    /* renamed from: e */
    public final Method f424764e;

    /* renamed from: f */
    public final Class f424765f;

    /* renamed from: g */
    public final Class f424766g;

    public i(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f424762c = method;
        this.f424763d = method2;
        this.f424764e = method3;
        this.f424765f = cls;
        this.f424766g = cls2;
    }

    @Override // xl5.k
    public void a(SSLSocket sSLSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f424764e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e16) {
            throw ql5.e.a("unable to remove alpn", e16);
        }
    }

    @Override // xl5.k
    public void f(SSLSocket sSLSocket, String str, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f424762c.invoke(null, sSLSocket, Proxy.newProxyInstance(k.class.getClassLoader(), new Class[]{this.f424765f, this.f424766g}, new h(k.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e16) {
            throw ql5.e.a("unable to set alpn", e16);
        }
    }

    @Override // xl5.k
    public String i(SSLSocket sSLSocket) {
        try {
            h hVar = (h) Proxy.getInvocationHandler(this.f424763d.invoke(null, sSLSocket));
            boolean z16 = hVar.f424760b;
            if (!z16 && hVar.f424761c == null) {
                k.f424770a.l(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z16) {
                return null;
            }
            return hVar.f424761c;
        } catch (IllegalAccessException | InvocationTargetException e16) {
            throw ql5.e.a("unable to get selected protocol", e16);
        }
    }
}
