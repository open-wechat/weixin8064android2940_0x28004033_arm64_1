package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class k extends uj5.v implements uj5.i0 {

    /* renamed from: m, reason: collision with root package name */
    public static final k f312127m;

    /* renamed from: n, reason: collision with root package name */
    public static final uj5.j0 f312128n = new b();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f312129d;

    /* renamed from: e, reason: collision with root package name */
    public int f312130e;

    /* renamed from: f, reason: collision with root package name */
    public int f312131f;

    /* renamed from: g, reason: collision with root package name */
    public List f312132g;

    /* renamed from: h, reason: collision with root package name */
    public byte f312133h;

    /* renamed from: i, reason: collision with root package name */
    public int f312134i;

    static {
        k kVar = new k(true);
        f312127m = kVar;
        kVar.f312131f = 0;
        kVar.f312132g = Collections.emptyList();
    }

    public k(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312133h = (byte) -1;
        this.f312134i = -1;
        this.f312129d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312130e & 1) == 1) {
            jVar.m(1, this.f312131f);
        }
        for (int i16 = 0; i16 < this.f312132g.size(); i16++) {
            jVar.o(2, (uj5.h0) this.f312132g.get(i16));
        }
        jVar.r(this.f312129d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312134i;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312130e & 1) == 1 ? uj5.j.b(1, this.f312131f) + 0 : 0;
        for (int i17 = 0; i17 < this.f312132g.size(); i17++) {
            iB += uj5.j.d(2, (uj5.h0) this.f312132g.get(i17));
        }
        int size = iB + this.f312129d.size();
        this.f312134i = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312133h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!((this.f312130e & 1) == 1)) {
            this.f312133h = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312132g.size(); i16++) {
            if (!((i) this.f312132g.get(i16)).isInitialized()) {
                this.f312133h = (byte) 0;
                return false;
            }
        }
        this.f312133h = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new j();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        j jVar = new j();
        jVar.d(this);
        return jVar;
    }

    public k(boolean z16) {
        this.f312133h = (byte) -1;
        this.f312134i = -1;
        this.f312129d = uj5.g.f373453d;
    }

    public k(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312133h = (byte) -1;
        this.f312134i = -1;
        boolean z16 = false;
        this.f312131f = 0;
        this.f312132g = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f312130e |= 1;
                            this.f312131f = hVar.k();
                        } else if (iN != 18) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            if ((i16 & 2) != 2) {
                                this.f312132g = new ArrayList();
                                i16 |= 2;
                            }
                            this.f312132g.add(hVar.g(i.f312068n, lVar));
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
                if ((i16 & 2) == 2) {
                    this.f312132g = Collections.unmodifiableList(this.f312132g);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312129d = fVarM.c();
                    throw th7;
                }
                this.f312129d = fVarM.c();
                throw th6;
            }
        }
        if ((i16 & 2) == 2) {
            this.f312132g = Collections.unmodifiableList(this.f312132g);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312129d = fVarM.c();
            throw th8;
        }
        this.f312129d = fVarM.c();
    }
}
