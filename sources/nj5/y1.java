package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class y1 extends uj5.s {

    /* renamed from: r */
    public static final y1 f312393r;

    /* renamed from: s */
    public static final uj5.j0 f312394s = new w1();

    /* renamed from: e */
    public final uj5.g f312395e;

    /* renamed from: f */
    public int f312396f;

    /* renamed from: g */
    public int f312397g;

    /* renamed from: h */
    public int f312398h;

    /* renamed from: i */
    public l1 f312399i;

    /* renamed from: m */
    public int f312400m;

    /* renamed from: n */
    public l1 f312401n;

    /* renamed from: o */
    public int f312402o;

    /* renamed from: p */
    public byte f312403p;

    /* renamed from: q */
    public int f312404q;

    static {
        y1 y1Var = new y1(true);
        f312393r = y1Var;
        y1Var.f312397g = 0;
        y1Var.f312398h = 0;
        l1 l1Var = l1.f312154z;
        y1Var.f312399i = l1Var;
        y1Var.f312400m = 0;
        y1Var.f312401n = l1Var;
        y1Var.f312402o = 0;
    }

    public y1(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312403p = (byte) -1;
        this.f312404q = -1;
        this.f312395e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312396f & 1) == 1) {
            jVar.m(1, this.f312397g);
        }
        if ((this.f312396f & 2) == 2) {
            jVar.m(2, this.f312398h);
        }
        if ((this.f312396f & 4) == 4) {
            jVar.o(3, this.f312399i);
        }
        if ((this.f312396f & 16) == 16) {
            jVar.o(4, this.f312401n);
        }
        if ((this.f312396f & 8) == 8) {
            jVar.m(5, this.f312400m);
        }
        if ((this.f312396f & 32) == 32) {
            jVar.m(6, this.f312402o);
        }
        rVarI.a(200, jVar);
        jVar.r(this.f312395e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312393r;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312404q;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312396f & 1) == 1 ? 0 + uj5.j.b(1, this.f312397g) : 0;
        if ((this.f312396f & 2) == 2) {
            iB += uj5.j.b(2, this.f312398h);
        }
        if ((this.f312396f & 4) == 4) {
            iB += uj5.j.d(3, this.f312399i);
        }
        if ((this.f312396f & 16) == 16) {
            iB += uj5.j.d(4, this.f312401n);
        }
        if ((this.f312396f & 8) == 8) {
            iB += uj5.j.b(5, this.f312400m);
        }
        if ((this.f312396f & 32) == 32) {
            iB += uj5.j.b(6, this.f312402o);
        }
        int iE = iB + e() + this.f312395e.size();
        this.f312404q = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312403p;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        int i16 = this.f312396f;
        if (!((i16 & 2) == 2)) {
            this.f312403p = (byte) 0;
            return false;
        }
        if (((i16 & 4) == 4) && !this.f312399i.isInitialized()) {
            this.f312403p = (byte) 0;
            return false;
        }
        if (((this.f312396f & 16) == 16) && !this.f312401n.isInitialized()) {
            this.f312403p = (byte) 0;
            return false;
        }
        if (d()) {
            this.f312403p = (byte) 1;
            return true;
        }
        this.f312403p = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new x1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        x1 x1Var = new x1();
        x1Var.e(this);
        return x1Var;
    }

    public y1(boolean z16) {
        this.f312403p = (byte) -1;
        this.f312404q = -1;
        this.f312395e = uj5.g.f373453d;
    }

    public y1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312403p = (byte) -1;
        this.f312404q = -1;
        boolean z16 = false;
        this.f312397g = 0;
        this.f312398h = 0;
        l1 l1Var = l1.f312154z;
        this.f312399i = l1Var;
        this.f312400m = 0;
        this.f312401n = l1Var;
        this.f312402o = 0;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f312396f |= 1;
                                this.f312397g = hVar.k();
                            } else if (iN != 16) {
                                k1 k1VarM = null;
                                if (iN == 26) {
                                    if ((this.f312396f & 4) == 4) {
                                        l1 l1Var2 = this.f312399i;
                                        l1Var2.getClass();
                                        k1VarM = l1.m(l1Var2);
                                    }
                                    l1 l1Var3 = (l1) hVar.g(l1.A, lVar);
                                    this.f312399i = l1Var3;
                                    if (k1VarM != null) {
                                        k1VarM.b(l1Var3);
                                        this.f312399i = k1VarM.d();
                                    }
                                    this.f312396f |= 4;
                                } else if (iN == 34) {
                                    if ((this.f312396f & 16) == 16) {
                                        l1 l1Var4 = this.f312401n;
                                        l1Var4.getClass();
                                        k1VarM = l1.m(l1Var4);
                                    }
                                    l1 l1Var5 = (l1) hVar.g(l1.A, lVar);
                                    this.f312401n = l1Var5;
                                    if (k1VarM != null) {
                                        k1VarM.b(l1Var5);
                                        this.f312401n = k1VarM.d();
                                    }
                                    this.f312396f |= 16;
                                } else if (iN == 40) {
                                    this.f312396f |= 8;
                                    this.f312400m = hVar.k();
                                } else if (iN != 48) {
                                    if (!j(hVar, jVarJ, lVar, iN)) {
                                    }
                                } else {
                                    this.f312396f |= 32;
                                    this.f312402o = hVar.k();
                                }
                            } else {
                                this.f312396f |= 2;
                                this.f312398h = hVar.k();
                            }
                        }
                        z16 = true;
                    } catch (uj5.z e16) {
                        e16.f373541d = this;
                        throw e16;
                    }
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
                    this.f312395e = fVarM.c();
                    throw th7;
                }
                this.f312395e = fVarM.c();
                h();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312395e = fVarM.c();
            throw th8;
        }
        this.f312395e = fVarM.c();
        h();
    }
}
