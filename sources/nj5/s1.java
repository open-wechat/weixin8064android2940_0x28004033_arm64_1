package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class s1 extends uj5.s {

    /* renamed from: s, reason: collision with root package name */
    public static final s1 f312299s;

    /* renamed from: t, reason: collision with root package name */
    public static final uj5.j0 f312300t = new p1();

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f312301e;

    /* renamed from: f, reason: collision with root package name */
    public int f312302f;

    /* renamed from: g, reason: collision with root package name */
    public int f312303g;

    /* renamed from: h, reason: collision with root package name */
    public int f312304h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f312305i;

    /* renamed from: m, reason: collision with root package name */
    public r1 f312306m;

    /* renamed from: n, reason: collision with root package name */
    public List f312307n;

    /* renamed from: o, reason: collision with root package name */
    public List f312308o;

    /* renamed from: p, reason: collision with root package name */
    public int f312309p;

    /* renamed from: q, reason: collision with root package name */
    public byte f312310q;

    /* renamed from: r, reason: collision with root package name */
    public int f312311r;

    static {
        s1 s1Var = new s1(true);
        f312299s = s1Var;
        s1Var.f312303g = 0;
        s1Var.f312304h = 0;
        s1Var.f312305i = false;
        s1Var.f312306m = r1.INV;
        s1Var.f312307n = Collections.emptyList();
        s1Var.f312308o = Collections.emptyList();
    }

    public s1(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312309p = -1;
        this.f312310q = (byte) -1;
        this.f312311r = -1;
        this.f312301e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312302f & 1) == 1) {
            jVar.m(1, this.f312303g);
        }
        if ((this.f312302f & 2) == 2) {
            jVar.m(2, this.f312304h);
        }
        if ((this.f312302f & 4) == 4) {
            boolean z16 = this.f312305i;
            jVar.x(3, 0);
            jVar.q(z16 ? 1 : 0);
        }
        if ((this.f312302f & 8) == 8) {
            jVar.l(4, this.f312306m.f312298d);
        }
        for (int i16 = 0; i16 < this.f312307n.size(); i16++) {
            jVar.o(5, (uj5.h0) this.f312307n.get(i16));
        }
        if (this.f312308o.size() > 0) {
            jVar.v(50);
            jVar.v(this.f312309p);
        }
        for (int i17 = 0; i17 < this.f312308o.size(); i17++) {
            jVar.n(((Integer) this.f312308o.get(i17)).intValue());
        }
        rVarI.a(1000, jVar);
        jVar.r(this.f312301e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312299s;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312311r;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312302f & 1) == 1 ? uj5.j.b(1, this.f312303g) + 0 : 0;
        if ((this.f312302f & 2) == 2) {
            iB += uj5.j.b(2, this.f312304h);
        }
        if ((this.f312302f & 4) == 4) {
            iB += uj5.j.h(3) + 1;
        }
        if ((this.f312302f & 8) == 8) {
            iB += uj5.j.a(4, this.f312306m.f312298d);
        }
        for (int i17 = 0; i17 < this.f312307n.size(); i17++) {
            iB += uj5.j.d(5, (uj5.h0) this.f312307n.get(i17));
        }
        int iC = 0;
        for (int i18 = 0; i18 < this.f312308o.size(); i18++) {
            iC += uj5.j.c(((Integer) this.f312308o.get(i18)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f312308o.isEmpty()) {
            iC2 = iC2 + 1 + uj5.j.c(iC);
        }
        this.f312309p = iC;
        int iE = iC2 + e() + this.f312301e.size();
        this.f312311r = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312310q;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        int i16 = this.f312302f;
        if (!((i16 & 1) == 1)) {
            this.f312310q = (byte) 0;
            return false;
        }
        if (!((i16 & 2) == 2)) {
            this.f312310q = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < this.f312307n.size(); i17++) {
            if (!((l1) this.f312307n.get(i17)).isInitialized()) {
                this.f312310q = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f312310q = (byte) 1;
            return true;
        }
        this.f312310q = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new q1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        q1 q1Var = new q1();
        q1Var.e(this);
        return q1Var;
    }

    public s1(boolean z16) {
        this.f312309p = -1;
        this.f312310q = (byte) -1;
        this.f312311r = -1;
        this.f312301e = uj5.g.f373453d;
    }

    public s1(uj5.h hVar, uj5.l lVar, a aVar) {
        r1 r1Var;
        this.f312309p = -1;
        this.f312310q = (byte) -1;
        this.f312311r = -1;
        this.f312303g = 0;
        this.f312304h = 0;
        this.f312305i = false;
        r1 r1Var2 = r1.INV;
        this.f312306m = r1Var2;
        this.f312307n = Collections.emptyList();
        this.f312308o = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f312302f |= 1;
                                this.f312303g = hVar.k();
                            } else if (iN == 16) {
                                this.f312302f |= 2;
                                this.f312304h = hVar.k();
                            } else if (iN == 24) {
                                this.f312302f |= 4;
                                this.f312305i = hVar.l() != 0;
                            } else if (iN == 32) {
                                int iK = hVar.k();
                                if (iK == 0) {
                                    r1Var = r1.IN;
                                } else if (iK != 1) {
                                    r1Var = iK != 2 ? null : r1Var2;
                                } else {
                                    r1Var = r1.OUT;
                                }
                                if (r1Var == null) {
                                    jVarJ.v(iN);
                                    jVarJ.v(iK);
                                } else {
                                    this.f312302f |= 8;
                                    this.f312306m = r1Var;
                                }
                            } else if (iN == 42) {
                                if ((i16 & 16) != 16) {
                                    this.f312307n = new ArrayList();
                                    i16 |= 16;
                                }
                                this.f312307n.add(hVar.g(l1.A, lVar));
                            } else if (iN == 48) {
                                if ((i16 & 32) != 32) {
                                    this.f312308o = new ArrayList();
                                    i16 |= 32;
                                }
                                this.f312308o.add(Integer.valueOf(hVar.k()));
                            } else if (iN != 50) {
                                if (!j(hVar, jVarJ, lVar, iN)) {
                                }
                            } else {
                                int iD = hVar.d(hVar.k());
                                if ((i16 & 32) != 32 && hVar.b() > 0) {
                                    this.f312308o = new ArrayList();
                                    i16 |= 32;
                                }
                                while (hVar.b() > 0) {
                                    this.f312308o.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD);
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
                if ((i16 & 16) == 16) {
                    this.f312307n = Collections.unmodifiableList(this.f312307n);
                }
                if ((i16 & 32) == 32) {
                    this.f312308o = Collections.unmodifiableList(this.f312308o);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312301e = fVarM.c();
                    throw th7;
                }
                this.f312301e = fVarM.c();
                h();
                throw th6;
            }
        }
        if ((i16 & 16) == 16) {
            this.f312307n = Collections.unmodifiableList(this.f312307n);
        }
        if ((i16 & 32) == 32) {
            this.f312308o = Collections.unmodifiableList(this.f312308o);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312301e = fVarM.c();
            throw th8;
        }
        this.f312301e = fVarM.c();
        h();
    }
}
