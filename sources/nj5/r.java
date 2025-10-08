package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class r extends uj5.s {

    /* renamed from: o, reason: collision with root package name */
    public static final r f312275o;

    /* renamed from: p, reason: collision with root package name */
    public static final uj5.j0 f312276p = new p();

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f312277e;

    /* renamed from: f, reason: collision with root package name */
    public int f312278f;

    /* renamed from: g, reason: collision with root package name */
    public int f312279g;

    /* renamed from: h, reason: collision with root package name */
    public List f312280h;

    /* renamed from: i, reason: collision with root package name */
    public List f312281i;

    /* renamed from: m, reason: collision with root package name */
    public byte f312282m;

    /* renamed from: n, reason: collision with root package name */
    public int f312283n;

    static {
        r rVar = new r(true);
        f312275o = rVar;
        rVar.f312279g = 6;
        rVar.f312280h = Collections.emptyList();
        rVar.f312281i = Collections.emptyList();
    }

    public r(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312282m = (byte) -1;
        this.f312283n = -1;
        this.f312277e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312278f & 1) == 1) {
            jVar.m(1, this.f312279g);
        }
        for (int i16 = 0; i16 < this.f312280h.size(); i16++) {
            jVar.o(2, (uj5.h0) this.f312280h.get(i16));
        }
        for (int i17 = 0; i17 < this.f312281i.size(); i17++) {
            jVar.m(31, ((Integer) this.f312281i.get(i17)).intValue());
        }
        rVarI.a(19000, jVar);
        jVar.r(this.f312277e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312275o;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312283n;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312278f & 1) == 1 ? uj5.j.b(1, this.f312279g) + 0 : 0;
        for (int i17 = 0; i17 < this.f312280h.size(); i17++) {
            iB += uj5.j.d(2, (uj5.h0) this.f312280h.get(i17));
        }
        int iC = 0;
        for (int i18 = 0; i18 < this.f312281i.size(); i18++) {
            iC += uj5.j.c(((Integer) this.f312281i.get(i18)).intValue());
        }
        int size = iB + iC + (this.f312281i.size() * 2) + e() + this.f312277e.size();
        this.f312283n = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312282m;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312280h.size(); i16++) {
            if (!((y1) this.f312280h.get(i16)).isInitialized()) {
                this.f312282m = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f312282m = (byte) 1;
            return true;
        }
        this.f312282m = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new q();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        q qVar = new q();
        qVar.e(this);
        return qVar;
    }

    public r(boolean z16) {
        this.f312282m = (byte) -1;
        this.f312283n = -1;
        this.f312277e = uj5.g.f373453d;
    }

    public r(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312282m = (byte) -1;
        this.f312283n = -1;
        this.f312279g = 6;
        this.f312280h = Collections.emptyList();
        this.f312281i = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f312278f |= 1;
                            this.f312279g = hVar.k();
                        } else if (iN == 18) {
                            if ((i16 & 2) != 2) {
                                this.f312280h = new ArrayList();
                                i16 |= 2;
                            }
                            this.f312280h.add(hVar.g(y1.f312394s, lVar));
                        } else if (iN == 248) {
                            if ((i16 & 4) != 4) {
                                this.f312281i = new ArrayList();
                                i16 |= 4;
                            }
                            this.f312281i.add(Integer.valueOf(hVar.k()));
                        } else if (iN != 250) {
                            if (!j(hVar, jVarJ, lVar, iN)) {
                            }
                        } else {
                            int iD = hVar.d(hVar.k());
                            if ((i16 & 4) != 4 && hVar.b() > 0) {
                                this.f312281i = new ArrayList();
                                i16 |= 4;
                            }
                            while (hVar.b() > 0) {
                                this.f312281i.add(Integer.valueOf(hVar.k()));
                            }
                            hVar.c(iD);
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
                    this.f312280h = Collections.unmodifiableList(this.f312280h);
                }
                if ((i16 & 4) == 4) {
                    this.f312281i = Collections.unmodifiableList(this.f312281i);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312277e = fVarM.c();
                    throw th7;
                }
                this.f312277e = fVarM.c();
                h();
                throw th6;
            }
        }
        if ((i16 & 2) == 2) {
            this.f312280h = Collections.unmodifiableList(this.f312280h);
        }
        if ((i16 & 4) == 4) {
            this.f312281i = Collections.unmodifiableList(this.f312281i);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312277e = fVarM.c();
            throw th8;
        }
        this.f312277e = fVarM.c();
        h();
    }
}
