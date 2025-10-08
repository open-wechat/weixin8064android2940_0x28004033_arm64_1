package sl5;

import bm5.h0;
import bm5.j0;
import bm5.l;
import bm5.m;
import bm5.v;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.o;
import pl5.a1;
import pl5.d1;
import pl5.f0;
import pl5.g0;
import pl5.k0;
import pl5.l0;
import pl5.n;
import pl5.o0;
import pl5.p;
import pl5.q0;
import pl5.r0;
import pl5.v0;
import pl5.w0;
import pl5.z0;
import vl5.m0;
import vl5.q;
import vl5.t;
import vl5.z;
import xl5.k;

/* loaded from: classes14.dex */
public final class d extends t {

    /* renamed from: b */
    public final pl5.t f357275b;

    /* renamed from: c */
    public final d1 f357276c;

    /* renamed from: d */
    public Socket f357277d;

    /* renamed from: e */
    public Socket f357278e;

    /* renamed from: f */
    public g0 f357279f;

    /* renamed from: g */
    public r0 f357280g;

    /* renamed from: h */
    public z f357281h;

    /* renamed from: i */
    public m f357282i;

    /* renamed from: j */
    public l f357283j;

    /* renamed from: k */
    public boolean f357284k;

    /* renamed from: l */
    public int f357285l;

    /* renamed from: m */
    public int f357286m = 1;

    /* renamed from: n */
    public final List f357287n = new ArrayList();

    /* renamed from: o */
    public long f357288o = Database.DictDefaultMatchValue;

    public d(pl5.t tVar, d1 d1Var) {
        this.f357275b = tVar;
        this.f357276c = d1Var;
    }

