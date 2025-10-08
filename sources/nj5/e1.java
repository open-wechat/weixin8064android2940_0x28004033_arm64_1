package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class e1 extends uj5.v implements uj5.i0 {

    /* renamed from: h */
    public static final e1 f311985h;

    /* renamed from: i */
    public static final uj5.j0 f311986i = new c1();

    /* renamed from: d */
    public final uj5.g f311987d;

    /* renamed from: e */
    public uj5.c0 f311988e;

    /* renamed from: f */
    public byte f311989f;

    /* renamed from: g */
    public int f311990g;

    static {
        e1 e1Var = new e1(true);
        f311985h = e1Var;
        e1Var.f311988e = uj5.b0.f373440e;
    }

    public e1(uj5.p pVar, a aVar) {
        super(pVar);
        this.f311989f = (byte) -1;
        this.f311990g = -1;
        this.f311987d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f311988e.size(); i16++) {
            uj5.g gVarF = this.f311988e.f(i16);
            jVar.x(1, 2);
            jVar.v(gVarF.size());
            jVar.r(gVarF);
        }
        jVar.r(this.f311987d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f311990g;
        if (i16 != -1) {
            return i16;
        }
        int iF = 0;
        for (int i17 = 0; i17 < this.f311988e.size(); i17++) {
            uj5.g gVarF = this.f311988e.f(i17);
            iF += uj5.j.f(gVarF.size()) + gVarF.size();
        }
        int size = 0 + iF + (this.f311988e.size() * 1) + this.f311987d.size();
        this.f311990g = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f311989f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f311989f = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new d1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        d1 d1Var = new d1();
        d1Var.d(this);
        return d1Var;
    }

    public e1(boolean z16) {
        this.f311989f = (byte) -1;
        this.f311990g = -1;
        this.f311987d = uj5.g.f373453d;
    }

    public e1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f311989f = (byte) -1;
        this.f311990g = -1;
        this.f311988e = uj5.b0.f373440e;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            if (iN != 10) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                uj5.g gVarE = hVar.e();
                                if (!(z17 & true)) {
                                    this.f311988e = new uj5.b0();
                                    z17 |= true;
                                }
                                this.f311988e.t(gVarE);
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
                if (z17 & true) {
                    this.f311988e = this.f311988e.b();
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f311987d = fVarM.c();
                    throw th7;
                }
                this.f311987d = fVarM.c();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f311988e = this.f311988e.b();
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f311987d = fVarM.c();
            throw th8;
        }
        this.f311987d = fVarM.c();
    }
}
