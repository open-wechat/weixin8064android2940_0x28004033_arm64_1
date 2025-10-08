package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o0 extends uj5.s {

    /* renamed from: q */
    public static final o0 f312233q;

    /* renamed from: r */
    public static final uj5.j0 f312234r = new m0();

    /* renamed from: e */
    public final uj5.g f312235e;

    /* renamed from: f */
    public int f312236f;

    /* renamed from: g */
    public List f312237g;

    /* renamed from: h */
    public List f312238h;

    /* renamed from: i */
    public List f312239i;

    /* renamed from: m */
    public v1 f312240m;

    /* renamed from: n */
    public g2 f312241n;

    /* renamed from: o */
    public byte f312242o;

    /* renamed from: p */
    public int f312243p;

    static {
        o0 o0Var = new o0(true);
        f312233q = o0Var;
        o0Var.f312237g = Collections.emptyList();
        o0Var.f312238h = Collections.emptyList();
        o0Var.f312239i = Collections.emptyList();
        o0Var.f312240m = v1.f312357m;
        o0Var.f312241n = g2.f312038h;
    }

    public o0(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312242o = (byte) -1;
        this.f312243p = -1;
        this.f312235e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        for (int i16 = 0; i16 < this.f312237g.size(); i16++) {
            jVar.o(3, (uj5.h0) this.f312237g.get(i16));
        }
        for (int i17 = 0; i17 < this.f312238h.size(); i17++) {
            jVar.o(4, (uj5.h0) this.f312238h.get(i17));
        }
        for (int i18 = 0; i18 < this.f312239i.size(); i18++) {
            jVar.o(5, (uj5.h0) this.f312239i.get(i18));
        }
        if ((this.f312236f & 1) == 1) {
            jVar.o(30, this.f312240m);
        }
        if ((this.f312236f & 2) == 2) {
            jVar.o(32, this.f312241n);
        }
        rVarI.a(200, jVar);
        jVar.r(this.f312235e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312233q;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312243p;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int i17 = 0; i17 < this.f312237g.size(); i17++) {
            iD += uj5.j.d(3, (uj5.h0) this.f312237g.get(i17));
        }
        for (int i18 = 0; i18 < this.f312238h.size(); i18++) {
            iD += uj5.j.d(4, (uj5.h0) this.f312238h.get(i18));
        }
        for (int i19 = 0; i19 < this.f312239i.size(); i19++) {
            iD += uj5.j.d(5, (uj5.h0) this.f312239i.get(i19));
        }
        if ((this.f312236f & 1) == 1) {
            iD += uj5.j.d(30, this.f312240m);
        }
        if ((this.f312236f & 2) == 2) {
            iD += uj5.j.d(32, this.f312241n);
        }
        int iE = iD + e() + this.f312235e.size();
        this.f312243p = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312242o;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312237g.size(); i16++) {
            if (!((j0) this.f312237g.get(i16)).isInitialized()) {
                this.f312242o = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f312238h.size(); i17++) {
            if (!((u0) this.f312238h.get(i17)).isInitialized()) {
                this.f312242o = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f312239i.size(); i18++) {
            if (!((o1) this.f312239i.get(i18)).isInitialized()) {
                this.f312242o = (byte) 0;
                return false;
            }
        }
        if (((this.f312236f & 1) == 1) && !this.f312240m.isInitialized()) {
            this.f312242o = (byte) 0;
            return false;
        }
        if (d()) {
            this.f312242o = (byte) 1;
            return true;
        }
        this.f312242o = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new n0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        n0 n0Var = new n0();
        n0Var.e(this);
        return n0Var;
    }

    public o0(boolean z16) {
        this.f312242o = (byte) -1;
        this.f312243p = -1;
        this.f312235e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public o0(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312242o = (byte) -1;
        this.f312243p = -1;
        this.f312237g = Collections.emptyList();
        this.f312238h = Collections.emptyList();
        this.f312239i = Collections.emptyList();
        this.f312240m = v1.f312357m;
        this.f312241n = g2.f312038h;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 26) {
                            int i16 = (c16 == true ? 1 : 0) & 1;
                            c16 = c16;
                            if (i16 != 1) {
                                this.f312237g = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 1;
                            }
                            this.f312237g.add(hVar.g(j0.B, lVar));
                        } else if (iN == 34) {
                            int i17 = (c16 == true ? 1 : 0) & 2;
                            c16 = c16;
                            if (i17 != 2) {
                                this.f312238h = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 2;
                            }
                            this.f312238h.add(hVar.g(u0.B, lVar));
                        } else if (iN != 42) {
                            f2 f2Var = null;
                            u1 u1VarD = null;
                            if (iN == 242) {
                                if ((this.f312236f & 1) == 1) {
                                    v1 v1Var = this.f312240m;
                                    v1Var.getClass();
                                    u1VarD = v1.d(v1Var);
                                }
                                v1 v1Var2 = (v1) hVar.g(v1.f312358n, lVar);
                                this.f312240m = v1Var2;
                                if (u1VarD != null) {
                                    u1VarD.d(v1Var2);
                                    this.f312240m = u1VarD.c();
                                }
                                this.f312236f |= 1;
                            } else if (iN != 258) {
                                if (!j(hVar, jVarJ, lVar, iN)) {
                                }
                            } else {
                                if ((this.f312236f & 2) == 2) {
                                    g2 g2Var = this.f312241n;
                                    g2Var.getClass();
                                    f2Var = new f2();
                                    f2Var.d(g2Var);
                                }
                                g2 g2Var2 = (g2) hVar.g(g2.f312039i, lVar);
                                this.f312241n = g2Var2;
                                if (f2Var != null) {
                                    f2Var.d(g2Var2);
                                    this.f312241n = f2Var.c();
                                }
                                this.f312236f |= 2;
                            }
                        } else {
                            int i18 = (c16 == true ? 1 : 0) & 4;
                            c16 = c16;
                            if (i18 != 4) {
                                this.f312239i = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 4;
                            }
                            this.f312239i.add(hVar.g(o1.f312245v, lVar));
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
                if (((c16 == true ? 1 : 0) & 1) == 1) {
                    this.f312237g = Collections.unmodifiableList(this.f312237g);
                }
                if (((c16 == true ? 1 : 0) & 2) == 2) {
                    this.f312238h = Collections.unmodifiableList(this.f312238h);
                }
                if (((c16 == true ? 1 : 0) & 4) == 4) {
                    this.f312239i = Collections.unmodifiableList(this.f312239i);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312235e = fVarM.c();
                    throw th7;
                }
                this.f312235e = fVarM.c();
                h();
                throw th6;
            }
        }
        if (((c16 == true ? 1 : 0) & 1) == 1) {
            this.f312237g = Collections.unmodifiableList(this.f312237g);
        }
        if (((c16 == true ? 1 : 0) & 2) == 2) {
            this.f312238h = Collections.unmodifiableList(this.f312238h);
        }
        if (((c16 == true ? 1 : 0) & 4) == 4) {
            this.f312239i = Collections.unmodifiableList(this.f312239i);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312235e = fVarM.c();
            throw th8;
        }
        this.f312235e = fVarM.c();
        h();
    }
}
