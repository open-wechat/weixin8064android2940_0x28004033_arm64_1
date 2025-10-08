package nj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class i extends uj5.v implements uj5.i0 {

    /* renamed from: m */
    public static final i f312067m;

    /* renamed from: n */
    public static final uj5.j0 f312068n = new c();

    /* renamed from: d */
    public final uj5.g f312069d;

    /* renamed from: e */
    public int f312070e;

    /* renamed from: f */
    public int f312071f;

    /* renamed from: g */
    public h f312072g;

    /* renamed from: h */
    public byte f312073h;

    /* renamed from: i */
    public int f312074i;

    static {
        i iVar = new i(true);
        f312067m = iVar;
        iVar.f312071f = 0;
        iVar.f312072g = h.f312044v;
    }

    public i(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312073h = (byte) -1;
        this.f312074i = -1;
        this.f312069d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312070e & 1) == 1) {
            jVar.m(1, this.f312071f);
        }
        if ((this.f312070e & 2) == 2) {
            jVar.o(2, this.f312072g);
        }
        jVar.r(this.f312069d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312074i;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312070e & 1) == 1 ? 0 + uj5.j.b(1, this.f312071f) : 0;
        if ((this.f312070e & 2) == 2) {
            iB += uj5.j.d(2, this.f312072g);
        }
        int size = iB + this.f312069d.size();
        this.f312074i = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312073h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        int i16 = this.f312070e;
        if (!((i16 & 1) == 1)) {
            this.f312073h = (byte) 0;
            return false;
        }
        if (!((i16 & 2) == 2)) {
            this.f312073h = (byte) 0;
            return false;
        }
        if (this.f312072g.isInitialized()) {
            this.f312073h = (byte) 1;
            return true;
        }
        this.f312073h = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new d();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        d dVar = new d();
        dVar.d(this);
        return dVar;
    }

    public i(boolean z16) {
        this.f312073h = (byte) -1;
        this.f312074i = -1;
        this.f312069d = uj5.g.f373453d;
    }

    public i(uj5.h hVar, uj5.l lVar, a aVar) {
        f fVar;
        this.f312073h = (byte) -1;
        this.f312074i = -1;
        boolean z16 = false;
        this.f312071f = 0;
        this.f312072g = h.f312044v;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f312070e |= 1;
                                this.f312071f = hVar.k();
                            } else if (iN != 18) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                if ((this.f312070e & 2) == 2) {
                                    h hVar2 = this.f312072g;
                                    hVar2.getClass();
                                    fVar = new f();
                                    fVar.d(hVar2);
                                } else {
                                    fVar = null;
                                }
                                h hVar3 = (h) hVar.g(h.f312045w, lVar);
                                this.f312072g = hVar3;
                                if (fVar != null) {
                                    fVar.d(hVar3);
                                    this.f312072g = fVar.c();
                                }
                                this.f312070e |= 2;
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
                    this.f312069d = fVarM.c();
                    throw th7;
                }
                this.f312069d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312069d = fVarM.c();
            throw th8;
        }
        this.f312069d = fVarM.c();
    }
}
