package xl5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes14.dex */
public final class g extends k {

    /* renamed from: c */
    public final Method f424757c;

    /* renamed from: d */
    public final Method f424758d;

    public g(Method method, Method method2) {
        this.f424757c = method;
        this.f424758d = method2;
    }

    @Override // xl5.k
    public void f(SSLSocket sSLSocket, String str, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = (ArrayList) k.b(list);
            this.f424757c.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e16) {
            throw ql5.e.a("unable to set ssl parameters", e16);
        }
    }

    @Override // xl5.k
    public String i(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f424758d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e16) {
            throw ql5.e.a("failed to get ALPN selected protocol", e16);
        } catch (InvocationTargetException e17) {
            if (e17.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw ql5.e.a("failed to get ALPN selected protocol", e17);
        }
    }
}
