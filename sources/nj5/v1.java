package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class v1 extends uj5.v implements uj5.i0 {

    /* renamed from: m, reason: collision with root package name */
    public static final v1 f312357m;

    /* renamed from: n, reason: collision with root package name */
    public static final uj5.j0 f312358n = new t1();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f312359d;

    /* renamed from: e, reason: collision with root package name */
    public int f312360e;

    /* renamed from: f, reason: collision with root package name */
    public List f312361f;

    /* renamed from: g, reason: collision with root package name */
    public int f312362g;

    /* renamed from: h, reason: collision with root package name */
    public byte f312363h;

    /* renamed from: i, reason: collision with root package name */
    public int f312364i;

    static {
        v1 v1Var = new v1(true);
        f312357m = v1Var;
        v1Var.f312361f = Collections.emptyList();
        v1Var.f312362g = -1;
    }

    public v1(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312363h = (byte) -1;
        this.f312364i = -1;
        this.f312359d = pVar.f373507d;
    }

    public static u1 d(v1 v1Var) {
        u1 u1Var = new u1();
        u1Var.d(v1Var);
        return u1Var;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f312361f.size(); i16++) {
            jVar.o(1, (uj5.h0) this.f312361f.get(i16));
        }
        if ((this.f312360e & 1) == 1) {
            jVar.m(2, this.f312362g);
        }
        jVar.r(this.f312359d);
    }

    public u1 e() {
        return d(this);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312364i;
        if (i16 != -1) {
            return i16;
        }
        int iB = 0;
        for (int i17 = 0; i17 < this.f312361f.size(); i17++) {
            iB += uj5.j.d(1, (uj5.h0) this.f312361f.get(i17));
        }
        if ((this.f312360e & 1) == 1) {
            iB += uj5.j.b(2, this.f312362g);
        }
        int size = iB + this.f312359d.size();
        this.f312364i = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312363h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312361f.size(); i16++) {
            if (!((l1) this.f312361f.get(i16)).isInitialized()) {
                this.f312363h = (byte) 0;
                return false;
            }
        }
        this.f312363h = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new u1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        return d(this);
    }

    public v1(boolean z16) {
        this.f312363h = (byte) -1;
        this.f312364i = -1;
        this.f312359d = uj5.g.f373453d;
    }

    public v1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312363h = (byte) -1;
        this.f312364i = -1;
        this.f312361f = Collections.emptyList();
        this.f312362g = -1;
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
                            if (iN == 10) {
                                if (!(z17 & true)) {
                                    this.f312361f = new ArrayList();
                                    z17 |= true;
                                }
                                this.f312361f.add(hVar.g(l1.A, lVar));
                            } else if (iN != 16) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                this.f312360e |= 1;
                                this.f312362g = hVar.k();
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
                if (z17 & true) {
                    this.f312361f = Collections.unmodifiableList(this.f312361f);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312359d = fVarM.c();
                    throw th7;
                }
                this.f312359d = fVarM.c();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f312361f = Collections.unmodifiableList(this.f312361f);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312359d = fVarM.c();
            throw th8;
        }
        this.f312359d = fVarM.c();
    }
}
