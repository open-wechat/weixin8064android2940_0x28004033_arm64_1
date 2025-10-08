package qj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uj5.g0;
import uj5.h0;
import uj5.i0;
import uj5.j0;
import uj5.v;
import uj5.z;

/* loaded from: classes14.dex */
public final class q extends v implements i0 {

    /* renamed from: m, reason: collision with root package name */
    public static final q f337679m;

    /* renamed from: n, reason: collision with root package name */
    public static final j0 f337680n = new k();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f337681d;

    /* renamed from: e, reason: collision with root package name */
    public List f337682e;

    /* renamed from: f, reason: collision with root package name */
    public List f337683f;

    /* renamed from: g, reason: collision with root package name */
    public int f337684g;

    /* renamed from: h, reason: collision with root package name */
    public byte f337685h;

    /* renamed from: i, reason: collision with root package name */
    public int f337686i;

    static {
        q qVar = new q(true);
        f337679m = qVar;
        qVar.f337682e = Collections.emptyList();
        qVar.f337683f = Collections.emptyList();
    }

    public q(uj5.p pVar, a aVar) {
        super(pVar);
        this.f337684g = -1;
        this.f337685h = (byte) -1;
        this.f337686i = -1;
        this.f337681d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f337682e.size(); i16++) {
            jVar.o(1, (h0) this.f337682e.get(i16));
        }
        if (this.f337683f.size() > 0) {
            jVar.v(42);
            jVar.v(this.f337684g);
        }
        for (int i17 = 0; i17 < this.f337683f.size(); i17++) {
            jVar.n(((Integer) this.f337683f.get(i17)).intValue());
        }
        jVar.r(this.f337681d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f337686i;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int i17 = 0; i17 < this.f337682e.size(); i17++) {
            iD += uj5.j.d(1, (h0) this.f337682e.get(i17));
        }
        int iC = 0;
        for (int i18 = 0; i18 < this.f337683f.size(); i18++) {
            iC += uj5.j.c(((Integer) this.f337683f.get(i18)).intValue());
        }
        int iC2 = iD + iC;
        if (!this.f337683f.isEmpty()) {
            iC2 = iC2 + 1 + uj5.j.c(iC);
        }
        this.f337684g = iC;
        int size = iC2 + this.f337681d.size();
        this.f337686i = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f337685h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f337685h = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public g0 newBuilderForType() {
        return new l();
    }

    @Override // uj5.h0
    public g0 toBuilder() {
        l lVar = new l();
        lVar.d(this);
        return lVar;
    }

    public q(boolean z16) {
        this.f337684g = -1;
        this.f337685h = (byte) -1;
        this.f337686i = -1;
        this.f337681d = uj5.g.f373453d;
    }

    public q(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f337684g = -1;
        this.f337685h = (byte) -1;
        this.f337686i = -1;
        this.f337682e = Collections.emptyList();
        this.f337683f = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 10) {
                            if ((i16 & 1) != 1) {
                                this.f337682e = new ArrayList();
                                i16 |= 1;
                            }
                            this.f337682e.add(hVar.g(p.f337666t, lVar));
                        } else if (iN == 40) {
                            if ((i16 & 2) != 2) {
                                this.f337683f = new ArrayList();
                                i16 |= 2;
                            }
                            this.f337683f.add(Integer.valueOf(hVar.k()));
                        } else if (iN != 42) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            int iD = hVar.d(hVar.k());
                            if ((i16 & 2) != 2 && hVar.b() > 0) {
                                this.f337683f = new ArrayList();
                                i16 |= 2;
                            }
                            while (hVar.b() > 0) {
                                this.f337683f.add(Integer.valueOf(hVar.k()));
                            }
                            hVar.c(iD);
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
                if ((i16 & 1) == 1) {
                    this.f337682e = Collections.unmodifiableList(this.f337682e);
                }
                if ((i16 & 2) == 2) {
                    this.f337683f = Collections.unmodifiableList(this.f337683f);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f337681d = fVarM.c();
                    throw th7;
                }
                this.f337681d = fVarM.c();
                throw th6;
            }
        }
        if ((i16 & 1) == 1) {
            this.f337682e = Collections.unmodifiableList(this.f337682e);
        }
        if ((i16 & 2) == 2) {
            this.f337683f = Collections.unmodifiableList(this.f337683f);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f337681d = fVarM.c();
            throw th8;
        }
        this.f337681d = fVarM.c();
    }
}
