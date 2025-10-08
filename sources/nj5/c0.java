package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class c0 extends uj5.s {

    /* renamed from: m, reason: collision with root package name */
    public static final c0 f311948m;

    /* renamed from: n, reason: collision with root package name */
    public static final uj5.j0 f311949n = new a0();

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f311950e;

    /* renamed from: f, reason: collision with root package name */
    public int f311951f;

    /* renamed from: g, reason: collision with root package name */
    public int f311952g;

    /* renamed from: h, reason: collision with root package name */
    public byte f311953h;

    /* renamed from: i, reason: collision with root package name */
    public int f311954i;

    static {
        c0 c0Var = new c0(true);
        f311948m = c0Var;
        c0Var.f311952g = 0;
    }

    public c0(uj5.q qVar, a aVar) {
        super(qVar);
        this.f311953h = (byte) -1;
        this.f311954i = -1;
        this.f311950e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f311951f & 1) == 1) {
            jVar.m(1, this.f311952g);
        }
        rVarI.a(200, jVar);
        jVar.r(this.f311950e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f311948m;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f311954i;
        if (i16 != -1) {
            return i16;
        }
        int iB = ((this.f311951f & 1) == 1 ? 0 + uj5.j.b(1, this.f311952g) : 0) + e() + this.f311950e.size();
        this.f311954i = iB;
        return iB;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f311953h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (d()) {
            this.f311953h = (byte) 1;
            return true;
        }
        this.f311953h = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new b0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        b0 b0Var = new b0();
        b0Var.d(this);
        return b0Var;
    }

    public c0(boolean z16) {
        this.f311953h = (byte) -1;
        this.f311954i = -1;
        this.f311950e = uj5.g.f373453d;
    }

    public c0(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f311953h = (byte) -1;
        this.f311954i = -1;
        boolean z16 = false;
        this.f311952g = 0;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN != 8) {
                            if (!j(hVar, jVarJ, lVar, iN)) {
                            }
                        } else {
                            this.f311951f |= 1;
                            this.f311952g = hVar.k();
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
                    this.f311950e = fVarM.c();
                    throw th7;
                }
                this.f311950e = fVarM.c();
                h();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f311950e = fVarM.c();
            throw th8;
        }
        this.f311950e = fVarM.c();
        h();
    }
}
