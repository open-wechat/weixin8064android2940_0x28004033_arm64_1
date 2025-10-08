package am5;

import android.text.TextUtils;
import bm5.o;
import bm5.v;
import bm5.z;
import j6.a$$h;
import j6.a$$i;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import pl5.a1;
import pl5.f1;
import pl5.g1;
import pl5.n;
import pl5.r0;
import pl5.w0;

/* loaded from: classes14.dex */
public final class h implements f1, j {

    /* renamed from: u, reason: collision with root package name */
    public static final List f4542u = Collections.singletonList(r0.HTTP_1_1);

    /* renamed from: a, reason: collision with root package name */
    public final w0 f4543a;

    /* renamed from: b, reason: collision with root package name */
    public final g1 f4544b;

    /* renamed from: c, reason: collision with root package name */
    public final Random f4545c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4546d;

    /* renamed from: e, reason: collision with root package name */
    public final String f4547e;

    /* renamed from: f, reason: collision with root package name */
    public n f4548f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f4549g;

    /* renamed from: h, reason: collision with root package name */
    public k f4550h;

    /* renamed from: i, reason: collision with root package name */
    public m f4551i;

    /* renamed from: j, reason: collision with root package name */
    public ScheduledExecutorService f4552j;

    /* renamed from: k, reason: collision with root package name */
    public g f4553k;

    /* renamed from: n, reason: collision with root package name */
    public long f4556n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4557o;

    /* renamed from: p, reason: collision with root package name */
    public ScheduledFuture f4558p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4560r;

    /* renamed from: s, reason: collision with root package name */
    public int f4561s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4562t;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayDeque f4554l = new ArrayDeque();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque f4555m = new ArrayDeque();

    /* renamed from: q, reason: collision with root package name */
    public int f4559q = -1;

    public h(w0 w0Var, g1 g1Var, Random random, long j16) {
        if (!"GET".equals(w0Var.f328657b)) {
            throw new IllegalArgumentException("Request must be GET: " + w0Var.f328657b);
        }
        this.f4543a = w0Var;
        this.f4544b = g1Var;
        this.f4545c = random;
        this.f4546d = j16;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f4547e = o.p(bArr).h();
        this.f4549g = new a(this);
    }

