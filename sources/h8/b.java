package h8;

import c8.x;
import g8.g;
import g8.k;
import g8.m;
import j9.d0;
import j9.p;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class b implements g8.e, m {

    /* renamed from: n, reason: collision with root package name */
    public static final int f259730n = d0.f("FLV");

    /* renamed from: e, reason: collision with root package name */
    public g f259735e;

    /* renamed from: g, reason: collision with root package name */
    public int f259737g;

    /* renamed from: h, reason: collision with root package name */
    public int f259738h;

    /* renamed from: i, reason: collision with root package name */
    public int f259739i;

    /* renamed from: j, reason: collision with root package name */
    public long f259740j;

    /* renamed from: k, reason: collision with root package name */
    public a f259741k;

    /* renamed from: l, reason: collision with root package name */
    public f f259742l;

    /* renamed from: m, reason: collision with root package name */
    public c f259743m;

    /* renamed from: a, reason: collision with root package name */
    public final p f259731a = new p(4);

    /* renamed from: b, reason: collision with root package name */
    public final p f259732b = new p(9);

    /* renamed from: c, reason: collision with root package name */
    public final p f259733c = new p(11);

    /* renamed from: d, reason: collision with root package name */
    public final p f259734d = new p();

    /* renamed from: f, reason: collision with root package name */
    public int f259736f = 1;

    @Override // g8.e
    public int a(g8.f fVar, k kVar) throws x, InterruptedException, EOFException {
        c cVar;
        f fVar2;
        a aVar;
        while (true) {
            int i16 = this.f259736f;
            boolean z16 = true;
            if (i16 == 1) {
                p pVar = this.f259732b;
                if (((g8.b) fVar).e(pVar.f278621a, 0, 9, true)) {
                    pVar.w(0);
                    pVar.x(4);
                    int iM = pVar.m();
                    boolean z17 = (iM & 4) != 0;
                    boolean z18 = (iM & 1) != 0;
                    if (z17 && this.f259741k == null) {
                        this.f259741k = new a(this.f259735e.k(8, 1));
                    }
                    if (z18 && this.f259742l == null) {
                        this.f259742l = new f(this.f259735e.k(9, 2));
                    }
                    if (this.f259743m == null) {
                        this.f259743m = new c(null);
                    }
                    this.f259735e.i();
                    this.f259735e.n(this);
                    this.f259737g = (pVar.c() - 9) + 4;
                    this.f259736f = 2;
                } else {
                    z16 = false;
                }
                if (!z16) {
                    return -1;
                }
            } else if (i16 == 2) {
                ((g8.b) fVar).f(this.f259737g);
                this.f259737g = 0;
                this.f259736f = 3;
            } else if (i16 == 3) {
                p pVar2 = this.f259733c;
                if (((g8.b) fVar).e(pVar2.f278621a, 0, 11, true)) {
                    pVar2.w(0);
                    this.f259738h = pVar2.m();
                    this.f259739i = pVar2.o();
                    this.f259740j = pVar2.o();
                    this.f259740j = ((pVar2.m() << 24) | this.f259740j) * 1000;
                    pVar2.x(3);
                    this.f259736f = 4;
                } else {
                    z16 = false;
                }
                if (!z16) {
                    return -1;
                }
            } else if (i16 == 4) {
                int i17 = this.f259738h;
                if (i17 == 8 && (aVar = this.f259741k) != null) {
                    p pVarH = h(fVar);
                    long j16 = this.f259740j;
                    aVar.a(pVarH);
                    aVar.b(pVarH, j16);
                } else if (i17 == 9 && (fVar2 = this.f259742l) != null) {
                    p pVarH2 = h(fVar);
                    long j17 = this.f259740j;
                    if (fVar2.a(pVarH2)) {
                        fVar2.b(pVarH2, j17);
                    }
                } else if (i17 != 18 || (cVar = this.f259743m) == null) {
                    ((g8.b) fVar).f(this.f259739i);
                    z16 = false;
                } else {
                    cVar.a(h(fVar), this.f259740j);
                }
                this.f259737g = 4;
                this.f259736f = 2;
                if (z16) {
                    return 0;
                }
            } else {
                continue;
            }
        }
    }

    @Override // g8.m
    public boolean b() {
        return false;
    }

    @Override // g8.m
    public long c(long j16) {
        return 0L;
    }

    @Override // g8.e
    public void d(g gVar) {
        this.f259735e = gVar;
    }

    @Override // g8.e
    public boolean e(g8.f fVar) throws InterruptedException, EOFException {
        p pVar = this.f259731a;
        ((g8.b) fVar).b(pVar.f278621a, 0, 3, false);
        pVar.w(0);
        if (pVar.o() != f259730n) {
            return false;
        }
        g8.b bVar = (g8.b) fVar;
        bVar.b(pVar.f278621a, 0, 2, false);
        pVar.w(0);
        if ((pVar.r() & 250) != 0) {
            return false;
        }
        bVar.b(pVar.f278621a, 0, 4, false);
        pVar.w(0);
        int iC = pVar.c();
        bVar.f236655e = 0;
        bVar.a(iC, false);
        bVar.b(pVar.f278621a, 0, 4, false);
        pVar.w(0);
        return pVar.c() == 0;
    }

    @Override // g8.m
    public long g() {
        return this.f259743m.f259744b;
    }

    public final p h(g8.f fVar) throws InterruptedException, EOFException {
        int i16 = this.f259739i;
        p pVar = this.f259734d;
        if (i16 > pVar.a()) {
            pVar.u(new byte[Math.max(pVar.a() * 2, this.f259739i)], 0);
        } else {
            pVar.w(0);
        }
        pVar.v(this.f259739i);
        ((g8.b) fVar).e(pVar.f278621a, 0, this.f259739i, false);
        return pVar;
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.f259736f = 1;
        this.f259737g = 0;
    }
}
