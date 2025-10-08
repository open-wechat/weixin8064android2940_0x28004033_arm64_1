package qj5;

import java.io.IOException;
import uj5.g0;
import uj5.i0;
import uj5.j0;
import uj5.v;
import uj5.z;

/* loaded from: classes14.dex */
public final class d extends v implements i0 {

    /* renamed from: m, reason: collision with root package name */
    public static final d f337614m;

    /* renamed from: n, reason: collision with root package name */
    public static final j0 f337615n = new b();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f337616d;

    /* renamed from: e, reason: collision with root package name */
    public int f337617e;

    /* renamed from: f, reason: collision with root package name */
    public int f337618f;

    /* renamed from: g, reason: collision with root package name */
    public int f337619g;

    /* renamed from: h, reason: collision with root package name */
    public byte f337620h;

    /* renamed from: i, reason: collision with root package name */
    public int f337621i;

    static {
        d dVar = new d(true);
        f337614m = dVar;
        dVar.f337618f = 0;
        dVar.f337619g = 0;
    }

    public d(uj5.p pVar, a aVar) {
        super(pVar);
        this.f337620h = (byte) -1;
        this.f337621i = -1;
        this.f337616d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f337617e & 1) == 1) {
            jVar.m(1, this.f337618f);
        }
        if ((this.f337617e & 2) == 2) {
            jVar.m(2, this.f337619g);
        }
        jVar.r(this.f337616d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f337621i;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f337617e & 1) == 1 ? 0 + uj5.j.b(1, this.f337618f) : 0;
        if ((this.f337617e & 2) == 2) {
            iB += uj5.j.b(2, this.f337619g);
        }
        int size = iB + this.f337616d.size();
        this.f337621i = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f337620h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f337620h = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public g0 newBuilderForType() {
        return new c();
    }

    @Override // uj5.h0
    public g0 toBuilder() {
        c cVar = new c();
        cVar.d(this);
        return cVar;
    }

    public d(boolean z16) {
        this.f337620h = (byte) -1;
        this.f337621i = -1;
        this.f337616d = uj5.g.f373453d;
    }

    public d(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f337620h = (byte) -1;
        this.f337621i = -1;
        boolean z16 = false;
        this.f337618f = 0;
        this.f337619g = 0;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f337617e |= 1;
                            this.f337618f = hVar.k();
                        } else if (iN != 16) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            this.f337617e |= 2;
                            this.f337619g = hVar.k();
                        }
                    }
                    z16 = true;
                } catch (z e16) {
                    e16.f373541d = this;
                    throw e16;
                } catch (IOException e17) {
                    z zVar = new z(e17.getMessage());
                    zVar.f373541d = this;
                    throw zVar;
                }
            } catch (Throwable th6) {
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f337616d = fVarM.c();
                    throw th7;
                }
                this.f337616d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f337616d = fVarM.c();
            throw th8;
        }
        this.f337616d = fVarM.c();
    }
}