    public void a(a1 a1Var) throws ProtocolException {
        if (a1Var.f328432f != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + a1Var.f328432f + " " + a1Var.f328433g + "'");
        }
        String strB = a1Var.b("Connection");
        if (!"Upgrade".equalsIgnoreCase(strB)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strB + "'");
        }
        String strB2 = a1Var.b("Upgrade");
        if (!"websocket".equalsIgnoreCase(strB2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strB2 + "'");
        }
        String strB3 = a1Var.b("Sec-WebSocket-Accept");
        String strH = o.f17068h.a(this.f4547e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").k("SHA-1").h();
        if (strH.equals(strB3)) {
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strH + "' but was '" + strB3 + "'");
    }

    public boolean b(int i16, String str) {
        o oVarA;
        synchronized (this) {
            try {
                String strA = i.a(i16);
                if (strA != null) {
                    throw new IllegalArgumentException(strA);
                }
                if (str != null) {
                    oVarA = o.f17068h.a(str);
                    if (oVarA.f17071f.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str));
                    }
                } else {
                    oVarA = null;
                }
                if (!this.f4560r && !this.f4557o) {
                    this.f4557o = true;
                    this.f4555m.add(new d(i16, oVarA, 60000L));
                    ScheduledExecutorService scheduledExecutorService = this.f4552j;
                    if (scheduledExecutorService != null) {
                        ((ScheduledThreadPoolExecutor) scheduledExecutorService).execute(this.f4549g);
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public void c(Exception exc, a1 a1Var) {
        synchronized (this) {
            if (this.f4560r) {
                return;
            }
            this.f4560r = true;
            g gVar = this.f4553k;
            this.f4553k = null;
            ScheduledFuture scheduledFuture = this.f4558p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.f4552j;
            if (scheduledExecutorService != null) {
                ((ScheduledThreadPoolExecutor) scheduledExecutorService).shutdown();
            }
            try {
                ((j6.a) this.f4544b).getClass();
                ch5.b.a("enricwu", "[onFailure] t : " + exc.getMessage());
            } finally {
                ql5.e.c(gVar);
            }
        }
    }

    public void d(String str, g gVar) {
        ScheduledExecutorService scheduledExecutorService;
        synchronized (this) {
            try {
                this.f4553k = gVar;
                this.f4551i = new m(gVar.f4539d, gVar.f4541f, this.f4545c);
                byte[] bArr = ql5.e.f338036a;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ql5.d(str, false));
                this.f4552j = scheduledThreadPoolExecutor;
                long j16 = this.f4546d;
                if (j16 != 0) {
                    scheduledThreadPoolExecutor.scheduleAtFixedRate(new f(this), j16, j16, TimeUnit.MILLISECONDS);
                }
                if (!this.f4555m.isEmpty() && (scheduledExecutorService = this.f4552j) != null) {
                    ((ScheduledThreadPoolExecutor) scheduledExecutorService).execute(this.f4549g);
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        this.f4550h = new k(gVar.f4539d, gVar.f4540e, this);
    }

    public void e() throws IOException {
        while (this.f4559q == -1) {
            k kVar = this.f4550h;
            kVar.b();
            if (!kVar.f4570h) {
                int i16 = kVar.f4567e;
                if (i16 != 1 && i16 != 2) {
                    throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i16));
                }
                while (!kVar.f4566d) {
                    long j16 = kVar.f4568f;
                    bm5.k kVar2 = kVar.f4572j;
                    if (j16 > 0) {
                        kVar.f4564b.y1(kVar2, j16);
                        if (!kVar.f4563a) {
                            bm5.i iVar = kVar.f4574l;
                            kVar2.j(iVar);
                            iVar.a(kVar2.f17066e - kVar.f4568f);
                            i.b(iVar, kVar.f4573k);
                            iVar.close();
                        }
                    }
                    if (kVar.f4569g) {
                        j jVar = kVar.f4565c;
                        if (i16 == 1) {
                            String strV = kVar2.v();
                            j6.a aVar = (j6.a) ((h) jVar).f4544b;
                            aVar.getClass();
                            if (!TextUtils.isEmpty(strV)) {
                                aVar.f277416f.post(new a$$i(aVar, strV));
                            }
                        } else {
                            kVar2.t();
                            ((h) jVar).f4544b.getClass();
                        }
                    } else {
                        while (!kVar.f4566d) {
                            kVar.b();
                            if (!kVar.f4570h) {
                                break;
                            } else {
                                kVar.a();
                            }
                        }
                        if (kVar.f4567e != 0) {
                            throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(kVar.f4567e));
                        }
                    }
                }
                throw new IOException("closed");
            }
            kVar.a();
        }
    }

    public boolean f(String str) {
        if (str == null) {
            throw new NullPointerException("text == null");
        }
        o oVarA = o.f17068h.a(str);
        synchronized (this) {
            if (!this.f4560r && !this.f4557o) {
                long j16 = this.f4556n;
                byte[] bArr = oVarA.f17071f;
                if (bArr.length + j16 <= 16777216) {
                    this.f4556n = j16 + bArr.length;
                    this.f4555m.add(new e(1, oVarA));
                    ScheduledExecutorService scheduledExecutorService = this.f4552j;
                    if (scheduledExecutorService != null) {
                        ((ScheduledThreadPoolExecutor) scheduledExecutorService).execute(this.f4549g);
                    }
                    return true;
                }
                b(1001, null);
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    public boolean g() throws IOException {
        g gVar;
        String strA;
        synchronized (this) {
            if (this.f4560r) {
                return false;
            }
            m mVar = this.f4551i;
            o oVar = (o) this.f4554l.poll();
            e eVar = 0;
            gVar = null;
            g gVar2 = null;
            if (oVar == null) {
                Object objPoll = this.f4555m.poll();
                if (objPoll instanceof d) {
                    if (this.f4559q != -1) {
                        g gVar3 = this.f4553k;
                        this.f4553k = null;
                        ((ScheduledThreadPoolExecutor) this.f4552j).shutdown();
                        gVar2 = gVar3;
                    } else {
                        this.f4558p = ((ScheduledThreadPoolExecutor) this.f4552j).schedule(new c(this), ((d) objPoll).f4535c, TimeUnit.MILLISECONDS);
                    }
                } else if (objPoll == null) {
                    return false;
                }
                gVar = gVar2;
                eVar = objPoll;
            } else {
                gVar = null;
            }
            try {
                if (oVar != null) {
                    mVar.a(10, oVar);
                } else if (eVar instanceof e) {
                    o oVar2 = eVar.f4537b;
                    int i16 = eVar.f4536a;
                    long jL = oVar2.l();
                    if (mVar.f4587h) {
                        throw new IllegalStateException("Another message writer is active. Did you call close()?");
                    }
                    mVar.f4587h = true;
                    l lVar = mVar.f4586g;
                    lVar.f4575d = i16;
                    lVar.f4576e = jL;
                    lVar.f4577f = true;
                    lVar.f4578g = false;
                    bm5.l lVarA = v.a(lVar);
                    z zVar = (z) lVarA;
                    if (!(!zVar.f17096e)) {
                        throw new IllegalStateException("closed".toString());
                    }
                    zVar.f17095d.A(oVar2);
                    zVar.D0();
                    ((z) lVarA).close();
                    synchronized (this) {
                        this.f4556n -= oVar2.l();
                    }
                } else {
                    if (!(eVar instanceof d)) {
                        throw new AssertionError();
                    }
                    d dVar = (d) eVar;
                    int i17 = dVar.f4533a;
                    o oVar3 = dVar.f4534b;
                    mVar.getClass();
                    o oVarT = o.f17067g;
                    if (i17 != 0 || oVar3 != null) {
                        if (i17 != 0 && (strA = i.a(i17)) != null) {
                            throw new IllegalArgumentException(strA);
                        }
                        bm5.k kVar = new bm5.k();
                        kVar.N(i17);
                        if (oVar3 != null) {
                            kVar.A(oVar3);
                        }
                        oVarT = kVar.t();
                    }
                    try {
                        mVar.a(8, oVarT);
                        if (gVar != null) {
                            j6.a aVar = (j6.a) this.f4544b;
                            aVar.f277416f.post(new a$$h(aVar));
                        }
                    } finally {
                        mVar.f4584e = true;
                    }
                }
                return true;
            } finally {
                ql5.e.c(gVar);
            }
        }
    }
}
