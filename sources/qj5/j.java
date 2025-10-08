package qj5;

import java.io.IOException;
import uj5.g0;
import uj5.i0;
import uj5.j0;
import uj5.v;
import uj5.z;

/* loaded from: classes14.dex */
public final class j extends v implements i0 {

    /* renamed from: p, reason: collision with root package name */
    public static final j f337639p;

    /* renamed from: q, reason: collision with root package name */
    public static final j0 f337640q = new h();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f337641d;

    /* renamed from: e, reason: collision with root package name */
    public int f337642e;

    /* renamed from: f, reason: collision with root package name */
    public d f337643f;

    /* renamed from: g, reason: collision with root package name */
    public g f337644g;

    /* renamed from: h, reason: collision with root package name */
    public g f337645h;

    /* renamed from: i, reason: collision with root package name */
    public g f337646i;

    /* renamed from: m, reason: collision with root package name */
    public g f337647m;

    /* renamed from: n, reason: collision with root package name */
    public byte f337648n;

    /* renamed from: o, reason: collision with root package name */
    public int f337649o;

    static {
        j jVar = new j(true);
        f337639p = jVar;
        jVar.f337643f = d.f337614m;
        g gVar = g.f337625m;
        jVar.f337644g = gVar;
        jVar.f337645h = gVar;
        jVar.f337646i = gVar;
        jVar.f337647m = gVar;
    }

    public j(uj5.p pVar, a aVar) {
        super(pVar);
        this.f337648n = (byte) -1;
        this.f337649o = -1;
        this.f337641d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f337642e & 1) == 1) {
            jVar.o(1, this.f337643f);
        }
        if ((this.f337642e & 2) == 2) {
            jVar.o(2, this.f337644g);
        }
        if ((this.f337642e & 4) == 4) {
            jVar.o(3, this.f337645h);
        }
        if ((this.f337642e & 8) == 8) {
            jVar.o(4, this.f337646i);
        }
        if ((this.f337642e & 16) == 16) {
            jVar.o(5, this.f337647m);
        }
        jVar.r(this.f337641d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f337649o;
        if (i16 != -1) {
            return i16;
        }
        int iD = (this.f337642e & 1) == 1 ? 0 + uj5.j.d(1, this.f337643f) : 0;
        if ((this.f337642e & 2) == 2) {
            iD += uj5.j.d(2, this.f337644g);
        }
        if ((this.f337642e & 4) == 4) {
            iD += uj5.j.d(3, this.f337645h);
        }
        if ((this.f337642e & 8) == 8) {
            iD += uj5.j.d(4, this.f337646i);
        }
        if ((this.f337642e & 16) == 16) {
            iD += uj5.j.d(5, this.f337647m);
        }
        int size = iD + this.f337641d.size();
        this.f337649o = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f337648n;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f337648n = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public g0 newBuilderForType() {
        return new i();
    }

    @Override // uj5.h0
    public g0 toBuilder() {
        i iVar = new i();
        iVar.d(this);
        return iVar;
    }

    public j(boolean z16) {
        this.f337648n = (byte) -1;
        this.f337649o = -1;
        this.f337641d = uj5.g.f373453d;
    }

    public j(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f337648n = (byte) -1;
        this.f337649o = -1;
        this.f337643f = d.f337614m;
        g gVar = g.f337625m;
        this.f337644g = gVar;
        this.f337645h = gVar;
        this.f337646i = gVar;
        this.f337647m = gVar;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iN = hVar.n();
                        if (iN != 0) {
                            f fVarD = null;
                            c cVar = null;
                            f fVarD2 = null;
                            f fVarD3 = null;
                            f fVarD4 = null;
                            if (iN == 10) {
                                if ((this.f337642e & 1) == 1) {
                                    d dVar = this.f337643f;
                                    dVar.getClass();
                                    cVar = new c();
                                    cVar.d(dVar);
                                }
                                d dVar2 = (d) hVar.g(d.f337615n, lVar);
                                this.f337643f = dVar2;
                                if (cVar != null) {
                                    cVar.d(dVar2);
                                    this.f337643f = cVar.c();
                                }
                                this.f337642e |= 1;
                            } else if (iN == 18) {
                                if ((this.f337642e & 2) == 2) {
                                    g gVar2 = this.f337644g;
                                    gVar2.getClass();
                                    fVarD2 = g.d(gVar2);
                                }
                                g gVar3 = (g) hVar.g(g.f337626n, lVar);
                                this.f337644g = gVar3;
                                if (fVarD2 != null) {
                                    fVarD2.d(gVar3);
                                    this.f337644g = fVarD2.c();
                                }
                                this.f337642e |= 2;
                            } else if (iN == 26) {
                                if ((this.f337642e & 4) == 4) {
                                    g gVar4 = this.f337645h;
                                    gVar4.getClass();
                                    fVarD3 = g.d(gVar4);
                                }
                                g gVar5 = (g) hVar.g(g.f337626n, lVar);
                                this.f337645h = gVar5;
                                if (fVarD3 != null) {
                                    fVarD3.d(gVar5);
                                    this.f337645h = fVarD3.c();
                                }
                                this.f337642e |= 4;
                            } else if (iN == 34) {
                                if ((this.f337642e & 8) == 8) {
                                    g gVar6 = this.f337646i;
                                    gVar6.getClass();
                                    fVarD4 = g.d(gVar6);
                                }
                                g gVar7 = (g) hVar.g(g.f337626n, lVar);
                                this.f337646i = gVar7;
                                if (fVarD4 != null) {
                                    fVarD4.d(gVar7);
                                    this.f337646i = fVarD4.c();
                                }
                                this.f337642e |= 8;
                            } else if (iN != 42) {
                                if (!hVar.q(iN, jVarJ)) {
                                }
                            } else {
                                if ((this.f337642e & 16) == 16) {
                                    g gVar8 = this.f337647m;
                                    gVar8.getClass();
                                    fVarD = g.d(gVar8);
                                }
                                g gVar9 = (g) hVar.g(g.f337626n, lVar);
                                this.f337647m = gVar9;
                                if (fVarD != null) {
                                    fVarD.d(gVar9);
                                    this.f337647m = fVarD.c();
                                }
                                this.f337642e |= 16;
                            }
                        }
                        z16 = true;
                    } catch (z e16) {
                        e16.f373541d = this;
                        throw e16;
                    }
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
                    this.f337641d = fVarM.c();
                    throw th7;
                }
                this.f337641d = fVarM.c();
                throw th6;
            }
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f337641d = fVarM.c();
            throw th8;
        }
        this.f337641d = fVarM.c();
    }
}
