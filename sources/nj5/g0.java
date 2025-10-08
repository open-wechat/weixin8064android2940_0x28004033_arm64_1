package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class g0 extends uj5.v implements uj5.i0 {

    /* renamed from: r, reason: collision with root package name */
    public static final g0 f312025r;

    /* renamed from: s, reason: collision with root package name */
    public static final uj5.j0 f312026s = new d0();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f312027d;

    /* renamed from: e, reason: collision with root package name */
    public int f312028e;

    /* renamed from: f, reason: collision with root package name */
    public int f312029f;

    /* renamed from: g, reason: collision with root package name */
    public int f312030g;

    /* renamed from: h, reason: collision with root package name */
    public f0 f312031h;

    /* renamed from: i, reason: collision with root package name */
    public l1 f312032i;

    /* renamed from: m, reason: collision with root package name */
    public int f312033m;

    /* renamed from: n, reason: collision with root package name */
    public List f312034n;

    /* renamed from: o, reason: collision with root package name */
    public List f312035o;

    /* renamed from: p, reason: collision with root package name */
    public byte f312036p;

    /* renamed from: q, reason: collision with root package name */
    public int f312037q;

    static {
        g0 g0Var = new g0(true);
        f312025r = g0Var;
        g0Var.f312029f = 0;
        g0Var.f312030g = 0;
        g0Var.f312031h = f0.TRUE;
        g0Var.f312032i = l1.f312154z;
        g0Var.f312033m = 0;
        g0Var.f312034n = Collections.emptyList();
        g0Var.f312035o = Collections.emptyList();
    }

    public g0(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312036p = (byte) -1;
        this.f312037q = -1;
        this.f312027d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312028e & 1) == 1) {
            jVar.m(1, this.f312029f);
        }
        if ((this.f312028e & 2) == 2) {
            jVar.m(2, this.f312030g);
        }
        if ((this.f312028e & 4) == 4) {
            jVar.l(3, this.f312031h.f312007d);
        }
        if ((this.f312028e & 8) == 8) {
            jVar.o(4, this.f312032i);
        }
        if ((this.f312028e & 16) == 16) {
            jVar.m(5, this.f312033m);
        }
        for (int i16 = 0; i16 < this.f312034n.size(); i16++) {
            jVar.o(6, (uj5.h0) this.f312034n.get(i16));
        }
        for (int i17 = 0; i17 < this.f312035o.size(); i17++) {
            jVar.o(7, (uj5.h0) this.f312035o.get(i17));
        }
        jVar.r(this.f312027d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312037q;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312028e & 1) == 1 ? uj5.j.b(1, this.f312029f) + 0 : 0;
        if ((this.f312028e & 2) == 2) {
            iB += uj5.j.b(2, this.f312030g);
        }
        if ((this.f312028e & 4) == 4) {
            iB += uj5.j.a(3, this.f312031h.f312007d);
        }
        if ((this.f312028e & 8) == 8) {
            iB += uj5.j.d(4, this.f312032i);
        }
        if ((this.f312028e & 16) == 16) {
            iB += uj5.j.b(5, this.f312033m);
        }
        for (int i17 = 0; i17 < this.f312034n.size(); i17++) {
            iB += uj5.j.d(6, (uj5.h0) this.f312034n.get(i17));
        }
        for (int i18 = 0; i18 < this.f312035o.size(); i18++) {
            iB += uj5.j.d(7, (uj5.h0) this.f312035o.get(i18));
        }
        int size = iB + this.f312027d.size();
        this.f312037q = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312036p;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (((this.f312028e & 8) == 8) && !this.f312032i.isInitialized()) {
            this.f312036p = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312034n.size(); i16++) {
            if (!((g0) this.f312034n.get(i16)).isInitialized()) {
                this.f312036p = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f312035o.size(); i17++) {
            if (!((g0) this.f312035o.get(i17)).isInitialized()) {
                this.f312036p = (byte) 0;
                return false;
            }
        }
        this.f312036p = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new e0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        e0 e0Var = new e0();
        e0Var.d(this);
        return e0Var;
    }

    public g0(boolean z16) {
        this.f312036p = (byte) -1;
        this.f312037q = -1;
        this.f312027d = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public g0(uj5.h hVar, uj5.l lVar, a aVar) {
        f0 f0Var;
        this.f312036p = (byte) -1;
        this.f312037q = -1;
        boolean z16 = false;
        this.f312029f = 0;
        this.f312030g = 0;
        f0 f0Var2 = f0.TRUE;
        this.f312031h = f0Var2;
        this.f312032i = l1.f312154z;
        this.f312033m = 0;
        this.f312034n = Collections.emptyList();
        this.f312035o = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f312028e |= 1;
                            this.f312029f = hVar.k();
                        } else if (iN != 16) {
                            k1 k1VarM = null;
                            f0 f0Var3 = null;
                            if (iN == 24) {
                                int iK = hVar.k();
                                if (iK != 0) {
                                    if (iK == 1) {
                                        f0Var3 = f0.FALSE;
                                    } else if (iK == 2) {
                                        f0Var3 = f0.NULL;
                                    }
                                    f0Var = f0Var3;
                                } else {
                                    f0Var = f0Var2;
                                }
                                if (f0Var == null) {
                                    jVarJ.v(iN);
                                    jVarJ.v(iK);
                                } else {
                                    this.f312028e |= 4;
                                    this.f312031h = f0Var;
                                }
                            } else if (iN == 34) {
                                if ((this.f312028e & 8) == 8) {
                                    l1 l1Var = this.f312032i;
                                    l1Var.getClass();
                                    k1VarM = l1.m(l1Var);
                                }
                                k1 k1Var = k1VarM;
                                l1 l1Var2 = (l1) hVar.g(l1.A, lVar);
                                this.f312032i = l1Var2;
                                if (k1Var != null) {
                                    k1Var.b(l1Var2);
                                    this.f312032i = k1Var.d();
                                }
                                this.f312028e |= 8;
                            } else if (iN != 40) {
                                uj5.j0 j0Var = f312026s;
                                if (iN == 50) {
                                    int i16 = (c16 == true ? 1 : 0) & 32;
                                    c16 = c16;
                                    if (i16 != 32) {
                                        this.f312034n = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | ' ';
                                    }
                                    this.f312034n.add(hVar.g(j0Var, lVar));
                                } else if (iN != 58) {
                                    if (!hVar.q(iN, jVarJ)) {
                                    }
                                } else {
                                    int i17 = (c16 == true ? 1 : 0) & 64;
                                    c16 = c16;
                                    if (i17 != 64) {
                                        this.f312035o = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | '@';
                                    }
                                    this.f312035o.add(hVar.g(j0Var, lVar));
                                }
                            } else {
                                this.f312028e |= 16;
                                this.f312033m = hVar.k();
                            }
                        } else {
                            this.f312028e |= 2;
                            this.f312030g = hVar.k();
                        }
                    }
                    z16 = true;
                } catch (uj5.z e16) {
                    e16.f373541d = this;
                    throw e16;
                } catch (IOException e17) {
                    uj5.z zVar = new uj5.z(e17.getMessage());
                    zVar.f373541d = this;
                    throw zVar;
                }
            } catch (Throwable th6) {
                if (((c16 == true ? 1 : 0) & 32) == 32) {
                    this.f312034n = Collections.unmodifiableList(this.f312034n);
                }
                if (((c16 == true ? 1 : 0) & 64) == 64) {
                    this.f312035o = Collections.unmodifiableList(this.f312035o);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312027d = fVarM.c();
                    throw th7;
                }
                this.f312027d = fVarM.c();
                throw th6;
            }
        }
        if (((c16 == true ? 1 : 0) & 32) == 32) {
            this.f312034n = Collections.unmodifiableList(this.f312034n);
        }
        if (((c16 == true ? 1 : 0) & 64) == 64) {
            this.f312035o = Collections.unmodifiableList(this.f312035o);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312027d = fVarM.c();
            throw th8;
        }
        this.f312027d = fVarM.c();
    }
}
