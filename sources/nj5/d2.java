package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class d2 extends uj5.v implements uj5.i0 {

    /* renamed from: q, reason: collision with root package name */
    public static final d2 f311965q;

    /* renamed from: r, reason: collision with root package name */
    public static final uj5.j0 f311966r = new z1();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f311967d;

    /* renamed from: e, reason: collision with root package name */
    public int f311968e;

    /* renamed from: f, reason: collision with root package name */
    public int f311969f;

    /* renamed from: g, reason: collision with root package name */
    public int f311970g;

    /* renamed from: h, reason: collision with root package name */
    public b2 f311971h;

    /* renamed from: i, reason: collision with root package name */
    public int f311972i;

    /* renamed from: m, reason: collision with root package name */
    public int f311973m;

    /* renamed from: n, reason: collision with root package name */
    public c2 f311974n;

    /* renamed from: o, reason: collision with root package name */
    public byte f311975o;

    /* renamed from: p, reason: collision with root package name */
    public int f311976p;

    static {
        d2 d2Var = new d2(true);
        f311965q = d2Var;
        d2Var.f311969f = 0;
        d2Var.f311970g = 0;
        d2Var.f311971h = b2.ERROR;
        d2Var.f311972i = 0;
        d2Var.f311973m = 0;
        d2Var.f311974n = c2.LANGUAGE_VERSION;
    }

    public d2(uj5.p pVar, a aVar) {
        super(pVar);
        this.f311975o = (byte) -1;
        this.f311976p = -1;
        this.f311967d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f311968e & 1) == 1) {
            jVar.m(1, this.f311969f);
        }
        if ((this.f311968e & 2) == 2) {
            jVar.m(2, this.f311970g);
        }
        if ((this.f311968e & 4) == 4) {
            jVar.l(3, this.f311971h.f311947d);
        }
        if ((this.f311968e & 8) == 8) {
            jVar.m(4, this.f311972i);
        }
        if ((this.f311968e & 16) == 16) {
            jVar.m(5, this.f311973m);
        }
        if ((this.f311968e & 32) == 32) {
            jVar.l(6, this.f311974n.f311959d);
        }
        jVar.r(this.f311967d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f311976p;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f311968e & 1) == 1 ? 0 + uj5.j.b(1, this.f311969f) : 0;
        if ((this.f311968e & 2) == 2) {
            iB += uj5.j.b(2, this.f311970g);
        }
        if ((this.f311968e & 4) == 4) {
            iB += uj5.j.a(3, this.f311971h.f311947d);
        }
        if ((this.f311968e & 8) == 8) {
            iB += uj5.j.b(4, this.f311972i);
        }
        if ((this.f311968e & 16) == 16) {
            iB += uj5.j.b(5, this.f311973m);
        }
        if ((this.f311968e & 32) == 32) {
            iB += uj5.j.a(6, this.f311974n.f311959d);
        }
        int size = iB + this.f311967d.size();
        this.f311976p = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f311975o;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f311975o = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new a2();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        a2 a2Var = new a2();
        a2Var.d(this);
        return a2Var;
    }

    public d2(boolean z16) {
        this.f311975o = (byte) -1;
        this.f311976p = -1;
        this.f311967d = uj5.g.f373453d;
    }

    public d2(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f311975o = (byte) -1;
        this.f311976p = -1;
        boolean z16 = false;
        this.f311969f = 0;
        this.f311970g = 0;
        b2 b2Var = b2.ERROR;
        this.f311971h = b2Var;
        this.f311972i = 0;
        this.f311973m = 0;
        c2 c2Var = c2.LANGUAGE_VERSION;
        this.f311974n = c2Var;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f311968e |= 1;
                            this.f311969f = hVar.k();
                        } else if (iN != 16) {
                            c2 c2Var2 = null;
                            b2 b2Var2 = null;
                            if (iN == 24) {
                                int iK = hVar.k();
                                if (iK == 0) {
                                    b2Var2 = b2.WARNING;
                                } else if (iK == 1) {
                                    b2Var2 = b2Var;
                                } else if (iK == 2) {
                                    b2Var2 = b2.HIDDEN;
                                }
                                if (b2Var2 == null) {
                                    jVarJ.v(iN);
                                    jVarJ.v(iK);
                                } else {
                                    this.f311968e |= 4;
                                    this.f311971h = b2Var2;
                                }
                            } else if (iN == 32) {
                                this.f311968e |= 8;
                                this.f311972i = hVar.k();
                            } else if (iN == 40) {
                                this.f311968e |= 16;
                                this.f311973m = hVar.k();
                            } else if (iN != 48) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                int iK2 = hVar.k();
                                if (iK2 == 0) {
                                    c2Var2 = c2Var;
                                } else if (iK2 == 1) {
                                    c2Var2 = c2.COMPILER_VERSION;
                                } else if (iK2 == 2) {
                                    c2Var2 = c2.API_VERSION;
                                }
                                if (c2Var2 == null) {
                                    jVarJ.v(iN);
                                    jVarJ.v(iK2);
                                } else {
                                    this.f311968e |= 32;
                                    this.f311974n = c2Var2;
                                }
                            }
                        } else {
                            this.f311968e |= 2;
                            this.f311970g = hVar.k();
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
                    this.f311967d = fVarM.c();
                    throw th7;
                }
                this.f311967d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f311967d = fVarM.c();
            throw th8;
        }
        this.f311967d = fVarM.c();
    }
}