    @Override // vl5.t
    public void a(z zVar) {
        int i16;
        synchronized (this.f357275b) {
            try {
                synchronized (zVar) {
                    m0 m0Var = zVar.f384569y;
                    i16 = (m0Var.f384520a & 16) != 0 ? m0Var.f384521b[4] : Integer.MAX_VALUE;
                }
                this.f357286m = i16;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // vl5.t
    public void b(vl5.g0 g0Var) {
        g0Var.c(vl5.b.REFUSED_STREAM);
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0100 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0176 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r16, int r17, int r18, int r19, boolean r20, pl5.n r21, pl5.f0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sl5.d.c(int, int, int, int, boolean, pl5.n, pl5.f0):void");
    }

    public final void d(int i16, int i17, n nVar, f0 f0Var) throws IOException {
        d1 d1Var = this.f357276c;
        Proxy proxy = d1Var.f328451b;
        this.f357277d = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? d1Var.f328450a.f328421c.createSocket() : new Socket(proxy);
        InetSocketAddress inetSocketAddress = d1Var.f328452c;
        f0Var.getClass();
        this.f357277d.setSoTimeout(i17);
        try {
            k.f424770a.g(this.f357277d, d1Var.f328452c, i16);
            try {
                this.f357282i = v.b(v.g(this.f357277d));
                this.f357283j = v.a(v.d(this.f357277d));
            } catch (NullPointerException e16) {
                if ("throw with null exception".equals(e16.getMessage())) {
                    throw new IOException(e16);
                }
            }
        } catch (ConnectException e17) {
            ConnectException connectException = new ConnectException("Failed to connect to " + d1Var.f328452c);
            connectException.initCause(e17);
            throw connectException;
        }
    }

    public final void e(int i16, int i17, int i18, n nVar, f0 f0Var) throws IOException {
        v0 v0Var = new v0();
        d1 d1Var = this.f357276c;
        v0Var.f(d1Var.f328450a.f328419a);
        v0Var.c("CONNECT", null);
        pl5.a aVar = d1Var.f328450a;
        v0Var.f328641c.e("Host", ql5.e.k(aVar.f328419a, true));
        v0Var.f328641c.e("Proxy-Connection", "Keep-Alive");
        v0Var.f328641c.e("User-Agent", "okhttp/3.12.13");
        w0 w0VarA = v0Var.a();
        z0 z0Var = new z0();
        z0Var.f328666a = w0VarA;
        z0Var.f328667b = r0.HTTP_1_1;
        z0Var.f328668c = 407;
        z0Var.f328669d = "Preemptive Authenticate";
        z0Var.f328672g = ql5.e.f338038c;
        z0Var.f328676k = -1L;
        z0Var.f328677l = -1L;
        z0Var.f328671f.e("Proxy-Authenticate", "OkHttp-Preemptive");
        z0Var.a();
        aVar.f328422d.getClass();
        d(i16, i17, nVar, f0Var);
        String str = "CONNECT " + ql5.e.k(w0VarA.f328656a, true) + " HTTP/1.1";
        m mVar = this.f357282i;
        ul5.h hVar = new ul5.h(null, null, mVar, this.f357283j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mVar.h().g(i17, timeUnit);
        this.f357283j.h().g(i18, timeUnit);
        hVar.i(w0VarA.f328658c, str);
        hVar.d();
        z0 z0VarF = hVar.f(false);
        z0VarF.f328666a = w0VarA;
        a1 a1VarA = z0VarF.a();
        long jA = tl5.g.a(a1VarA);
        if (jA == -1) {
            jA = 0;
        }
        h0 h0VarG = hVar.g(jA);
        ql5.e.q(h0VarG, Integer.MAX_VALUE, timeUnit);
        ((ul5.f) h0VarG).close();
        int i19 = a1VarA.f328432f;
        if (i19 == 200) {
            if (!this.f357282i.l().u1() || !this.f357283j.l().u1()) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        } else {
            if (i19 == 407) {
                d1Var.f328450a.f328422d.getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            throw new IOException("Unexpected response code for CONNECT: " + i19);
        }
    }

    public final void f(b bVar, int i16, n nVar, f0 f0Var) throws Throwable {
        SSLSocket sSLSocket;
        d1 d1Var = this.f357276c;
        pl5.a aVar = d1Var.f328450a;
        SSLSocketFactory sSLSocketFactory = aVar.f328427i;
        r0 r0VarA = r0.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = aVar.f328423e;
            r0 r0Var = r0.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(r0Var)) {
                this.f357278e = this.f357277d;
                this.f357280g = r0VarA;
                return;
            } else {
                this.f357278e = this.f357277d;
                this.f357280g = r0Var;
                i(i16);
                return;
            }
        }
        f0Var.getClass();
        pl5.a aVar2 = d1Var.f328450a;
        SSLSocketFactory sSLSocketFactory2 = aVar2.f328427i;
        k0 k0Var = aVar2.f328419a;
        try {
            try {
                sSLSocket = (SSLSocket) sSLSocketFactory2.createSocket(this.f357277d, k0Var.f328509d, k0Var.f328510e, true);
                try {
                    pl5.v vVarA = bVar.a(sSLSocket);
                    String str = k0Var.f328509d;
                    boolean z16 = vVarA.f328636b;
                    if (z16) {
                        k.f424770a.f(sSLSocket, str, aVar2.f328423e);
                    }
                    sSLSocket.startHandshake();
                    SSLSession session = sSLSocket.getSession();
                    g0 g0VarA = g0.a(session);
                    boolean zVerify = aVar2.f328428j.verify(str, session);
                    List list2 = g0VarA.f328471c;
                    if (zVerify) {
                        aVar2.f328429k.a(str, list2);
                        String strI = z16 ? k.f424770a.i(sSLSocket) : null;
                        this.f357278e = sSLSocket;
                        this.f357282i = v.b(v.g(sSLSocket));
                        this.f357283j = v.a(v.d(this.f357278e));
                        this.f357279f = g0VarA;
                        if (strI != null) {
                            r0VarA = r0.a(strI);
                        }
                        this.f357280g = r0VarA;
                        k.f424770a.a(sSLSocket);
                        if (this.f357280g == r0.HTTP_2) {
                            i(i16);
                            return;
                        }
                        return;
                    }
                    if (list2.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + str + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) list2.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + str + " not verified:\n    certificate: " + p.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + zl5.d.a(x509Certificate));
                } catch (AssertionError e16) {
                    e = e16;
                    if (!ql5.e.o(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th6) {
                    th = th6;
                    if (sSLSocket != null) {
                        k.f424770a.a(sSLSocket);
                    }
                    ql5.e.d(sSLSocket);
                    throw th;
                }
            } catch (AssertionError e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
            sSLSocket = null;
        }
    }

    public boolean g(pl5.a aVar, d1 d1Var) {
        if (((ArrayList) this.f357287n).size() < this.f357286m && !this.f357284k) {
            ql5.a aVar2 = ql5.a.f338032a;
            d1 d1Var2 = this.f357276c;
            pl5.a aVar3 = d1Var2.f328450a;
            ((o0) aVar2).getClass();
            if (!aVar3.a(aVar)) {
                return false;
            }
            k0 k0Var = aVar.f328419a;
            if (k0Var.f328509d.equals(d1Var2.f328450a.f328419a.f328509d)) {
                return true;
            }
            if (this.f357281h == null || d1Var == null || d1Var.f328451b.type() != Proxy.Type.DIRECT || d1Var2.f328451b.type() != Proxy.Type.DIRECT || !d1Var2.f328452c.equals(d1Var.f328452c) || d1Var.f328450a.f328428j != zl5.d.f446263a || !j(k0Var)) {
                return false;
            }
            try {
                aVar.f328429k.a(k0Var.f328509d, this.f357279f.f328471c);
                return true;
            } catch (SSLPeerUnverifiedException unused) {
            }
        }
        return false;
    }

    public tl5.d h(q0 q0Var, l0 l0Var, j jVar) throws SocketException {
        if (this.f357281h != null) {
            return new vl5.i(q0Var, l0Var, jVar, this.f357281h);
        }
        this.f357278e.setSoTimeout(((tl5.i) l0Var).f365740j);
        j0 j0VarH = this.f357282i.h();
        long j16 = ((tl5.i) l0Var).f365740j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j0VarH.g(j16, timeUnit);
        this.f357283j.h().g(r6.f365741k, timeUnit);
        return new ul5.h(q0Var, jVar, this.f357282i, this.f357283j);
    }

    public final void i(int i16) throws SocketException {
        this.f357278e.setSoTimeout(0);
        q qVar = new q(true);
        Socket socket = this.f357278e;
        String str = this.f357276c.f328450a.f328419a.f328509d;
        m mVar = this.f357282i;
        l lVar = this.f357283j;
        qVar.f384531a = socket;
        qVar.f384532b = str;
        qVar.f384533c = mVar;
        qVar.f384534d = lVar;
        qVar.f384535e = this;
        qVar.f384536f = i16;
        z zVar = new z(qVar);
        this.f357281h = zVar;
        vl5.h0 h0Var = zVar.A;
        synchronized (h0Var) {
            if (h0Var.f384494h) {
                throw new IOException("closed");
            }
            if (h0Var.f384491e) {
                Logger logger = vl5.h0.f384489m;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ql5.e.j(">> CONNECTION %s", vl5.g.f384471a.m()));
                }
                l lVar2 = h0Var.f384490d;
                byte[] bArr = vl5.g.f384471a.f17071f;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                o.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                lVar2.write(bArrCopyOf);
                h0Var.f384490d.flush();
            }
        }
        vl5.h0 h0Var2 = zVar.A;
        m0 m0Var = zVar.f384568x;
        synchronized (h0Var2) {
            if (h0Var2.f384494h) {
                throw new IOException("closed");
            }
            h0Var2.c(0, Integer.bitCount(m0Var.f384520a) * 6, (byte) 4, (byte) 0);
            int i17 = 0;
            while (i17 < 10) {
                if (((1 << i17) & m0Var.f384520a) != 0) {
                    h0Var2.f384490d.m1(i17 == 4 ? 3 : i17 == 7 ? 4 : i17);
                    h0Var2.f384490d.m(m0Var.f384521b[i17]);
                }
                i17++;
            }
            h0Var2.f384490d.flush();
        }
        if (zVar.f384568x.a() != 65535) {
            zVar.A.n(0, r0 - 65535);
        }
        new Thread(zVar.B).start();
    }

    public boolean j(k0 k0Var) {
        int i16 = k0Var.f328510e;
        k0 k0Var2 = this.f357276c.f328450a.f328419a;
        if (i16 != k0Var2.f328510e) {
            return false;
        }
        String str = k0Var2.f328509d;
        String str2 = k0Var.f328509d;
        if (str2.equals(str)) {
            return true;
        }
        g0 g0Var = this.f357279f;
        return g0Var != null && zl5.d.f446263a.c(str2, (X509Certificate) g0Var.f328471c.get(0));
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Connection{");
        d1 d1Var = this.f357276c;
        sb6.append(d1Var.f328450a.f328419a.f328509d);
        sb6.append(":");
        sb6.append(d1Var.f328450a.f328419a.f328510e);
        sb6.append(", proxy=");
        sb6.append(d1Var.f328451b);
        sb6.append(" hostAddress=");
        sb6.append(d1Var.f328452c);
        sb6.append(" cipherSuite=");
        g0 g0Var = this.f357279f;
        sb6.append(g0Var != null ? g0Var.f328470b : LiteAppCenter.FRAMEWORK_TYPE_NONE);
        sb6.append(" protocol=");
        sb6.append(this.f357280g);
        sb6.append('}');
        return sb6.toString();
    }
}
