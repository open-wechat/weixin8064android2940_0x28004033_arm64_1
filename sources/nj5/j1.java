package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class j1 extends uj5.v implements uj5.i0 {

    /* renamed from: n */
    public static final j1 f312118n;

    /* renamed from: o */
    public static final uj5.j0 f312119o = new g1();

    /* renamed from: d */
    public final uj5.g f312120d;

    /* renamed from: e */
    public int f312121e;

    /* renamed from: f */
    public i1 f312122f;

    /* renamed from: g */
    public l1 f312123g;

    /* renamed from: h */
    public int f312124h;

    /* renamed from: i */
    public byte f312125i;

    /* renamed from: m */
    public int f312126m;

    static {
        j1 j1Var = new j1(true);
        f312118n = j1Var;
        j1Var.f312122f = i1.INV;
        j1Var.f312123g = l1.f312154z;
        j1Var.f312124h = 0;
    }

    public j1(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312125i = (byte) -1;
        this.f312126m = -1;
        this.f312120d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312121e & 1) == 1) {
            jVar.l(1, this.f312122f.f312095d);
        }
        if ((this.f312121e & 2) == 2) {
            jVar.o(2, this.f312123g);
        }
        if ((this.f312121e & 4) == 4) {
            jVar.m(3, this.f312124h);
        }
        jVar.r(this.f312120d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312126m;
        if (i16 != -1) {
            return i16;
        }
        int iA = (this.f312121e & 1) == 1 ? 0 + uj5.j.a(1, this.f312122f.f312095d) : 0;
        if ((this.f312121e & 2) == 2) {
            iA += uj5.j.d(2, this.f312123g);
        }
        if ((this.f312121e & 4) == 4) {
            iA += uj5.j.b(3, this.f312124h);
        }
        int size = iA + this.f312120d.size();
        this.f312126m = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312125i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!((this.f312121e & 2) == 2) || this.f312123g.isInitialized()) {
            this.f312125i = (byte) 1;
            return true;
        }
        this.f312125i = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new h1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        h1 h1Var = new h1();
        h1Var.d(this);
        return h1Var;
    }

    public j1(boolean z16) {
        this.f312125i = (byte) -1;
        this.f312126m = -1;
        this.f312120d = uj5.g.f373453d;
    }

    public j1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312125i = (byte) -1;
        this.f312126m = -1;
        i1 i1Var = i1.INV;
        this.f312122f = i1Var;
        this.f312123g = l1.f312154z;
        boolean z16 = false;
        this.f312124h = 0;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            k1 k1VarM = null;
                            i1 i1Var2 = null;
                            if (iN == 8) {
                                int iK = hVar.k();
                                if (iK == 0) {
                                    i1Var2 = i1.IN;
                                } else if (iK == 1) {
                                    i1Var2 = i1.OUT;
                                } else if (iK == 2) {
                                    i1Var2 = i1Var;
                                } else if (iK == 3) {
                                    i1Var2 = i1.STAR;
                                }
                                if (i1Var2 == null) {
                                    jVarJ.v(iN);
                                    jVarJ.v(iK);
                                } else {
                                    this.f312121e |= 1;
                                    this.f312122f = i1Var2;
                                }
                            } else if (iN == 18) {
                                if ((this.f312121e & 2) == 2) {
                                    l1 l1Var = this.f312123g;
                                    l1Var.getClass();
                                    k1VarM = l1.m(l1Var);
                                }
                                l1 l1Var2 = (l1) hVar.g(l1.A, lVar);
                                this.f312123g = l1Var2;
                                if (k1VarM != null) {
                                    k1VarM.b(l1Var2);
                                    this.f312123g = k1VarM.d();
                                }
                                this.f312121e |= 2;
                            } else if (iN != 24) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                this.f312121e |= 4;
                                this.f312124h = hVar.k();
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        uj5.z zVar = new uj5.z(e16.getMessage());
                        zVar.f373541d = this;
                        throw zVar;
                    }
                } catch (uj5.z e17) {
                    e17.f373541d = this;
                    throw e17;
                }
            } catch (Throwable th6) {
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312120d = fVarM.c();
                    throw th7;
                }
                this.f312120d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312120d = fVarM.c();
            throw th8;
        }
        this.f312120d = fVarM.c();
    }
}
