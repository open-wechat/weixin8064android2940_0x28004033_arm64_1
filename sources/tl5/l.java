package tl5;

import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import pl5.a1;
import pl5.d1;
import pl5.f0;
import pl5.j0;
import pl5.k0;
import pl5.l0;
import pl5.m0;
import pl5.n;
import pl5.p;
import pl5.q0;
import pl5.v0;
import pl5.w0;
import pl5.y0;
import pl5.z0;

/* loaded from: classes14.dex */
public final class l implements m0 {

    /* renamed from: a */
    public final q0 f365746a;

    /* renamed from: b */
    public volatile sl5.j f365747b;

    /* renamed from: c */
    public Object f365748c;

    /* renamed from: d */
    public volatile boolean f365749d;

    public l(q0 q0Var, boolean z16) {
        this.f365746a = q0Var;
    }

    @Override // pl5.m0
    public a1 a(l0 l0Var) throws IOException {
        a1 a1VarA;
        d dVar;
        w0 w0Var = ((i) l0Var).f365736f;
        i iVar = (i) l0Var;
        n nVar = iVar.f365737g;
        f0 f0Var = iVar.f365738h;
        sl5.j jVar = new sl5.j(this.f365746a.f328580y, b(w0Var.f328656a), nVar, f0Var, this.f365748c);
        this.f365747b = jVar;
        int i16 = 0;
        a1 a1Var = null;
        while (!this.f365749d) {
            try {
                try {
                    a1VarA = iVar.a(w0Var, jVar, null, null);
                    if (a1Var != null) {
                        z0 z0Var = new z0(a1VarA);
                        z0 z0Var2 = new z0(a1Var);
                        z0Var2.f328672g = null;
                        a1 a1VarA2 = z0Var2.a();
                        if (a1VarA2.f328436m != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        z0Var.f328675j = a1VarA2;
                        a1VarA = z0Var.a();
                    }
                } catch (IOException e16) {
                    if (!d(e16, jVar, !(e16 instanceof vl5.a), w0Var)) {
                        throw e16;
                    }
                } catch (sl5.f e17) {
                    if (!d(e17.f357291e, jVar, false, w0Var)) {
                        throw e17.f357290d;
                    }
                }
                try {
                    w0 w0VarC = c(a1VarA, jVar.f357304c);
                    if (w0VarC == null) {
                        jVar.g();
                        return a1VarA;
                    }
                    ql5.e.c(a1VarA.f328436m);
                    int i17 = i16 + 1;
                    if (i17 > 20) {
                        jVar.g();
                        throw new ProtocolException("Too many follow-up requests: " + i17);
                    }
                    if (f(a1VarA, w0VarC.f328656a)) {
                        synchronized (jVar.f357305d) {
                            dVar = jVar.f357315n;
                        }
                        if (dVar != null) {
                            throw new IllegalStateException("Closing the body of " + a1VarA + " didn't close its backing stream. Bad interceptor?");
                        }
                    } else {
                        jVar.g();
                        jVar = new sl5.j(this.f365746a.f328580y, b(w0VarC.f328656a), nVar, f0Var, this.f365748c);
                        this.f365747b = jVar;
                    }
                    a1Var = a1VarA;
                    w0Var = w0VarC;
                    i16 = i17;
                } catch (IOException e18) {
                    jVar.g();
                    throw e18;
                }
            } catch (Throwable th6) {
                jVar.h(null);
                jVar.g();
                throw th6;
            }
        }
        jVar.g();
        throw new IOException("Canceled");
    }

    public final pl5.a b(k0 k0Var) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        p pVar;
        boolean zEquals = k0Var.f328506a.equals("https");
        q0 q0Var = this.f365746a;
        if (zEquals) {
            sSLSocketFactory = q0Var.f328574s;
            hostnameVerifier = q0Var.f328576u;
            pVar = q0Var.f328577v;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            pVar = null;
        }
        return new pl5.a(k0Var.f328509d, k0Var.f328510e, q0Var.f328581z, q0Var.f328573r, sSLSocketFactory, hostnameVerifier, pVar, q0Var.f328578w, q0Var.f328563e, q0Var.f328564f, q0Var.f328565g, q0Var.f328569n);
    }

