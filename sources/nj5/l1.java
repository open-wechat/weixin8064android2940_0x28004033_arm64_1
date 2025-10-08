package nj5;

import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class l1 extends uj5.s {
    public static final uj5.j0 A = new f1();

    /* renamed from: z, reason: collision with root package name */
    public static final l1 f312154z;

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f312155e;

    /* renamed from: f, reason: collision with root package name */
    public int f312156f;

    /* renamed from: g, reason: collision with root package name */
    public List f312157g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f312158h;

    /* renamed from: i, reason: collision with root package name */
    public int f312159i;

    /* renamed from: m, reason: collision with root package name */
    public l1 f312160m;

    /* renamed from: n, reason: collision with root package name */
    public int f312161n;

    /* renamed from: o, reason: collision with root package name */
    public int f312162o;

    /* renamed from: p, reason: collision with root package name */
    public int f312163p;

    /* renamed from: q, reason: collision with root package name */
    public int f312164q;

    /* renamed from: r, reason: collision with root package name */
    public int f312165r;

    /* renamed from: s, reason: collision with root package name */
    public l1 f312166s;

    /* renamed from: t, reason: collision with root package name */
    public int f312167t;

    /* renamed from: u, reason: collision with root package name */
    public l1 f312168u;

    /* renamed from: v, reason: collision with root package name */
    public int f312169v;

    /* renamed from: w, reason: collision with root package name */
    public int f312170w;

    /* renamed from: x, reason: collision with root package name */
    public byte f312171x;

    /* renamed from: y, reason: collision with root package name */
    public int f312172y;

    static {
        l1 l1Var = new l1(true);
        f312154z = l1Var;
        l1Var.l();
    }

    public l1(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312171x = (byte) -1;
        this.f312172y = -1;
        this.f312155e = qVar.f373507d;
    }

    public static k1 m(l1 l1Var) {
        k1 k1Var = new k1();
        k1Var.b(l1Var);
        return k1Var;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312156f & 4096) == 4096) {
            jVar.m(1, this.f312170w);
        }
        for (int i16 = 0; i16 < this.f312157g.size(); i16++) {
            jVar.o(2, (uj5.h0) this.f312157g.get(i16));
        }
        if ((this.f312156f & 1) == 1) {
            boolean z16 = this.f312158h;
            jVar.x(3, 0);
            jVar.q(z16 ? 1 : 0);
        }
        if ((this.f312156f & 2) == 2) {
            jVar.m(4, this.f312159i);
        }
        if ((this.f312156f & 4) == 4) {
            jVar.o(5, this.f312160m);
        }
        if ((this.f312156f & 16) == 16) {
            jVar.m(6, this.f312162o);
        }
        if ((this.f312156f & 32) == 32) {
            jVar.m(7, this.f312163p);
        }
        if ((this.f312156f & 8) == 8) {
            jVar.m(8, this.f312161n);
        }
        if ((this.f312156f & 64) == 64) {
            jVar.m(9, this.f312164q);
        }
        if ((this.f312156f & 256) == 256) {
            jVar.o(10, this.f312166s);
        }
        if ((this.f312156f & 512) == 512) {
            jVar.m(11, this.f312167t);
        }
        if ((this.f312156f & 128) == 128) {
            jVar.m(12, this.f312165r);
        }
        if ((this.f312156f & 1024) == 1024) {
            jVar.o(13, this.f312168u);
        }
        if ((this.f312156f & 2048) == 2048) {
            jVar.m(14, this.f312169v);
        }
        rVarI.a(200, jVar);
        jVar.r(this.f312155e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312154z;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312172y;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312156f & 4096) == 4096 ? uj5.j.b(1, this.f312170w) + 0 : 0;
        for (int i17 = 0; i17 < this.f312157g.size(); i17++) {
            iB += uj5.j.d(2, (uj5.h0) this.f312157g.get(i17));
        }
        if ((this.f312156f & 1) == 1) {
            iB += uj5.j.h(3) + 1;
        }
        if ((this.f312156f & 2) == 2) {
            iB += uj5.j.b(4, this.f312159i);
        }
        if ((this.f312156f & 4) == 4) {
            iB += uj5.j.d(5, this.f312160m);
        }
        if ((this.f312156f & 16) == 16) {
            iB += uj5.j.b(6, this.f312162o);
        }
        if ((this.f312156f & 32) == 32) {
            iB += uj5.j.b(7, this.f312163p);
        }
        if ((this.f312156f & 8) == 8) {
            iB += uj5.j.b(8, this.f312161n);
        }
        if ((this.f312156f & 64) == 64) {
            iB += uj5.j.b(9, this.f312164q);
        }
        if ((this.f312156f & 256) == 256) {
            iB += uj5.j.d(10, this.f312166s);
        }
        if ((this.f312156f & 512) == 512) {
            iB += uj5.j.b(11, this.f312167t);
        }
        if ((this.f312156f & 128) == 128) {
            iB += uj5.j.b(12, this.f312165r);
        }
        if ((this.f312156f & 1024) == 1024) {
            iB += uj5.j.d(13, this.f312168u);
        }
        if ((this.f312156f & 2048) == 2048) {
            iB += uj5.j.b(14, this.f312169v);
        }
        int iE = iB + e() + this.f312155e.size();
        this.f312172y = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312171x;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312157g.size(); i16++) {
            if (!((j1) this.f312157g.get(i16)).isInitialized()) {
                this.f312171x = (byte) 0;
                return false;
            }
        }
        if (((this.f312156f & 4) == 4) && !this.f312160m.isInitialized()) {
            this.f312171x = (byte) 0;
            return false;
        }
        if (((this.f312156f & 256) == 256) && !this.f312166s.isInitialized()) {
            this.f312171x = (byte) 0;
            return false;
        }
        if (((this.f312156f & 1024) == 1024) && !this.f312168u.isInitialized()) {
            this.f312171x = (byte) 0;
            return false;
        }
        if (d()) {
            this.f312171x = (byte) 1;
            return true;
        }
        this.f312171x = (byte) 0;
        return false;
    }

    public final void l() {
        this.f312157g = Collections.emptyList();
        this.f312158h = false;
        this.f312159i = 0;
        l1 l1Var = f312154z;
        this.f312160m = l1Var;
        this.f312161n = 0;
        this.f312162o = 0;
        this.f312163p = 0;
        this.f312164q = 0;
        this.f312165r = 0;
        this.f312166s = l1Var;
        this.f312167t = 0;
        this.f312168u = l1Var;
        this.f312169v = 0;
        this.f312170w = 0;
    }

    public k1 n() {
        return m(this);
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new k1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        return m(this);
    }

    public l1(boolean z16) {
        this.f312171x = (byte) -1;
        this.f312172y = -1;
        this.f312155e = uj5.g.f373453d;
    }

    public l1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312171x = (byte) -1;
        this.f312172y = -1;
        l();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    uj5.j0 j0Var = A;
                    k1 k1VarM = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.f312156f |= 4096;
                            this.f312170w = hVar.k();
                            continue;
                        case 18:
                            if (!(z17 & true)) {
                                this.f312157g = new ArrayList();
                                z17 |= true;
                            }
                            this.f312157g.add(hVar.g(j1.f312119o, lVar));
                            continue;
                        case 24:
                            this.f312156f |= 1;
                            this.f312158h = hVar.l() != 0;
                            continue;
                        case 32:
                            this.f312156f |= 2;
                            this.f312159i = hVar.k();
                            continue;
                        case 42:
                            if ((this.f312156f & 4) == 4) {
                                l1 l1Var = this.f312160m;
                                l1Var.getClass();
                                k1VarM = m(l1Var);
                            }
                            l1 l1Var2 = (l1) hVar.g(j0Var, lVar);
                            this.f312160m = l1Var2;
                            if (k1VarM != null) {
                                k1VarM.b(l1Var2);
                                this.f312160m = k1VarM.d();
                            }
                            this.f312156f |= 4;
                            continue;
                        case 48:
                            this.f312156f |= 16;
                            this.f312162o = hVar.k();
                            continue;
                        case 56:
                            this.f312156f |= 32;
                            this.f312163p = hVar.k();
                            continue;
                        case 64:
                            this.f312156f |= 8;
                            this.f312161n = hVar.k();
                            continue;
                        case 72:
                            this.f312156f |= 64;
                            this.f312164q = hVar.k();
                            continue;
                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                            if ((this.f312156f & 256) == 256) {
                                l1 l1Var3 = this.f312166s;
                                l1Var3.getClass();
                                k1VarM = m(l1Var3);
                            }
                            l1 l1Var4 = (l1) hVar.g(j0Var, lVar);
                            this.f312166s = l1Var4;
                            if (k1VarM != null) {
                                k1VarM.b(l1Var4);
                                this.f312166s = k1VarM.d();
                            }
                            this.f312156f |= 256;
                            continue;
                        case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                            this.f312156f |= 512;
                            this.f312167t = hVar.k();
                            continue;
                        case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                            this.f312156f |= 128;
                            this.f312165r = hVar.k();
                            continue;
                        case 106:
                            if ((this.f312156f & 1024) == 1024) {
                                l1 l1Var5 = this.f312168u;
                                l1Var5.getClass();
                                k1VarM = m(l1Var5);
                            }
                            l1 l1Var6 = (l1) hVar.g(j0Var, lVar);
                            this.f312168u = l1Var6;
                            if (k1VarM != null) {
                                k1VarM.b(l1Var6);
                                this.f312168u = k1VarM.d();
                            }
                            this.f312156f |= 1024;
                            continue;
                        case 112:
                            this.f312156f |= 2048;
                            this.f312169v = hVar.k();
                            continue;
                        default:
                            if (!j(hVar, jVarJ, lVar, iN)) {
                                break;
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
                if (z17 & true) {
                    this.f312157g = Collections.unmodifiableList(this.f312157g);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312155e = fVarM.c();
                    throw th7;
                }
                this.f312155e = fVarM.c();
                h();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f312157g = Collections.unmodifiableList(this.f312157g);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312155e = fVarM.c();
            throw th8;
        }
        this.f312155e = fVarM.c();
        h();
    }
}
