package ul5;

import bm5.h0;
import bm5.l;
import bm5.m;
import bm5.v;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import pl5.a1;
import pl5.c1;
import pl5.f0;
import pl5.i0;
import pl5.k0;
import pl5.n;
import pl5.o0;
import pl5.q0;
import pl5.w0;
import pl5.z0;
import sl5.j;
import tl5.k;

/* loaded from: classes14.dex */
public final class h implements tl5.d {

    /* renamed from: a */
    public final q0 f374147a;

    /* renamed from: b */
    public final j f374148b;

    /* renamed from: c */
    public final m f374149c;

    /* renamed from: d */
    public final l f374150d;

    /* renamed from: e */
    public int f374151e = 0;

    /* renamed from: f */
    public long f374152f = 262144;

    public h(q0 q0Var, j jVar, m mVar, l lVar) {
        this.f374147a = q0Var;
        this.f374148b = jVar;
        this.f374149c = mVar;
        this.f374150d = lVar;
    }

    @Override // tl5.d
    public c1 a(a1 a1Var) throws IOException {
        j jVar = this.f374148b;
        f0 f0Var = jVar.f357307f;
        n nVar = jVar.f357306e;
        f0Var.getClass();
        String strB = a1Var.b("Content-Type");
        if (!tl5.g.b(a1Var)) {
            return new tl5.j(strB, 0L, v.b(g(0L)));
        }
        if ("chunked".equalsIgnoreCase(a1Var.b("Transfer-Encoding"))) {
            k0 k0Var = a1Var.f328430d.f328656a;
            if (this.f374151e == 4) {
                this.f374151e = 5;
                return new tl5.j(strB, -1L, v.b(new d(this, k0Var)));
            }
            throw new IllegalStateException("state: " + this.f374151e);
        }
        long jA = tl5.g.a(a1Var);
        if (jA != -1) {
            return new tl5.j(strB, jA, v.b(g(jA)));
        }
        if (this.f374151e != 4) {
            throw new IllegalStateException("state: " + this.f374151e);
        }
        if (jVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f374151e = 5;
        jVar.f();
        return new tl5.j(strB, -1L, v.b(new g(this)));
    }

    @Override // tl5.d
    public bm5.f0 b(w0 w0Var, long j16) {
        if ("chunked".equalsIgnoreCase(w0Var.a("Transfer-Encoding"))) {
            if (this.f374151e == 1) {
                this.f374151e = 2;
                return new c(this);
            }
            throw new IllegalStateException("state: " + this.f374151e);
        }
        if (j16 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f374151e == 1) {
            this.f374151e = 2;
            return new e(this, j16);
        }
        throw new IllegalStateException("state: " + this.f374151e);
    }

    @Override // tl5.d
    public void c() {
        this.f374150d.flush();
    }

    @Override // tl5.d
    public void cancel() throws IOException {
        sl5.d dVarB = this.f374148b.b();
        if (dVarB != null) {
            ql5.e.d(dVarB.f357277d);
        }
    }

    @Override // tl5.d
    public void d() {
        this.f374150d.flush();
    }

    @Override // tl5.d
    public void e(w0 w0Var) {
        Proxy.Type type = this.f374148b.b().f357276c.f328451b.type();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(w0Var.f328657b);
        sb6.append(' ');
        k0 k0Var = w0Var.f328656a;
        if (!k0Var.f328506a.equals("https") && type == Proxy.Type.HTTP) {
            sb6.append(k0Var);
        } else {
            sb6.append(k.a(k0Var));
        }
        sb6.append(" HTTP/1.1");
        i(w0Var.f328658c, sb6.toString());
    }

    @Override // tl5.d
    public z0 f(boolean z16) {
        int i16 = this.f374151e;
        if (i16 != 1 && i16 != 3) {
            throw new IllegalStateException("state: " + this.f374151e);
        }
        try {
            String strG0 = this.f374149c.G0(this.f374152f);
            this.f374152f -= strG0.length();
            tl5.m mVarA = tl5.m.a(strG0);
            int i17 = mVarA.f365751b;
            z0 z0Var = new z0();
            z0Var.f328667b = mVarA.f365750a;
            z0Var.f328668c = i17;
            z0Var.f328669d = mVarA.f365752c;
            z0Var.f328671f = h().e();
            if (z16 && i17 == 100) {
                return null;
            }
            if (i17 == 100) {
                this.f374151e = 3;
                return z0Var;
            }
            this.f374151e = 4;
            return z0Var;
        } catch (EOFException e16) {
            IOException iOException = new IOException("unexpected end of stream on " + this.f374148b);
            iOException.initCause(e16);
            throw iOException;
        }
    }

    public h0 g(long j16) {
        if (this.f374151e == 4) {
            this.f374151e = 5;
            return new f(this, j16);
        }
        throw new IllegalStateException("state: " + this.f374151e);
    }

    public i0 h() {
        pl5.h0 h0Var = new pl5.h0();
        while (true) {
            String strG0 = this.f374149c.G0(this.f374152f);
            this.f374152f -= strG0.length();
            if (strG0.length() == 0) {
                return new i0(h0Var);
            }
            ((o0) ql5.a.f338032a).getClass();
            h0Var.a(strG0);
        }
    }

    public void i(i0 i0Var, String str) {
        if (this.f374151e != 0) {
            throw new IllegalStateException("state: " + this.f374151e);
        }
        l lVar = this.f374150d;
        lVar.J0(str).J0(APLogFileUtil.SEPARATOR_LINE);
        int length = i0Var.f328490a.length / 2;
        for (int i16 = 0; i16 < length; i16++) {
            lVar.J0(i0Var.d(i16)).J0(": ").J0(i0Var.f(i16)).J0(APLogFileUtil.SEPARATOR_LINE);
        }
        lVar.J0(APLogFileUtil.SEPARATOR_LINE);
        this.f374151e = 1;
    }
}
