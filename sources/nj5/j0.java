package nj5;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class j0 extends uj5.s {
    public static final j0 A;
    public static final uj5.j0 B = new h0();

    /* renamed from: e */
    public final uj5.g f312099e;

    /* renamed from: f */
    public int f312100f;

    /* renamed from: g */
    public int f312101g;

    /* renamed from: h */
    public int f312102h;

    /* renamed from: i */
    public int f312103i;

    /* renamed from: m */
    public l1 f312104m;

    /* renamed from: n */
    public int f312105n;

    /* renamed from: o */
    public List f312106o;

    /* renamed from: p */
    public l1 f312107p;

    /* renamed from: q */
    public int f312108q;

    /* renamed from: r */
    public List f312109r;

    /* renamed from: s */
    public List f312110s;

    /* renamed from: t */
    public int f312111t;

    /* renamed from: u */
    public List f312112u;

    /* renamed from: v */
    public v1 f312113v;

    /* renamed from: w */
    public List f312114w;

    /* renamed from: x */
    public u f312115x;

    /* renamed from: y */
    public byte f312116y;

    /* renamed from: z */
    public int f312117z;

    static {
        j0 j0Var = new j0(true);
        A = j0Var;
        j0Var.l();
    }

    public j0(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312111t = -1;
        this.f312116y = (byte) -1;
        this.f312117z = -1;
        this.f312099e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312100f & 2) == 2) {
            jVar.m(1, this.f312102h);
        }
        if ((this.f312100f & 4) == 4) {
            jVar.m(2, this.f312103i);
        }
        if ((this.f312100f & 8) == 8) {
            jVar.o(3, this.f312104m);
        }
        for (int i16 = 0; i16 < this.f312106o.size(); i16++) {
            jVar.o(4, (uj5.h0) this.f312106o.get(i16));
        }
        if ((this.f312100f & 32) == 32) {
            jVar.o(5, this.f312107p);
        }
        for (int i17 = 0; i17 < this.f312112u.size(); i17++) {
            jVar.o(6, (uj5.h0) this.f312112u.get(i17));
        }
        if ((this.f312100f & 16) == 16) {
            jVar.m(7, this.f312105n);
        }
        if ((this.f312100f & 64) == 64) {
            jVar.m(8, this.f312108q);
        }
        if ((this.f312100f & 1) == 1) {
            jVar.m(9, this.f312101g);
        }
        for (int i18 = 0; i18 < this.f312109r.size(); i18++) {
            jVar.o(10, (uj5.h0) this.f312109r.get(i18));
        }
        if (this.f312110s.size() > 0) {
            jVar.v(90);
            jVar.v(this.f312111t);
        }
        for (int i19 = 0; i19 < this.f312110s.size(); i19++) {
            jVar.n(((Integer) this.f312110s.get(i19)).intValue());
        }
        if ((this.f312100f & 128) == 128) {
            jVar.o(30, this.f312113v);
        }
        for (int i26 = 0; i26 < this.f312114w.size(); i26++) {
            jVar.m(31, ((Integer) this.f312114w.get(i26)).intValue());
        }
        if ((this.f312100f & 256) == 256) {
            jVar.o(32, this.f312115x);
        }
        rVarI.a(19000, jVar);
        jVar.r(this.f312099e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return A;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312117z;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312100f & 2) == 2 ? uj5.j.b(1, this.f312102h) + 0 : 0;
        if ((this.f312100f & 4) == 4) {
            iB += uj5.j.b(2, this.f312103i);
        }
        if ((this.f312100f & 8) == 8) {
            iB += uj5.j.d(3, this.f312104m);
        }
        for (int i17 = 0; i17 < this.f312106o.size(); i17++) {
            iB += uj5.j.d(4, (uj5.h0) this.f312106o.get(i17));
        }
        if ((this.f312100f & 32) == 32) {
            iB += uj5.j.d(5, this.f312107p);
        }
        for (int i18 = 0; i18 < this.f312112u.size(); i18++) {
            iB += uj5.j.d(6, (uj5.h0) this.f312112u.get(i18));
        }
        if ((this.f312100f & 16) == 16) {
            iB += uj5.j.b(7, this.f312105n);
        }
        if ((this.f312100f & 64) == 64) {
            iB += uj5.j.b(8, this.f312108q);
        }
        if ((this.f312100f & 1) == 1) {
            iB += uj5.j.b(9, this.f312101g);
        }
        for (int i19 = 0; i19 < this.f312109r.size(); i19++) {
            iB += uj5.j.d(10, (uj5.h0) this.f312109r.get(i19));
        }
        int iC = 0;
        for (int i26 = 0; i26 < this.f312110s.size(); i26++) {
            iC += uj5.j.c(((Integer) this.f312110s.get(i26)).intValue());
        }
        int iD = iB + iC;
        if (!this.f312110s.isEmpty()) {
            iD = iD + 1 + uj5.j.c(iC);
        }
        this.f312111t = iC;
        if ((this.f312100f & 128) == 128) {
            iD += uj5.j.d(30, this.f312113v);
        }
        int iC2 = 0;
        for (int i27 = 0; i27 < this.f312114w.size(); i27++) {
            iC2 += uj5.j.c(((Integer) this.f312114w.get(i27)).intValue());
        }
        int size = iD + iC2 + (this.f312114w.size() * 2);
        if ((this.f312100f & 256) == 256) {
            size += uj5.j.d(32, this.f312115x);
        }
        int iE = size + e() + this.f312099e.size();
        this.f312117z = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312116y;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        int i16 = this.f312100f;
        if (!((i16 & 4) == 4)) {
            this.f312116y = (byte) 0;
            return false;
        }
        if (((i16 & 8) == 8) && !this.f312104m.isInitialized()) {
            this.f312116y = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < this.f312106o.size(); i17++) {
            if (!((s1) this.f312106o.get(i17)).isInitialized()) {
                this.f312116y = (byte) 0;
                return false;
            }
        }
        if (((this.f312100f & 32) == 32) && !this.f312107p.isInitialized()) {
            this.f312116y = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < this.f312109r.size(); i18++) {
            if (!((l1) this.f312109r.get(i18)).isInitialized()) {
                this.f312116y = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < this.f312112u.size(); i19++) {
            if (!((y1) this.f312112u.get(i19)).isInitialized()) {
                this.f312116y = (byte) 0;
                return false;
            }
        }
        if (((this.f312100f & 128) == 128) && !this.f312113v.isInitialized()) {
            this.f312116y = (byte) 0;
            return false;
        }
        if (((this.f312100f & 256) == 256) && !this.f312115x.isInitialized()) {
            this.f312116y = (byte) 0;
            return false;
        }
        if (d()) {
            this.f312116y = (byte) 1;
            return true;
        }
        this.f312116y = (byte) 0;
        return false;
    }

    public final void l() {
        this.f312101g = 6;
        this.f312102h = 6;
        this.f312103i = 0;
        l1 l1Var = l1.f312154z;
        this.f312104m = l1Var;
        this.f312105n = 0;
        this.f312106o = Collections.emptyList();
        this.f312107p = l1Var;
        this.f312108q = 0;
        this.f312109r = Collections.emptyList();
        this.f312110s = Collections.emptyList();
        this.f312112u = Collections.emptyList();
        this.f312113v = v1.f312357m;
        this.f312114w = Collections.emptyList();
        this.f312115x = u.f312329h;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new i0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        i0 i0Var = new i0();
        i0Var.e(this);
        return i0Var;
    }

    public j0(boolean z16) {
        this.f312111t = -1;
        this.f312116y = (byte) -1;
        this.f312117z = -1;
        this.f312099e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    public j0(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312111t = -1;
        this.f312116y = (byte) -1;
        this.f312117z = -1;
        l();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        char c16 = 0;
        while (true) {
            ?? J2 = 1024;
            if (!z16) {
                try {
                    try {
                        int iN = hVar.n();
                        k1 k1VarM = null;
                        t tVar = null;
                        u1 u1VarD = null;
                        k1 k1VarM2 = null;
                        switch (iN) {
                            case 0:
                                z16 = true;
                            case 8:
                                this.f312100f |= 2;
                                this.f312102h = hVar.k();
                            case 16:
                                this.f312100f |= 4;
                                this.f312103i = hVar.k();
                            case 26:
                                if ((this.f312100f & 8) == 8) {
                                    l1 l1Var = this.f312104m;
                                    l1Var.getClass();
                                    k1VarM = l1.m(l1Var);
                                }
                                l1 l1Var2 = (l1) hVar.g(l1.A, lVar);
                                this.f312104m = l1Var2;
                                if (k1VarM != null) {
                                    k1VarM.b(l1Var2);
                                    this.f312104m = k1VarM.d();
                                }
                                this.f312100f |= 8;
                            case 34:
                                int i16 = (c16 == true ? 1 : 0) & 32;
                                c16 = c16;
                                if (i16 != 32) {
                                    this.f312106o = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | ' ';
                                }
                                this.f312106o.add(hVar.g(s1.f312300t, lVar));
                            case 42:
                                if ((this.f312100f & 32) == 32) {
                                    l1 l1Var3 = this.f312107p;
                                    l1Var3.getClass();
                                    k1VarM2 = l1.m(l1Var3);
                                }
                                l1 l1Var4 = (l1) hVar.g(l1.A, lVar);
                                this.f312107p = l1Var4;
                                if (k1VarM2 != null) {
                                    k1VarM2.b(l1Var4);
                                    this.f312107p = k1VarM2.d();
                                }
                                this.f312100f |= 32;
                            case 50:
                                int i17 = (c16 == true ? 1 : 0) & 1024;
                                c16 = c16;
                                if (i17 != 1024) {
                                    this.f312112u = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0400';
                                }
                                this.f312112u.add(hVar.g(y1.f312394s, lVar));
                            case 56:
                                this.f312100f |= 16;
                                this.f312105n = hVar.k();
                            case 64:
                                this.f312100f |= 64;
                                this.f312108q = hVar.k();
                            case 72:
                                this.f312100f |= 1;
                                this.f312101g = hVar.k();
                            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                int i18 = (c16 == true ? 1 : 0) & 256;
                                c16 = c16;
                                if (i18 != 256) {
                                    this.f312109r = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0100';
                                }
                                this.f312109r.add(hVar.g(l1.A, lVar));
                            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                int i19 = (c16 == true ? 1 : 0) & 512;
                                c16 = c16;
                                if (i19 != 512) {
                                    this.f312110s = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0200';
                                }
                                this.f312110s.add(Integer.valueOf(hVar.k()));
                            case 90:
                                int iD = hVar.d(hVar.k());
                                int i26 = (c16 == true ? 1 : 0) & 512;
                                c16 = c16;
                                if (i26 != 512) {
                                    c16 = c16;
                                    if (hVar.b() > 0) {
                                        this.f312110s = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | '\u0200';
                                    }
                                }
                                while (hVar.b() > 0) {
                                    this.f312110s.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD);
                            case 242:
                                if ((this.f312100f & 128) == 128) {
                                    v1 v1Var = this.f312113v;
                                    v1Var.getClass();
                                    u1VarD = v1.d(v1Var);
                                }
                                v1 v1Var2 = (v1) hVar.g(v1.f312358n, lVar);
                                this.f312113v = v1Var2;
                                if (u1VarD != null) {
                                    u1VarD.d(v1Var2);
                                    this.f312113v = u1VarD.c();
                                }
                                this.f312100f |= 128;
                            case 248:
                                int i27 = (c16 == true ? 1 : 0) & 4096;
                                c16 = c16;
                                if (i27 != 4096) {
                                    this.f312114w = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u1000';
                                }
                                this.f312114w.add(Integer.valueOf(hVar.k()));
                            case 250:
                                int iD2 = hVar.d(hVar.k());
                                int i28 = (c16 == true ? 1 : 0) & 4096;
                                c16 = c16;
                                if (i28 != 4096) {
                                    c16 = c16;
                                    if (hVar.b() > 0) {
                                        this.f312114w = new ArrayList();
                                        c16 = (c16 == true ? 1 : 0) | '\u1000';
                                    }
                                }
                                while (hVar.b() > 0) {
                                    this.f312114w.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD2);
                            case CdnLogic.kAppTypeFestivalVideo /* 258 */:
                                if ((this.f312100f & 256) == 256) {
                                    u uVar = this.f312115x;
                                    uVar.getClass();
                                    tVar = new t();
                                    tVar.d(uVar);
                                }
                                u uVar2 = (u) hVar.g(u.f312330i, lVar);
                                this.f312115x = uVar2;
                                if (tVar != null) {
                                    tVar.d(uVar2);
                                    this.f312115x = tVar.c();
                                }
                                this.f312100f |= 256;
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
                        this.f312106o = Collections.unmodifiableList(this.f312106o);
                    }
                    if (((c16 == true ? 1 : 0) & 1024) == J2) {
                        this.f312112u = Collections.unmodifiableList(this.f312112u);
                    }
                    if (((c16 == true ? 1 : 0) & 256) == 256) {
                        this.f312109r = Collections.unmodifiableList(this.f312109r);
                    }
                    if (((c16 == true ? 1 : 0) & 512) == 512) {
                        this.f312110s = Collections.unmodifiableList(this.f312110s);
                    }
                    if (((c16 == true ? 1 : 0) & 4096) == 4096) {
                        this.f312114w = Collections.unmodifiableList(this.f312114w);
                    }
                    try {
                        jVarJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th7) {
                        this.f312099e = fVarM.c();
                        throw th7;
                    }
                    this.f312099e = fVarM.c();
                    h();
                    throw th6;
                }
            } else {
                if (((c16 == true ? 1 : 0) & 32) == 32) {
                    this.f312106o = Collections.unmodifiableList(this.f312106o);
                }
                if (((c16 == true ? 1 : 0) & 1024) == 1024) {
                    this.f312112u = Collections.unmodifiableList(this.f312112u);
                }
                if (((c16 == true ? 1 : 0) & 256) == 256) {
                    this.f312109r = Collections.unmodifiableList(this.f312109r);
                }
                if (((c16 == true ? 1 : 0) & 512) == 512) {
                    this.f312110s = Collections.unmodifiableList(this.f312110s);
                }
                if (((c16 == true ? 1 : 0) & 4096) == 4096) {
                    this.f312114w = Collections.unmodifiableList(this.f312114w);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused2) {
                } catch (Throwable th8) {
                    this.f312099e = fVarM.c();
                    throw th8;
                }
                this.f312099e = fVarM.c();
                h();
                return;
            }
        }
    }
}
