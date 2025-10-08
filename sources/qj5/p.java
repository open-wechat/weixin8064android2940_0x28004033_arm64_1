package qj5;

import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uj5.f0;
import uj5.g0;
import uj5.i0;
import uj5.j0;
import uj5.v;
import uj5.z;

/* loaded from: classes14.dex */
public final class p extends v implements i0 {

    /* renamed from: s */
    public static final p f337665s;

    /* renamed from: t */
    public static final j0 f337666t = new m();

    /* renamed from: d */
    public final uj5.g f337667d;

    /* renamed from: e */
    public int f337668e;

    /* renamed from: f */
    public int f337669f;

    /* renamed from: g */
    public int f337670g;

    /* renamed from: h */
    public Object f337671h;

    /* renamed from: i */
    public o f337672i;

    /* renamed from: m */
    public List f337673m;

    /* renamed from: n */
    public int f337674n;

    /* renamed from: o */
    public List f337675o;

    /* renamed from: p */
    public int f337676p;

    /* renamed from: q */
    public byte f337677q;

    /* renamed from: r */
    public int f337678r;

    static {
        p pVar = new p(true);
        f337665s = pVar;
        pVar.f337669f = 1;
        pVar.f337670g = 0;
        pVar.f337671h = "";
        pVar.f337672i = o.NONE;
        pVar.f337673m = Collections.emptyList();
        pVar.f337675o = Collections.emptyList();
    }

