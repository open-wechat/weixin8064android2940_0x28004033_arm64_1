package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class r0 extends uj5.s {

    /* renamed from: p */
    public static final r0 f312284p;

    /* renamed from: q */
    public static final uj5.j0 f312285q = new p0();

    /* renamed from: e */
    public final uj5.g f312286e;

    /* renamed from: f */
    public int f312287f;

    /* renamed from: g */
    public e1 f312288g;

    /* renamed from: h */
    public b1 f312289h;

    /* renamed from: i */
    public o0 f312290i;

    /* renamed from: m */
    public List f312291m;

    /* renamed from: n */
    public byte f312292n;

    /* renamed from: o */
    public int f312293o;

    static {
        r0 r0Var = new r0(true);
        f312284p = r0Var;
        r0Var.f312288g = e1.f311985h;
        r0Var.f312289h = b1.f311937h;
        r0Var.f312290i = o0.f312233q;
        r0Var.f312291m = Collections.emptyList();
    }

    public r0(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312292n = (byte) -1;
        this.f312293o = -1;
        this.f312286e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312287f & 1) == 1) {
            jVar.o(1, this.f312288g);
        }
        if ((this.f312287f & 2) == 2) {
            jVar.o(2, this.f312289h);
        }
        if ((this.f312287f & 4) == 4) {
            jVar.o(3, this.f312290i);
        }
        for (int i16 = 0; i16 < this.f312291m.size(); i16++) {
            jVar.o(4, (uj5.h0) this.f312291m.get(i16));
        }
        rVarI.a(200, jVar);
        jVar.r(this.f312286e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312284p;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312293o;
        if (i16 != -1) {
            return i16;
        }
        int iD = (this.f312287f & 1) == 1 ? uj5.j.d(1, this.f312288g) + 0 : 0;
        if ((this.f312287f & 2) == 2) {
            iD += uj5.j.d(2, this.f312289h);
        }
        if ((this.f312287f & 4) == 4) {
            iD += uj5.j.d(3, this.f312290i);
        }
        for (int i17 = 0; i17 < this.f312291m.size(); i17++) {
            iD += uj5.j.d(4, (uj5.h0) this.f312291m.get(i17));
        }
        int iE = iD + e() + this.f312286e.size();
        this.f312293o = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312292n;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (((this.f312287f & 2) == 2) && !this.f312289h.isInitialized()) {
            this.f312292n = (byte) 0;
            return false;
        }
        if (((this.f312287f & 4) == 4) && !this.f312290i.isInitialized()) {
            this.f312292n = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312291m.size(); i16++) {
            if (!((o) this.f312291m.get(i16)).isInitialized()) {
                this.f312292n = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f312292n = (byte) 1;
            return true;
        }
        this.f312292n = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new q0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        q0 q0Var = new q0();
        q0Var.e(this);
        return q0Var;
    }

    public r0(boolean z16) {
        this.f312292n = (byte) -1;
        this.f312293o = -1;
        this.f312286e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    public r0(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312292n = (byte) -1;
        this.f312293o = -1;
        this.f312288g = e1.f311985h;
        this.f312289h = b1.f311937h;
        this.f312290i = o0.f312233q;
        this.f312291m = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        n0 n0Var = null;
                        d1 d1Var = null;
                        w0 w0Var = null;
                        if (iN == 10) {
                            if ((this.f312287f & 1) == 1) {
                                e1 e1Var = this.f312288g;
                                e1Var.getClass();
                                d1Var = new d1();
                                d1Var.d(e1Var);
                            }
                            e1 e1Var2 = (e1) hVar.g(e1.f311986i, lVar);
                            this.f312288g = e1Var2;
                            if (d1Var != null) {
                                d1Var.d(e1Var2);
                                this.f312288g = d1Var.c();
                            }
                            this.f312287f |= 1;
                        } else if (iN == 18) {
                            if ((this.f312287f & 2) == 2) {
                                b1 b1Var = this.f312289h;
                                b1Var.getClass();
                                w0Var = new w0();
                                w0Var.d(b1Var);
                            }
                            b1 b1Var2 = (b1) hVar.g(b1.f311938i, lVar);
                            this.f312289h = b1Var2;
                            if (w0Var != null) {
                                w0Var.d(b1Var2);
                                this.f312289h = w0Var.c();
                            }
                            this.f312287f |= 2;
                        } else if (iN == 26) {
                            if ((this.f312287f & 4) == 4) {
                                o0 o0Var = this.f312290i;
                                o0Var.getClass();
                                n0Var = new n0();
                                n0Var.e(o0Var);
                            }
                            o0 o0Var2 = (o0) hVar.g(o0.f312234r, lVar);
                            this.f312290i = o0Var2;
                            if (n0Var != null) {
                                n0Var.e(o0Var2);
                                this.f312290i = n0Var.d();
                            }
                            this.f312287f |= 4;
                        } else if (iN != 34) {
                            if (!j(hVar, jVarJ, lVar, iN)) {
                            }
                        } else {
                            int i16 = (c16 == true ? 1 : 0) & 8;
                            c16 = c16;
                            if (i16 != 8) {
                                this.f312291m = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | '\b';
                            }
                            this.f312291m.add(hVar.g(o.R, lVar));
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
                if (((c16 == true ? 1 : 0) & 8) == 8) {
                    this.f312291m = Collections.unmodifiableList(this.f312291m);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312286e = fVarM.c();
                    throw th7;
                }
                this.f312286e = fVarM.c();
                h();
                throw th6;
            }
        }
        if (((c16 == true ? 1 : 0) & 8) == 8) {
            this.f312291m = Collections.unmodifiableList(this.f312291m);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312286e = fVarM.c();
            throw th8;
        }
        this.f312286e = fVarM.c();
        h();
    }
}
