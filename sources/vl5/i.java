package vl5;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import pl5.a1;
import pl5.c1;
import pl5.o0;
import pl5.q0;
import pl5.r0;
import pl5.w0;
import pl5.z0;

/* loaded from: classes14.dex */
public final class i implements tl5.d {

    /* renamed from: f, reason: collision with root package name */
    public static final List f384496f = ql5.e.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: g, reason: collision with root package name */
    public static final List f384497g = ql5.e.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    public final pl5.l0 f384498a;

    /* renamed from: b, reason: collision with root package name */
    public final sl5.j f384499b;

    /* renamed from: c, reason: collision with root package name */
    public final z f384500c;

    /* renamed from: d, reason: collision with root package name */
    public g0 f384501d;

    /* renamed from: e, reason: collision with root package name */
    public final r0 f384502e;

    public i(q0 q0Var, pl5.l0 l0Var, sl5.j jVar, z zVar) {
        this.f384498a = l0Var;
        this.f384499b = jVar;
        this.f384500c = zVar;
        List list = q0Var.f328564f;
        r0 r0Var = r0.H2_PRIOR_KNOWLEDGE;
        this.f384502e = list.contains(r0Var) ? r0Var : r0.HTTP_2;
    }

    @Override // tl5.d
    public c1 a(a1 a1Var) {
        sl5.j jVar = this.f384499b;
        pl5.f0 f0Var = jVar.f357307f;
        pl5.n nVar = jVar.f357306e;
        f0Var.getClass();
        return new tl5.j(a1Var.b("Content-Type"), tl5.g.a(a1Var), bm5.v.b(new h(this, this.f384501d.f384481g)));
    }

    @Override // tl5.d
    public bm5.f0 b(w0 w0Var, long j16) {
        g0 g0Var = this.f384501d;
        synchronized (g0Var) {
            if (!g0Var.f384480f && !g0Var.e()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return g0Var.f384482h;
    }

    @Override // tl5.d
    public void c() {
        this.f384500c.flush();
    }

    @Override // tl5.d
    public void cancel() {
        g0 g0Var = this.f384501d;
        if (g0Var != null) {
            b bVar = b.CANCEL;
            if (g0Var.d(bVar)) {
                g0Var.f384478d.q(g0Var.f384477c, bVar);
            }
        }
    }

    @Override // tl5.d
    public void d() throws IOException {
        g0 g0Var = this.f384501d;
        synchronized (g0Var) {
            if (!g0Var.f384480f && !g0Var.e()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        g0Var.f384482h.close();
    }

    @Override // tl5.d
    public void e(w0 w0Var) {
        int i16;
        g0 g0Var;
        if (this.f384501d != null) {
            return;
        }
        w0Var.getClass();
        pl5.i0 i0Var = w0Var.f328658c;
        ArrayList arrayList = new ArrayList((i0Var.f328490a.length / 2) + 4);
        arrayList.add(new c(c.f384430f, w0Var.f328657b));
        bm5.o oVar = c.f384431g;
        pl5.k0 k0Var = w0Var.f328656a;
        arrayList.add(new c(oVar, tl5.k.a(k0Var)));
        String strA = w0Var.a("Host");
        if (strA != null) {
            arrayList.add(new c(c.f384433i, strA));
        }
        arrayList.add(new c(c.f384432h, k0Var.f328506a));
        int length = i0Var.f328490a.length / 2;
        for (int i17 = 0; i17 < length; i17++) {
            bm5.o oVarA = bm5.o.f17068h.a(i0Var.d(i17).toLowerCase(Locale.US));
            if (!f384496f.contains(oVarA.t())) {
                arrayList.add(new c(oVarA, i0Var.f(i17)));
            }
        }
        z zVar = this.f384500c;
        boolean z16 = !false;
        synchronized (zVar.A) {
            synchronized (zVar) {
                if (zVar.f384556i > 1073741823) {
                    zVar.j(b.REFUSED_STREAM);
                }
                if (zVar.f384557m) {
                    throw new a();
                }
                i16 = zVar.f384556i;
                zVar.f384556i = i16 + 2;
                g0Var = new g0(i16, zVar, z16, false, null);
                if (g0Var.f()) {
                    zVar.f384553f.put(Integer.valueOf(i16), g0Var);
                }
            }
            h0 h0Var = zVar.A;
            synchronized (h0Var) {
                if (h0Var.f384494h) {
                    throw new IOException("closed");
                }
                h0Var.i(z16, i16, arrayList);
            }
        }
        h0 h0Var2 = zVar.A;
        synchronized (h0Var2) {
            if (h0Var2.f384494h) {
                throw new IOException("closed");
            }
            h0Var2.f384490d.flush();
        }
        this.f384501d = g0Var;
        f0 f0Var = g0Var.f384483i;
        long j16 = ((tl5.i) this.f384498a).f365740j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f0Var.g(j16, timeUnit);
        this.f384501d.f384484j.g(((tl5.i) this.f384498a).f365741k, timeUnit);
    }

    @Override // tl5.d
    public z0 f(boolean z16) throws ProtocolException, NumberFormatException {
        pl5.i0 i0Var;
        g0 g0Var = this.f384501d;
        synchronized (g0Var) {
            g0Var.f384483i.i();
            while (((ArrayDeque) g0Var.f384479e).isEmpty() && g0Var.f384485k == null) {
                try {
                    g0Var.g();
                } catch (Throwable th6) {
                    g0Var.f384483i.m();
                    throw th6;
                }
            }
            g0Var.f384483i.m();
            if (((ArrayDeque) g0Var.f384479e).isEmpty()) {
                throw new n0(g0Var.f384485k);
            }
            i0Var = (pl5.i0) ((ArrayDeque) g0Var.f384479e).removeFirst();
        }
        r0 r0Var = this.f384502e;
        ArrayList arrayList = new ArrayList(20);
        int length = i0Var.f328490a.length / 2;
        tl5.m mVarA = null;
        for (int i16 = 0; i16 < length; i16++) {
            String strD = i0Var.d(i16);
            String strF = i0Var.f(i16);
            if (strD.equals(":status")) {
                mVarA = tl5.m.a("HTTP/1.1 " + strF);
            } else if (!f384497g.contains(strD)) {
                ((o0) ql5.a.f338032a).getClass();
                arrayList.add(strD);
                arrayList.add(strF.trim());
            }
        }
        if (mVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        z0 z0Var = new z0();
        z0Var.f328667b = r0Var;
        z0Var.f328668c = mVarA.f365751b;
        z0Var.f328669d = mVarA.f365752c;
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        pl5.h0 h0Var = new pl5.h0();
        Collections.addAll(h0Var.f328477a, strArr);
        z0Var.f328671f = h0Var;
        if (z16) {
            ((o0) ql5.a.f338032a).getClass();
            if (z0Var.f328668c == 100) {
                return null;
            }
        }
        return z0Var;
    }
}