    public p(uj5.p pVar, a aVar) {
        super(pVar);
        this.f337674n = -1;
        this.f337676p = -1;
        this.f337677q = (byte) -1;
        this.f337678r = -1;
        this.f337667d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        uj5.g f0Var;
        getSerializedSize();
        if ((this.f337668e & 1) == 1) {
            jVar.m(1, this.f337669f);
        }
        if ((this.f337668e & 2) == 2) {
            jVar.m(2, this.f337670g);
        }
        if ((this.f337668e & 8) == 8) {
            jVar.l(3, this.f337672i.f337664d);
        }
        if (this.f337673m.size() > 0) {
            jVar.v(34);
            jVar.v(this.f337674n);
        }
        for (int i16 = 0; i16 < this.f337673m.size(); i16++) {
            jVar.n(((Integer) this.f337673m.get(i16)).intValue());
        }
        if (this.f337675o.size() > 0) {
            jVar.v(42);
            jVar.v(this.f337676p);
        }
        for (int i17 = 0; i17 < this.f337675o.size(); i17++) {
            jVar.n(((Integer) this.f337675o.get(i17)).intValue());
        }
        if ((this.f337668e & 4) == 4) {
            Object obj = this.f337671h;
            if (obj instanceof String) {
                try {
                    f0Var = new f0(((String) obj).getBytes(rv.f32703b));
                    this.f337671h = f0Var;
                } catch (UnsupportedEncodingException e16) {
                    throw new RuntimeException("UTF-8 not supported?", e16);
                }
            } else {
                f0Var = (uj5.g) obj;
            }
            jVar.x(6, 2);
            jVar.v(f0Var.size());
            jVar.r(f0Var);
        }
        jVar.r(this.f337667d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        uj5.g f0Var;
        int i16 = this.f337678r;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f337668e & 1) == 1 ? uj5.j.b(1, this.f337669f) + 0 : 0;
        if ((this.f337668e & 2) == 2) {
            iB += uj5.j.b(2, this.f337670g);
        }
        if ((this.f337668e & 8) == 8) {
            iB += uj5.j.a(3, this.f337672i.f337664d);
        }
        int iC = 0;
        for (int i17 = 0; i17 < this.f337673m.size(); i17++) {
            iC += uj5.j.c(((Integer) this.f337673m.get(i17)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f337673m.isEmpty()) {
            iC2 = iC2 + 1 + uj5.j.c(iC);
        }
        this.f337674n = iC;
        int iC3 = 0;
        for (int i18 = 0; i18 < this.f337675o.size(); i18++) {
            iC3 += uj5.j.c(((Integer) this.f337675o.get(i18)).intValue());
        }
        int iH = iC2 + iC3;
        if (!this.f337675o.isEmpty()) {
            iH = iH + 1 + uj5.j.c(iC3);
        }
        this.f337676p = iC3;
        if ((this.f337668e & 4) == 4) {
            Object obj = this.f337671h;
            if (obj instanceof String) {
                try {
                    f0Var = new f0(((String) obj).getBytes(rv.f32703b));
                    this.f337671h = f0Var;
                } catch (UnsupportedEncodingException e16) {
                    throw new RuntimeException("UTF-8 not supported?", e16);
                }
            } else {
                f0Var = (uj5.g) obj;
            }
            iH += uj5.j.h(6) + uj5.j.f(f0Var.size()) + f0Var.size();
        }
        int size = iH + this.f337667d.size();
        this.f337678r = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f337677q;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f337677q = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public g0 newBuilderForType() {
        return new n();
    }

    @Override // uj5.h0
    public g0 toBuilder() {
        n nVar = new n();
        nVar.d(this);
        return nVar;
    }

    public p(boolean z16) {
        this.f337674n = -1;
        this.f337676p = -1;
        this.f337677q = (byte) -1;
        this.f337678r = -1;
        this.f337667d = uj5.g.f373453d;
    }

    public p(uj5.h hVar, uj5.l lVar, a aVar) {
        o oVar;
        this.f337674n = -1;
        this.f337676p = -1;
        this.f337677q = (byte) -1;
        this.f337678r = -1;
        this.f337669f = 1;
        boolean z16 = false;
        this.f337670g = 0;
        this.f337671h = "";
        o oVar2 = o.NONE;
        this.f337672i = oVar2;
        this.f337673m = Collections.emptyList();
        this.f337675o = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f337668e |= 1;
                            this.f337669f = hVar.k();
                        } else if (iN == 16) {
                            this.f337668e |= 2;
                            this.f337670g = hVar.k();
                        } else if (iN == 24) {
                            int iK = hVar.k();
                            if (iK == 0) {
                                oVar = oVar2;
                            } else if (iK != 1) {
                                oVar = iK != 2 ? null : o.DESC_TO_CLASS_ID;
                            } else {
                                oVar = o.INTERNAL_TO_CLASS_ID;
                            }
                            if (oVar == null) {
                                jVarJ.v(iN);
                                jVarJ.v(iK);
                            } else {
                                this.f337668e |= 8;
                                this.f337672i = oVar;
                            }
                        } else if (iN == 32) {
                            if ((i16 & 16) != 16) {
                                this.f337673m = new ArrayList();
                                i16 |= 16;
                            }
                            this.f337673m.add(Integer.valueOf(hVar.k()));
                        } else if (iN == 34) {
                            int iD = hVar.d(hVar.k());
                            if ((i16 & 16) != 16 && hVar.b() > 0) {
                                this.f337673m = new ArrayList();
                                i16 |= 16;
                            }
                            while (hVar.b() > 0) {
                                this.f337673m.add(Integer.valueOf(hVar.k()));
                            }
                            hVar.c(iD);
                        } else if (iN == 40) {
                            if ((i16 & 32) != 32) {
                                this.f337675o = new ArrayList();
                                i16 |= 32;
                            }
                            this.f337675o.add(Integer.valueOf(hVar.k()));
                        } else if (iN == 42) {
                            int iD2 = hVar.d(hVar.k());
                            if ((i16 & 32) != 32 && hVar.b() > 0) {
                                this.f337675o = new ArrayList();
                                i16 |= 32;
                            }
                            while (hVar.b() > 0) {
                                this.f337675o.add(Integer.valueOf(hVar.k()));
                            }
                            hVar.c(iD2);
                        } else if (iN != 50) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            uj5.g gVarE = hVar.e();
                            this.f337668e |= 4;
                            this.f337671h = gVarE;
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
                if ((i16 & 16) == 16) {
                    this.f337673m = Collections.unmodifiableList(this.f337673m);
                }
                if ((i16 & 32) == 32) {
                    this.f337675o = Collections.unmodifiableList(this.f337675o);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f337667d = fVarM.c();
                    throw th7;
                }
                this.f337667d = fVarM.c();
                throw th6;
            }
        }
        if ((i16 & 16) == 16) {
            this.f337673m = Collections.unmodifiableList(this.f337673m);
        }
        if ((i16 & 32) == 32) {
            this.f337675o = Collections.unmodifiableList(this.f337675o);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f337667d = fVarM.c();
            throw th8;
        }
        this.f337667d = fVarM.c();
    }
}
