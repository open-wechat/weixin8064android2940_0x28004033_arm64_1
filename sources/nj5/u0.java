package nj5;

import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class u0 extends uj5.s {
    public static final u0 A;
    public static final uj5.j0 B = new s0();

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f312335e;

    /* renamed from: f, reason: collision with root package name */
    public int f312336f;

    /* renamed from: g, reason: collision with root package name */
    public int f312337g;

    /* renamed from: h, reason: collision with root package name */
    public int f312338h;

    /* renamed from: i, reason: collision with root package name */
    public int f312339i;

    /* renamed from: m, reason: collision with root package name */
    public l1 f312340m;

    /* renamed from: n, reason: collision with root package name */
    public int f312341n;

    /* renamed from: o, reason: collision with root package name */
    public List f312342o;

    /* renamed from: p, reason: collision with root package name */
    public l1 f312343p;

    /* renamed from: q, reason: collision with root package name */
    public int f312344q;

    /* renamed from: r, reason: collision with root package name */
    public List f312345r;

    /* renamed from: s, reason: collision with root package name */
    public List f312346s;

    /* renamed from: t, reason: collision with root package name */
    public int f312347t;

    /* renamed from: u, reason: collision with root package name */
    public y1 f312348u;

    /* renamed from: v, reason: collision with root package name */
    public int f312349v;

    /* renamed from: w, reason: collision with root package name */
    public int f312350w;

    /* renamed from: x, reason: collision with root package name */
    public List f312351x;

    /* renamed from: y, reason: collision with root package name */
    public byte f312352y;

    /* renamed from: z, reason: collision with root package name */
    public int f312353z;

    static {
        u0 u0Var = new u0(true);
        A = u0Var;
        u0Var.l();
    }

    public u0(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312347t = -1;
        this.f312352y = (byte) -1;
        this.f312353z = -1;
        this.f312335e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312336f & 2) == 2) {
            jVar.m(1, this.f312338h);
        }
        if ((this.f312336f & 4) == 4) {
            jVar.m(2, this.f312339i);
        }
        if ((this.f312336f & 8) == 8) {
            jVar.o(3, this.f312340m);
        }
        for (int i16 = 0; i16 < this.f312342o.size(); i16++) {
            jVar.o(4, (uj5.h0) this.f312342o.get(i16));
        }
        if ((this.f312336f & 32) == 32) {
            jVar.o(5, this.f312343p);
        }
        if ((this.f312336f & 128) == 128) {
            jVar.o(6, this.f312348u);
        }
        if ((this.f312336f & 256) == 256) {
            jVar.m(7, this.f312349v);
        }
        if ((this.f312336f & 512) == 512) {
            jVar.m(8, this.f312350w);
        }
        if ((this.f312336f & 16) == 16) {
            jVar.m(9, this.f312341n);
        }
        if ((this.f312336f & 64) == 64) {
            jVar.m(10, this.f312344q);
        }
        if ((this.f312336f & 1) == 1) {
            jVar.m(11, this.f312337g);
        }
        for (int i17 = 0; i17 < this.f312345r.size(); i17++) {
            jVar.o(12, (uj5.h0) this.f312345r.get(i17));
        }
        if (this.f312346s.size() > 0) {
            jVar.v(106);
            jVar.v(this.f312347t);
        }
        for (int i18 = 0; i18 < this.f312346s.size(); i18++) {
            jVar.n(((Integer) this.f312346s.get(i18)).intValue());
        }
        for (int i19 = 0; i19 < this.f312351x.size(); i19++) {
            jVar.m(31, ((Integer) this.f312351x.get(i19)).intValue());
        }
        rVarI.a(19000, jVar);
        jVar.r(this.f312335e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return A;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312353z;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312336f & 2) == 2 ? uj5.j.b(1, this.f312338h) + 0 : 0;
        if ((this.f312336f & 4) == 4) {
            iB += uj5.j.b(2, this.f312339i);
        }
        if ((this.f312336f & 8) == 8) {
            iB += uj5.j.d(3, this.f312340m);
        }
        for (int i17 = 0; i17 < this.f312342o.size(); i17++) {
            iB += uj5.j.d(4, (uj5.h0) this.f312342o.get(i17));
        }
        if ((this.f312336f & 32) == 32) {
            iB += uj5.j.d(5, this.f312343p);
        }
        if ((this.f312336f & 128) == 128) {
            iB += uj5.j.d(6, this.f312348u);
        }
        if ((this.f312336f & 256) == 256) {
            iB += uj5.j.b(7, this.f312349v);
        }
        if ((this.f312336f & 512) == 512) {
            iB += uj5.j.b(8, this.f312350w);
        }
        if ((this.f312336f & 16) == 16) {
            iB += uj5.j.b(9, this.f312341n);
        }
        if ((this.f312336f & 64) == 64) {
            iB += uj5.j.b(10, this.f312344q);
        }
        if ((this.f312336f & 1) == 1) {
            iB += uj5.j.b(11, this.f312337g);
        }
        for (int i18 = 0; i18 < this.f312345r.size(); i18++) {
            iB += uj5.j.d(12, (uj5.h0) this.f312345r.get(i18));
        }
        int iC = 0;
        for (int i19 = 0; i19 < this.f312346s.size(); i19++) {
            iC += uj5.j.c(((Integer) this.f312346s.get(i19)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f312346s.isEmpty()) {
            iC2 = iC2 + 1 + uj5.j.c(iC);
        }
        this.f312347t = iC;
        int iC3 = 0;
        for (int i26 = 0; i26 < this.f312351x.size(); i26++) {
            iC3 += uj5.j.c(((Integer) this.f312351x.get(i26)).intValue());
        }
        int size = iC2 + iC3 + (this.f312351x.size() * 2) + e() + this.f312335e.size();
        this.f312353z = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312352y;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        int i16 = this.f312336f;
        if (!((i16 & 4) == 4)) {
            this.f312352y = (byte) 0;
            return false;
        }
        if (((i16 & 8) == 8) && !this.f312340m.isInitialized()) {
            this.f312352y = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < this.f312342o.size(); i17++) {
            if (!((s1) this.f312342o.get(i17)).isInitialized()) {
                this.f312352y = (byte) 0;
                return false;
            }
        }
        if (((this.f312336f & 32) == 32) && !this.f312343p.isInitialized()) {
            this.f312352y = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < this.f312345r.size(); i18++) {
            if (!((l1) this.f312345r.get(i18)).isInitialized()) {
                this.f312352y = (byte) 0;
                return false;
            }
        }
        if (((this.f312336f & 128) == 128) && !this.f312348u.isInitialized()) {
            this.f312352y = (byte) 0;
            return false;
        }
        if (d()) {
            this.f312352y = (byte) 1;
            return true;
        }
        this.f312352y = (byte) 0;
        return false;
    }

    public final void l() {
        this.f312337g = i61.d1.CTRL_INDEX;
        this.f312338h = 2054;
        this.f312339i = 0;
        l1 l1Var = l1.f312154z;
        this.f312340m = l1Var;
        this.f312341n = 0;
        this.f312342o = Collections.emptyList();
        this.f312343p = l1Var;
        this.f312344q = 0;
        this.f312345r = Collections.emptyList();
        this.f312346s = Collections.emptyList();
        this.f312348u = y1.f312393r;
        this.f312349v = 0;
        this.f312350w = 0;
        this.f312351x = Collections.emptyList();
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new t0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        t0 t0Var = new t0();
        t0Var.e(this);
        return t0Var;
    }

    public u0(boolean z16) {
        this.f312347t = -1;
        this.f312352y = (byte) -1;
        this.f312353z = -1;
        this.f312335e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    public u0(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312347t = -1;
        this.f312352y = (byte) -1;
        this.f312353z = -1;
        l();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        char c16 = 0;
        while (true) {
            ?? J2 = 256;
            if (!z16) {
                try {
                    try {
                        int iN = hVar.n();
                        k1 k1VarM = null;
                        x1 x1Var = null;
                        k1 k1VarM2 = null;
                        switch (iN) {
                            case 0:
                                z16 = true;
                            case 8:
                                this.f312336f |= 2;
                                this.f312338h = hVar.k();
                            case 16:
                                this.f312336f |= 4;
                                this.f312339i = hVar.k();
                            case 26:
                                if ((this.f312336f & 8) == 8) {
                                    l1 l1Var = this.f312340m;
                                    l1Var.getClass();
                                    k1VarM = l1.m(l1Var);
                                }
                                l1 l1Var2 = (l1) hVar.g(l1.A, lVar);
                                this.f312340m = l1Var2;
                                if (k1VarM != null) {
                                    k1VarM.b(l1Var2);
                                    this.f312340m = k1VarM.d();
                                }
                                this.f312336f |= 8;
                            case 34:
                                int i16 = (c16 == true ? 1 : 0) & 32;
                                c16 = c16;
                                if (i16 != 32) {
                                    this.f312342o = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | ' ';
                                }
                                this.f312342o.add(hVar.g(s1.f312300t, lVar));
                            case 42:
                                if ((this.f312336f & 32) == 32) {
                                    l1 l1Var3 = this.f312343p;
                                    l1Var3.getClass();
                                    k1VarM2 = l1.m(l1Var3);
                                }
                                l1 l1Var4 = (l1) hVar.g(l1.A, lVar);
                                this.f312343p = l1Var4;
                                if (k1VarM2 != null) {
                                    k1VarM2.b(l1Var4);
                                    this.f312343p = k1VarM2.d();
                                }
                                this.f312336f |= 32;
                            case 50:
                                if ((this.f312336f & 128) == 128) {
                                    y1 y1Var = this.f312348u;
                                    y1Var.getClass();
                                    x1Var = new x1();
                                    x1Var.e(y1Var);
                                }
                                y1 y1Var2 = (y1) hVar.g(y1.f312394s, lVar);
                                this.f312348u = y1Var2;
                                if (x1Var != null) {
                                    x1Var.e(y1Var2);
                                    this.f312348u = x1Var.d();
                                }
                                this.f312336f |= 128;
                            case 56:
                                this.f312336f |= 256;
                                this.f312349v = hVar.k();
                            case 64:
                                this.f312336f |= 512;
                                this.f312350w = hVar.k();
                            case 72:
                                this.f312336f |= 16;
                                this.f312341n = hVar.k();
                            case 80:
                                this.f312336f |= 64;
                                this.f312344q = hVar.k();
                            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                this.f312336f |= 1;
                                this.f312337g = hVar.k();
                            case 98:
                                int i17 = (c16 == true ? 1 : 0) & 256;
                                c16 = c16;
                                if (i17 != 256) {
                                    this.f312345r = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0100';
                                }
                                this.f312345r.add(hVar.g(l1.A, lVar));
                            case 104:
                                int i18 = (c16 == true ? 1 : 0) & 512;
                                c16 = c16;
                                if (i18 != 512) {
                                    this.f312346s = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0200';
                                }
                                this.f312346s.add(Integer.valueOf(hVar.k()));
                            case 106:
                                int iD = hVar.d(hVar.k());
                                int i19 = (c16 == true ? 1 : 0) & 512;
                                c16 = c16;
                                if (i19 != 512) {
                                    c16 = c16;
                                    if (hVar.b() > 0) {
                                        this.f312346s = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | '\u0200';
                                    }
                                }
                                while (hVar.b() > 0) {
                                    this.f312346s.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD);
                            case 248:
                                int i26 = (c16 == true ? 1 : 0) & 8192;
                                c16 = c16;
                                if (i26 != 8192) {
                                    this.f312351x = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u2000';
                                }
                                this.f312351x.add(Integer.valueOf(hVar.k()));
                            case 250:
                                int iD2 = hVar.d(hVar.k());
                                int i27 = (c16 == true ? 1 : 0) & 8192;
                                c16 = c16;
                                if (i27 != 8192) {
                                    c16 = c16;
                                    if (hVar.b() > 0) {
                                        this.f312351x = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | '\u2000';
                                    }
                                }
                                while (hVar.b() > 0) {
                                    this.f312351x.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD2);
                            default:
                                J2 = j(hVar, jVarJ, lVar, iN);
                                if (J2 == 0) {
                                    z16 = true;
                                }
                        }
                    } catch (uj5.z e16) {
                        e16.f373541d = this;
                        throw e16;
                    } catch (IOException e17) {
                        uj5.z zVar = new uj5.z(e17.getMessage());
                        zVar.f373541d = this;
                        throw zVar;
                    }
                } catch (Throwable th6) {
                    if (((c16 == true ? 1 : 0) & 32) == 32) {
                        this.f312342o = Collections.unmodifiableList(this.f312342o);
                    }
                    if (((c16 == true ? 1 : 0) & 256) == J2) {
                        this.f312345r = Collections.unmodifiableList(this.f312345r);
                    }
                    if (((c16 == true ? 1 : 0) & 512) == 512) {
                        this.f312346s = Collections.unmodifiableList(this.f312346s);
                    }
                    if (((c16 == true ? 1 : 0) & 8192) == 8192) {
                        this.f312351x = Collections.unmodifiableList(this.f312351x);
                    }
                    try {
                        jVarJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th7) {
                        this.f312335e = fVarM.c();
                        throw th7;
                    }
                    this.f312335e = fVarM.c();
                    h();
                    throw th6;
                }
            } else {
                if (((c16 == true ? 1 : 0) & 32) == 32) {
                    this.f312342o = Collections.unmodifiableList(this.f312342o);
                }
                if (((c16 == true ? 1 : 0) & 256) == 256) {
                    this.f312345r = Collections.unmodifiableList(this.f312345r);
                }
                if (((c16 == true ? 1 : 0) & 512) == 512) {
                    this.f312346s = Collections.unmodifiableList(this.f312346s);
                }
                if (((c16 == true ? 1 : 0) & 8192) == 8192) {
                    this.f312351x = Collections.unmodifiableList(this.f312351x);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused2) {
                } catch (Throwable th8) {
                    this.f312335e = fVarM.c();
                    throw th8;
                }
                this.f312335e = fVarM.c();
                h();
                return;
            }
        }
    }
}
