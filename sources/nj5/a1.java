package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class a1 extends uj5.v implements uj5.i0 {

    /* renamed from: n, reason: collision with root package name */
    public static final a1 f311919n;

    /* renamed from: o, reason: collision with root package name */
    public static final uj5.j0 f311920o = new x0();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f311921d;

    /* renamed from: e, reason: collision with root package name */
    public int f311922e;

    /* renamed from: f, reason: collision with root package name */
    public int f311923f;

    /* renamed from: g, reason: collision with root package name */
    public int f311924g;

    /* renamed from: h, reason: collision with root package name */
    public z0 f311925h;

    /* renamed from: i, reason: collision with root package name */
    public byte f311926i;

    /* renamed from: m, reason: collision with root package name */
    public int f311927m;

    static {
        a1 a1Var = new a1(true);
        f311919n = a1Var;
        a1Var.f311923f = -1;
        a1Var.f311924g = 0;
        a1Var.f311925h = z0.PACKAGE;
    }

    public a1(uj5.p pVar, a aVar) {
        super(pVar);
        this.f311926i = (byte) -1;
        this.f311927m = -1;
        this.f311921d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f311922e & 1) == 1) {
            jVar.m(1, this.f311923f);
        }
        if ((this.f311922e & 2) == 2) {
            jVar.m(2, this.f311924g);
        }
        if ((this.f311922e & 4) == 4) {
            jVar.l(3, this.f311925h.f312419d);
        }
        jVar.r(this.f311921d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f311927m;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f311922e & 1) == 1 ? 0 + uj5.j.b(1, this.f311923f) : 0;
        if ((this.f311922e & 2) == 2) {
            iB += uj5.j.b(2, this.f311924g);
        }
        if ((this.f311922e & 4) == 4) {
            iB += uj5.j.a(3, this.f311925h.f312419d);
        }
        int size = iB + this.f311921d.size();
        this.f311927m = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f311926i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if ((this.f311922e & 2) == 2) {
            this.f311926i = (byte) 1;
            return true;
        }
        this.f311926i = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new y0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        y0 y0Var = new y0();
        y0Var.d(this);
        return y0Var;
    }

    public a1(boolean z16) {
        this.f311926i = (byte) -1;
        this.f311927m = -1;
        this.f311921d = uj5.g.f373453d;
    }

    public a1(uj5.h hVar, uj5.l lVar, a aVar) {
        z0 z0Var;
        this.f311926i = (byte) -1;
        this.f311927m = -1;
        this.f311923f = -1;
        boolean z16 = false;
        this.f311924g = 0;
        z0 z0Var2 = z0.PACKAGE;
        this.f311925h = z0Var2;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f311922e |= 1;
                            this.f311923f = hVar.k();
                        } else if (iN == 16) {
                            this.f311922e |= 2;
                            this.f311924g = hVar.k();
                        } else if (iN != 24) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            int iK = hVar.k();
                            if (iK == 0) {
                                z0Var = z0.CLASS;
                            } else if (iK != 1) {
                                z0Var = iK != 2 ? null : z0.LOCAL;
                            } else {
                                z0Var = z0Var2;
                            }
                            if (z0Var == null) {
                                jVarJ.v(iN);
                                jVarJ.v(iK);
                            } else {
                                this.f311922e |= 4;
                                this.f311925h = z0Var;
                            }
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
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f311921d = fVarM.c();
                    throw th7;
                }
                this.f311921d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f311921d = fVarM.c();
            throw th8;
        }
        this.f311921d = fVarM.c();
    }
}
