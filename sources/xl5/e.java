package xl5;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import pl5.r0;

/* loaded from: classes14.dex */
public class e extends k {

    /* renamed from: c */
    public final j f424752c;

    /* renamed from: d */
    public final j f424753d;

    /* renamed from: e */
    public final j f424754e;

    /* renamed from: f */
    public final j f424755f;

    /* renamed from: g */
    public final d f424756g;

    public e(Class cls, j jVar, j jVar2, j jVar3, j jVar4) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Method method2;
        Method method3;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            method = cls2.getMethod("get", new Class[0]);
            method3 = cls2.getMethod("open", String.class);
            method2 = cls2.getMethod("warnIfOpen", new Class[0]);
        } catch (Exception unused) {
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f424756g = new d(method, method3, method2);
        this.f424752c = jVar;
        this.f424753d = jVar2;
        this.f424754e = jVar3;
        this.f424755f = jVar4;
    }

    @Override // xl5.k
    public zl5.c c(X509TrustManager x509TrustManager) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new b(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // xl5.k
    public zl5.e d(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new zl5.b(x509TrustManager.getAcceptedIssuers());
        }
    }

    @Override // xl5.k
    public void f(SSLSocket sSLSocket, String str, List list) throws NoSuchMethodException, SecurityException {
        if (str != null) {
            this.f424752c.c(sSLSocket, Boolean.TRUE);
            this.f424753d.c(sSLSocket, str);
        }
        j jVar = this.f424755f;
        if (jVar != null) {
            if (jVar.a(sSLSocket.getClass()) != null) {
                Object[] objArr = new Object[1];
                bm5.k kVar = new bm5.k();
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                    r0 r0Var = (r0) list.get(i16);
                    if (r0Var != r0.HTTP_1_0) {
                        kVar.E(r0Var.f328610d.length());
                        kVar.P(r0Var.f328610d);
                    }
                }
                objArr[0] = kVar.k(kVar.f17066e);
                try {
                    jVar.b(sSLSocket, objArr);
                } catch (InvocationTargetException e16) {
                    Throwable targetException = e16.getTargetException();
                    if (targetException instanceof RuntimeException) {
                        throw ((RuntimeException) targetException);
                    }
                    AssertionError assertionError = new AssertionError("Unexpected exception");
                    assertionError.initCause(targetException);
                    throw assertionError;
                }
            }
        }
    }

    @Override // xl5.k
    public void g(Socket socket, InetSocketAddress inetSocketAddress, int i16) throws IOException {
        try {
            socket.connect(inetSocketAddress, i16);
        } catch (AssertionError e16) {
            if (!ql5.e.o(e16)) {
                throw e16;
            }
            throw new IOException(e16);
        } catch (ClassCastException e17) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e17;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e17);
            throw iOException;
        } catch (SecurityException e18) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e18);
            throw iOException2;
        }
    }

    @Override // xl5.k
    public SSLContext h() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e16) {
            throw new IllegalStateException("No TLS provider", e16);
        }
    }

    @Override // xl5.k
    public String i(SSLSocket sSLSocket) {
        j jVar = this.f424754e;
        if (jVar == null) {
            return null;
        }
        if (!(jVar.a(sSLSocket.getClass()) != null)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) jVar.b(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, ql5.e.f338039d);
            }
            return null;
        } catch (InvocationTargetException e16) {
            Throwable targetException = e16.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    @Override // xl5.k
    public Object j(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        d dVar = this.f424756g;
        Method method = dVar.f424749a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            dVar.f424750b.invoke(objInvoke, str);
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // xl5.k
    public boolean k(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return n(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e16) {
            e = e16;
            throw ql5.e.a("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e17) {
            e = e17;
            throw ql5.e.a("unable to determine cleartext support", e);
        } catch (InvocationTargetException e18) {
            e = e18;
            throw ql5.e.a("unable to determine cleartext support", e);
        }
    }

    @Override // xl5.k
    public void l(int i16, String str, Throwable th6) {
        int iMin;
        int i17 = i16 != 5 ? 3 : 5;
        if (th6 != null) {
            str = str + '\n' + Log.getStackTraceString(th6);
        }
        int length = str.length();
        int i18 = 0;
        while (i18 < length) {
            int iIndexOf = str.indexOf(10, i18);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i18 + 4000);
                Log.println(i17, "OkHttp", str.substring(i18, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i18 = iMin;
                }
            }
            i18 = iMin + 1;
        }
    }

    @Override // xl5.k
    public void m(String str, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        d dVar = this.f424756g;
        dVar.getClass();
        boolean z16 = false;
        if (obj != null) {
            try {
                dVar.f424751c.invoke(obj, new Object[0]);
                z16 = true;
            } catch (Exception unused) {
            }
        }
        if (z16) {
            return;
        }
        l(5, str, null);
    }

    public final boolean n(String str, Class cls, Object obj) {
        try {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
            } catch (NoSuchMethodException unused) {
                return true;
            }
        } catch (NoSuchMethodException unused2) {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        }
    }
}