    public final w0 c(a1 a1Var, d1 d1Var) throws ProtocolException {
        String strB;
        j0 j0Var;
        if (a1Var == null) {
            throw new IllegalStateException();
        }
        w0 w0Var = a1Var.f328430d;
        String str = w0Var.f328657b;
        y0 y0Var = null;
        q0 q0Var = this.f365746a;
        int i16 = a1Var.f328432f;
        if (i16 == 307 || i16 == 308) {
            if (!str.equals("GET") && !str.equals("HEAD")) {
                return null;
            }
        } else {
            if (i16 == 401) {
                q0Var.f328579x.getClass();
                return null;
            }
            a1 a1Var2 = a1Var.f328439p;
            if (i16 == 503) {
                if ((a1Var2 == null || a1Var2.f328432f != 503) && e(a1Var, Integer.MAX_VALUE) == 0) {
                    return w0Var;
                }
                return null;
            }
            if (i16 == 407) {
                if (d1Var.f328451b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                q0Var.f328578w.getClass();
                return null;
            }
            if (i16 == 408) {
                if (!q0Var.C) {
                    return null;
                }
                if ((a1Var2 == null || a1Var2.f328432f != 408) && e(a1Var, 0) <= 0) {
                    return w0Var;
                }
                return null;
            }
            switch (i16) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!q0Var.B || (strB = a1Var.b("Location")) == null) {
            return null;
        }
        k0 k0Var = w0Var.f328656a;
        k0Var.getClass();
        try {
            j0Var = new j0();
            j0Var.b(k0Var, strB);
        } catch (IllegalArgumentException unused) {
            j0Var = null;
        }
        k0 k0VarA = j0Var != null ? j0Var.a() : null;
        if (k0VarA == null) {
            return null;
        }
        if (!k0VarA.f328506a.equals(k0Var.f328506a) && !q0Var.A) {
            return null;
        }
        v0 v0Var = new v0(w0Var);
        if (h.b(str)) {
            boolean zEquals = str.equals("PROPFIND");
            if (!str.equals("PROPFIND")) {
                v0Var.c("GET", null);
            } else {
                if (zEquals) {
                    y0Var = null;
                    w0Var.getClass();
                }
                v0Var.c(str, y0Var);
            }
            if (!zEquals) {
                v0Var.d("Transfer-Encoding");
                v0Var.d("Content-Length");
                v0Var.d("Content-Type");
            }
        }
        if (!f(a1Var, k0VarA)) {
            v0Var.d("Authorization");
        }
        v0Var.f(k0VarA);
        return v0Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.io.IOException r3, sl5.j r4, boolean r5, pl5.w0 r6) throws java.io.IOException {
        /*
            r2 = this;
            r4.h(r3)
            pl5.q0 r0 = r2.f365746a
            boolean r0 = r0.C
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            if (r5 == 0) goto L15
            r6.getClass()
            boolean r6 = r3 instanceof java.io.FileNotFoundException
            if (r6 == 0) goto L15
            return r1
        L15:
            boolean r6 = r3 instanceof java.net.ProtocolException
            r0 = 1
            if (r6 == 0) goto L1b
            goto L37
        L1b:
            boolean r6 = r3 instanceof java.io.InterruptedIOException
            if (r6 == 0) goto L26
            boolean r3 = r3 instanceof java.net.SocketTimeoutException
            if (r3 == 0) goto L37
            if (r5 != 0) goto L37
            goto L39
        L26:
            boolean r5 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r5 == 0) goto L33
            java.lang.Throwable r5 = r3.getCause()
            boolean r5 = r5 instanceof java.security.cert.CertificateException
            if (r5 == 0) goto L33
            goto L37
        L33:
            boolean r3 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 == 0) goto L39
        L37:
            r3 = r1
            goto L3a
        L39:
            r3 = r0
        L3a:
            if (r3 != 0) goto L3d
            return r1
        L3d:
            pl5.d1 r3 = r4.f357304c
            if (r3 != 0) goto L78
            sl5.g r3 = r4.f357303b
            if (r3 == 0) goto L54
            int r5 = r3.f357293b
            java.util.List r3 = r3.f357292a
            int r3 = r3.size()
            if (r5 >= r3) goto L51
            r3 = r0
            goto L52
        L51:
            r3 = r1
        L52:
            if (r3 != 0) goto L78
        L54:
            sl5.h r3 = r4.f357309h
            int r4 = r3.f357298e
            java.util.List r5 = r3.f357297d
            int r5 = r5.size()
            if (r4 >= r5) goto L62
            r4 = r0
            goto L63
        L62:
            r4 = r1
        L63:
            if (r4 != 0) goto L72
            java.util.List r3 = r3.f357300g
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L70
            goto L72
        L70:
            r3 = r1
            goto L73
        L72:
            r3 = r0
        L73:
            if (r3 == 0) goto L76
            goto L78
        L76:
            r3 = r1
            goto L79
        L78:
            r3 = r0
        L79:
            if (r3 != 0) goto L7c
            return r1
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tl5.l.d(java.io.IOException, sl5.j, boolean, pl5.w0):boolean");
    }

    public final int e(a1 a1Var, int i16) {
        String strB = a1Var.b("Retry-After");
        if (strB == null) {
            return i16;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final boolean f(a1 a1Var, k0 k0Var) {
        k0 k0Var2 = a1Var.f328430d.f328656a;
        return k0Var2.f328509d.equals(k0Var.f328509d) && k0Var2.f328510e == k0Var.f328510e && k0Var2.f328506a.equals(k0Var.f328506a);
    }
}
