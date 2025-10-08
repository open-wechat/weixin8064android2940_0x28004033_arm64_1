package nj5;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o extends uj5.s {
    public static final o Q;
    public static final uj5.j0 R = new l();
    public List A;
    public int B;
    public int C;
    public l1 D;
    public int E;
    public List F;
    public int G;
    public List H;
    public List I;

    /* renamed from: J */
    public int f312213J;
    public v1 K;
    public List L;
    public g2 M;
    public byte N;
    public int P;

    /* renamed from: e */
    public final uj5.g f312214e;

    /* renamed from: f */
    public int f312215f;

    /* renamed from: g */
    public int f312216g;

    /* renamed from: h */
    public int f312217h;

    /* renamed from: i */
    public int f312218i;

    /* renamed from: m */
    public List f312219m;

    /* renamed from: n */
    public List f312220n;

    /* renamed from: o */
    public List f312221o;

    /* renamed from: p */
    public int f312222p;

    /* renamed from: q */
    public List f312223q;

    /* renamed from: r */
    public int f312224r;

    /* renamed from: s */
    public List f312225s;

    /* renamed from: t */
    public List f312226t;

    /* renamed from: u */
    public int f312227u;

    /* renamed from: v */
    public List f312228v;

    /* renamed from: w */
    public List f312229w;

    /* renamed from: x */
    public List f312230x;

    /* renamed from: y */
    public List f312231y;

    /* renamed from: z */
    public List f312232z;

    static {
        o oVar = new o(true);
        Q = oVar;
        oVar.l();
    }

    public o(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312222p = -1;
        this.f312224r = -1;
        this.f312227u = -1;
        this.B = -1;
        this.G = -1;
        this.f312213J = -1;
        this.N = (byte) -1;
        this.P = -1;
        this.f312214e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312215f & 1) == 1) {
            jVar.m(1, this.f312216g);
        }
        if (this.f312221o.size() > 0) {
            jVar.v(18);
            jVar.v(this.f312222p);
        }
        for (int i16 = 0; i16 < this.f312221o.size(); i16++) {
            jVar.n(((Integer) this.f312221o.get(i16)).intValue());
        }
        if ((this.f312215f & 2) == 2) {
            jVar.m(3, this.f312217h);
        }
        if ((this.f312215f & 4) == 4) {
            jVar.m(4, this.f312218i);
        }
        for (int i17 = 0; i17 < this.f312219m.size(); i17++) {
            jVar.o(5, (uj5.h0) this.f312219m.get(i17));
        }
        for (int i18 = 0; i18 < this.f312220n.size(); i18++) {
            jVar.o(6, (uj5.h0) this.f312220n.get(i18));
        }
        if (this.f312223q.size() > 0) {
            jVar.v(58);
            jVar.v(this.f312224r);
        }
        for (int i19 = 0; i19 < this.f312223q.size(); i19++) {
            jVar.n(((Integer) this.f312223q.get(i19)).intValue());
        }
        for (int i26 = 0; i26 < this.f312228v.size(); i26++) {
            jVar.o(8, (uj5.h0) this.f312228v.get(i26));
        }
        for (int i27 = 0; i27 < this.f312229w.size(); i27++) {
            jVar.o(9, (uj5.h0) this.f312229w.get(i27));
        }
        for (int i28 = 0; i28 < this.f312230x.size(); i28++) {
            jVar.o(10, (uj5.h0) this.f312230x.get(i28));
        }
        for (int i29 = 0; i29 < this.f312231y.size(); i29++) {
            jVar.o(11, (uj5.h0) this.f312231y.get(i29));
        }
        for (int i36 = 0; i36 < this.f312232z.size(); i36++) {
            jVar.o(13, (uj5.h0) this.f312232z.get(i36));
        }
        if (this.A.size() > 0) {
            jVar.v(130);
            jVar.v(this.B);
        }
        for (int i37 = 0; i37 < this.A.size(); i37++) {
            jVar.n(((Integer) this.A.get(i37)).intValue());
        }
        if ((this.f312215f & 8) == 8) {
            jVar.m(17, this.C);
        }
        if ((this.f312215f & 16) == 16) {
            jVar.o(18, this.D);
        }
        if ((this.f312215f & 32) == 32) {
            jVar.m(19, this.E);
        }
        for (int i38 = 0; i38 < this.f312225s.size(); i38++) {
            jVar.o(20, (uj5.h0) this.f312225s.get(i38));
        }
        if (this.f312226t.size() > 0) {
            jVar.v(170);
            jVar.v(this.f312227u);
        }
        for (int i39 = 0; i39 < this.f312226t.size(); i39++) {
            jVar.n(((Integer) this.f312226t.get(i39)).intValue());
        }
        if (this.F.size() > 0) {
            jVar.v(178);
            jVar.v(this.G);
        }
        for (int i46 = 0; i46 < this.F.size(); i46++) {
            jVar.n(((Integer) this.F.get(i46)).intValue());
        }
        for (int i47 = 0; i47 < this.H.size(); i47++) {
            jVar.o(23, (uj5.h0) this.H.get(i47));
        }
        if (this.I.size() > 0) {
            jVar.v(194);
            jVar.v(this.f312213J);
        }
        for (int i48 = 0; i48 < this.I.size(); i48++) {
            jVar.n(((Integer) this.I.get(i48)).intValue());
        }
        if ((this.f312215f & 64) == 64) {
            jVar.o(30, this.K);
        }
        for (int i49 = 0; i49 < this.L.size(); i49++) {
            jVar.m(31, ((Integer) this.L.get(i49)).intValue());
        }
        if ((this.f312215f & 128) == 128) {
            jVar.o(32, this.M);
        }
        rVarI.a(19000, jVar);
        jVar.r(this.f312214e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return Q;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.P;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312215f & 1) == 1 ? uj5.j.b(1, this.f312216g) + 0 : 0;
        int iC = 0;
        for (int i17 = 0; i17 < this.f312221o.size(); i17++) {
            iC += uj5.j.c(((Integer) this.f312221o.get(i17)).intValue());
        }
        int iD = iB + iC;
        if (!this.f312221o.isEmpty()) {
            iD = iD + 1 + uj5.j.c(iC);
        }
        this.f312222p = iC;
        if ((this.f312215f & 2) == 2) {
            iD += uj5.j.b(3, this.f312217h);
        }
        if ((this.f312215f & 4) == 4) {
            iD += uj5.j.b(4, this.f312218i);
        }
        for (int i18 = 0; i18 < this.f312219m.size(); i18++) {
            iD += uj5.j.d(5, (uj5.h0) this.f312219m.get(i18));
        }
        for (int i19 = 0; i19 < this.f312220n.size(); i19++) {
            iD += uj5.j.d(6, (uj5.h0) this.f312220n.get(i19));
        }
        int iC2 = 0;
        for (int i26 = 0; i26 < this.f312223q.size(); i26++) {
            iC2 += uj5.j.c(((Integer) this.f312223q.get(i26)).intValue());
        }
        int iD2 = iD + iC2;
        if (!this.f312223q.isEmpty()) {
            iD2 = iD2 + 1 + uj5.j.c(iC2);
        }
        this.f312224r = iC2;
        for (int i27 = 0; i27 < this.f312228v.size(); i27++) {
            iD2 += uj5.j.d(8, (uj5.h0) this.f312228v.get(i27));
        }
        for (int i28 = 0; i28 < this.f312229w.size(); i28++) {
            iD2 += uj5.j.d(9, (uj5.h0) this.f312229w.get(i28));
        }
        for (int i29 = 0; i29 < this.f312230x.size(); i29++) {
            iD2 += uj5.j.d(10, (uj5.h0) this.f312230x.get(i29));
        }
        for (int i36 = 0; i36 < this.f312231y.size(); i36++) {
            iD2 += uj5.j.d(11, (uj5.h0) this.f312231y.get(i36));
        }
        for (int i37 = 0; i37 < this.f312232z.size(); i37++) {
            iD2 += uj5.j.d(13, (uj5.h0) this.f312232z.get(i37));
        }
        int iC3 = 0;
        for (int i38 = 0; i38 < this.A.size(); i38++) {
            iC3 += uj5.j.c(((Integer) this.A.get(i38)).intValue());
        }
        int iD3 = iD2 + iC3;
        if (!this.A.isEmpty()) {
            iD3 = iD3 + 2 + uj5.j.c(iC3);
        }
        this.B = iC3;
        if ((this.f312215f & 8) == 8) {
            iD3 += uj5.j.b(17, this.C);
        }
        if ((this.f312215f & 16) == 16) {
            iD3 += uj5.j.d(18, this.D);
        }
        if ((this.f312215f & 32) == 32) {
            iD3 += uj5.j.b(19, this.E);
        }
        for (int i39 = 0; i39 < this.f312225s.size(); i39++) {
            iD3 += uj5.j.d(20, (uj5.h0) this.f312225s.get(i39));
        }
        int iC4 = 0;
        for (int i46 = 0; i46 < this.f312226t.size(); i46++) {
            iC4 += uj5.j.c(((Integer) this.f312226t.get(i46)).intValue());
        }
        int iC5 = iD3 + iC4;
        if (!this.f312226t.isEmpty()) {
            iC5 = iC5 + 2 + uj5.j.c(iC4);
        }
        this.f312227u = iC4;
        int iC6 = 0;
        for (int i47 = 0; i47 < this.F.size(); i47++) {
            iC6 += uj5.j.c(((Integer) this.F.get(i47)).intValue());
        }
        int iD4 = iC5 + iC6;
        if (!this.F.isEmpty()) {
            iD4 = iD4 + 2 + uj5.j.c(iC6);
        }
        this.G = iC6;
        for (int i48 = 0; i48 < this.H.size(); i48++) {
            iD4 += uj5.j.d(23, (uj5.h0) this.H.get(i48));
        }
        int iC7 = 0;
        for (int i49 = 0; i49 < this.I.size(); i49++) {
            iC7 += uj5.j.c(((Integer) this.I.get(i49)).intValue());
        }
        int iD5 = iD4 + iC7;
        if (!this.I.isEmpty()) {
            iD5 = iD5 + 2 + uj5.j.c(iC7);
        }
        this.f312213J = iC7;
        if ((this.f312215f & 64) == 64) {
            iD5 += uj5.j.d(30, this.K);
        }
        int iC8 = 0;
        for (int i56 = 0; i56 < this.L.size(); i56++) {
            iC8 += uj5.j.c(((Integer) this.L.get(i56)).intValue());
        }
        int size = iD5 + iC8 + (this.L.size() * 2);
        if ((this.f312215f & 128) == 128) {
            size += uj5.j.d(32, this.M);
        }
        int iE = size + e() + this.f312214e.size();
        this.P = iE;
        return iE;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.N;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!((this.f312215f & 2) == 2)) {
            this.N = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312219m.size(); i16++) {
            if (!((s1) this.f312219m.get(i16)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f312220n.size(); i17++) {
            if (!((l1) this.f312220n.get(i17)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f312225s.size(); i18++) {
            if (!((l1) this.f312225s.get(i18)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < this.f312228v.size(); i19++) {
            if (!((r) this.f312228v.get(i19)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i26 = 0; i26 < this.f312229w.size(); i26++) {
            if (!((j0) this.f312229w.get(i26)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i27 = 0; i27 < this.f312230x.size(); i27++) {
            if (!((u0) this.f312230x.get(i27)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i28 = 0; i28 < this.f312231y.size(); i28++) {
            if (!((o1) this.f312231y.get(i28)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        for (int i29 = 0; i29 < this.f312232z.size(); i29++) {
            if (!((c0) this.f312232z.get(i29)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        if (((this.f312215f & 16) == 16) && !this.D.isInitialized()) {
            this.N = (byte) 0;
            return false;
        }
        for (int i36 = 0; i36 < this.H.size(); i36++) {
            if (!((l1) this.H.get(i36)).isInitialized()) {
                this.N = (byte) 0;
                return false;
            }
        }
        if (((this.f312215f & 64) == 64) && !this.K.isInitialized()) {
            this.N = (byte) 0;
            return false;
        }
        if (d()) {
            this.N = (byte) 1;
            return true;
        }
        this.N = (byte) 0;
        return false;
    }

    public final void l() {
        this.f312216g = 6;
        this.f312217h = 0;
        this.f312218i = 0;
        this.f312219m = Collections.emptyList();
        this.f312220n = Collections.emptyList();
        this.f312221o = Collections.emptyList();
        this.f312223q = Collections.emptyList();
        this.f312225s = Collections.emptyList();
        this.f312226t = Collections.emptyList();
        this.f312228v = Collections.emptyList();
        this.f312229w = Collections.emptyList();
        this.f312230x = Collections.emptyList();
        this.f312231y = Collections.emptyList();
        this.f312232z = Collections.emptyList();
        this.A = Collections.emptyList();
        this.C = 0;
        this.D = l1.f312154z;
        this.E = 0;
        this.F = Collections.emptyList();
        this.H = Collections.emptyList();
        this.I = Collections.emptyList();
        this.K = v1.f312357m;
        this.L = Collections.emptyList();
        this.M = g2.f312038h;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new m();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        m mVar = new m();
        mVar.e(this);
        return mVar;
    }

    public o(boolean z16) {
        this.f312222p = -1;
        this.f312224r = -1;
        this.f312227u = -1;
        this.B = -1;
        this.G = -1;
        this.f312213J = -1;
        this.N = (byte) -1;
        this.P = -1;
        this.f312214e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public o(uj5.h hVar, uj5.l lVar) {
        boolean z16;
        f2 f2Var;
        this.f312222p = -1;
        this.f312224r = -1;
        this.f312227u = -1;
        this.B = -1;
        this.G = -1;
        this.f312213J = -1;
        this.N = (byte) -1;
        this.P = -1;
        l();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z17 = false;
        char c16 = 0;
        while (!z17) {
            try {
                try {
                    int iN = hVar.n();
                    switch (iN) {
                        case 0:
                            z16 = true;
                            z17 = z16;
                            c16 = c16;
                        case 8:
                            z16 = true;
                            this.f312215f |= 1;
                            this.f312216g = hVar.f();
                            c16 = c16;
                        case 16:
                            int i16 = (c16 == true ? 1 : 0) & 32;
                            char c17 = c16;
                            if (i16 != 32) {
                                this.f312221o = new ArrayList();
                                c17 = (c16 == true ? 1 : 0) | ' ';
                            }
                            this.f312221o.add(Integer.valueOf(hVar.f()));
                            c16 = c17;
                            z16 = true;
                            c16 = c16;
                        case 18:
                            int iD = hVar.d(hVar.k());
                            int i17 = (c16 == true ? 1 : 0) & 32;
                            char c18 = c16;
                            if (i17 != 32) {
                                c18 = c16;
                                if (hVar.b() > 0) {
                                    this.f312221o = new ArrayList();
                                    c18 = (c16 == true ? 1 : 0) | ' ';
                                }
                            }
                            while (hVar.b() > 0) {
                                this.f312221o.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD);
                            c16 = c18;
                            z16 = true;
                            c16 = c16;
                        case 24:
                            this.f312215f |= 2;
                            this.f312217h = hVar.f();
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 32:
                            this.f312215f |= 4;
                            this.f312218i = hVar.f();
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 42:
                            int i18 = (c16 == true ? 1 : 0) & 8;
                            char c19 = c16;
                            if (i18 != 8) {
                                this.f312219m = new ArrayList();
                                c19 = (c16 == true ? 1 : 0) | '\b';
                            }
                            this.f312219m.add(hVar.g(s1.f312300t, lVar));
                            c16 = c19;
                            z16 = true;
                            c16 = c16;
                        case 50:
                            int i19 = (c16 == true ? 1 : 0) & 16;
                            char c26 = c16;
                            if (i19 != 16) {
                                this.f312220n = new ArrayList();
                                c26 = (c16 == true ? 1 : 0) | 16;
                            }
                            this.f312220n.add(hVar.g(l1.A, lVar));
                            c16 = c26;
                            z16 = true;
                            c16 = c16;
                        case 56:
                            int i26 = (c16 == true ? 1 : 0) & 64;
                            char c27 = c16;
                            if (i26 != 64) {
                                this.f312223q = new ArrayList();
                                c27 = (c16 == true ? 1 : 0) | '@';
                            }
                            this.f312223q.add(Integer.valueOf(hVar.f()));
                            c16 = c27;
                            z16 = true;
                            c16 = c16;
                        case 58:
                            int iD2 = hVar.d(hVar.k());
                            int i27 = (c16 == true ? 1 : 0) & 64;
                            char c28 = c16;
                            if (i27 != 64) {
                                c28 = c16;
                                if (hVar.b() > 0) {
                                    this.f312223q = new ArrayList();
                                    c28 = (c16 == true ? 1 : 0) | '@';
                                }
                            }
                            while (hVar.b() > 0) {
                                this.f312223q.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD2);
                            c16 = c28;
                            z16 = true;
                            c16 = c16;
                        case 66:
                            int i28 = (c16 == true ? 1 : 0) & 512;
                            char c29 = c16;
                            if (i28 != 512) {
                                this.f312228v = new ArrayList();
                                c29 = (c16 == true ? 1 : 0) | '\u0200';
                            }
                            this.f312228v.add(hVar.g(r.f312276p, lVar));
                            c16 = c29;
                            z16 = true;
                            c16 = c16;
                        case 74:
                            int i29 = (c16 == true ? 1 : 0) & 1024;
                            char c36 = c16;
                            if (i29 != 1024) {
                                this.f312229w = new ArrayList();
                                c36 = (c16 == true ? 1 : 0) | '\u0400';
                            }
                            this.f312229w.add(hVar.g(j0.B, lVar));
                            c16 = c36;
                            z16 = true;
                            c16 = c16;
                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                            int i36 = (c16 == true ? 1 : 0) & 2048;
                            char c37 = c16;
                            if (i36 != 2048) {
                                this.f312230x = new ArrayList();
                                c37 = (c16 == true ? 1 : 0) | '\u0800';
                            }
                            this.f312230x.add(hVar.g(u0.B, lVar));
                            c16 = c37;
                            z16 = true;
                            c16 = c16;
                        case 90:
                            int i37 = (c16 == true ? 1 : 0) & 4096;
                            char c38 = c16;
                            if (i37 != 4096) {
                                this.f312231y = new ArrayList();
                                c38 = (c16 == true ? 1 : 0) | '\u1000';
                            }
                            this.f312231y.add(hVar.g(o1.f312245v, lVar));
                            c16 = c38;
                            z16 = true;
                            c16 = c16;
                        case 106:
                            int i38 = (c16 == true ? 1 : 0) & 8192;
                            char c39 = c16;
                            if (i38 != 8192) {
                                this.f312232z = new ArrayList();
                                c39 = (c16 == true ? 1 : 0) | '\u2000';
                            }
                            this.f312232z.add(hVar.g(c0.f311949n, lVar));
                            c16 = c39;
                            z16 = true;
                            c16 = c16;
                        case 128:
                            int i39 = (c16 == true ? 1 : 0) & 16384;
                            char c46 = c16;
                            if (i39 != 16384) {
                                this.A = new ArrayList();
                                c46 = (c16 == true ? 1 : 0) | '\u4000';
                            }
                            this.A.add(Integer.valueOf(hVar.f()));
                            c16 = c46;
                            z16 = true;
                            c16 = c16;
                        case 130:
                            int iD3 = hVar.d(hVar.k());
                            int i46 = (c16 == true ? 1 : 0) & 16384;
                            char c47 = c16;
                            if (i46 != 16384) {
                                c47 = c16;
                                if (hVar.b() > 0) {
                                    this.A = new ArrayList();
                                    c47 = (c16 == true ? 1 : 0) | '\u4000';
                                }
                            }
                            while (hVar.b() > 0) {
                                this.A.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD3);
                            c16 = c47;
                            z16 = true;
                            c16 = c16;
                        case 136:
                            this.f312215f |= 8;
                            this.C = hVar.f();
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 146:
                            k1 k1VarN = (this.f312215f & 16) == 16 ? this.D.n() : null;
                            l1 l1Var = (l1) hVar.g(l1.A, lVar);
                            this.D = l1Var;
                            if (k1VarN != null) {
                                k1VarN.b(l1Var);
                                this.D = k1VarN.d();
                            }
                            this.f312215f |= 16;
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 152:
                            this.f312215f |= 32;
                            this.E = hVar.f();
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 162:
                            int i47 = (c16 == true ? 1 : 0) & 128;
                            char c48 = c16;
                            if (i47 != 128) {
                                this.f312225s = new ArrayList();
                                c48 = (c16 == true ? 1 : 0) | '\u0080';
                            }
                            this.f312225s.add(hVar.g(l1.A, lVar));
                            c16 = c48;
                            z16 = true;
                            c16 = c16;
                        case x61.r0.CTRL_INDEX /* 168 */:
                            int i48 = (c16 == true ? 1 : 0) & 256;
                            char c49 = c16;
                            if (i48 != 256) {
                                this.f312226t = new ArrayList();
                                c49 = (c16 == true ? 1 : 0) | '\u0100';
                            }
                            this.f312226t.add(Integer.valueOf(hVar.f()));
                            c16 = c49;
                            z16 = true;
                            c16 = c16;
                        case 170:
                            int iD4 = hVar.d(hVar.k());
                            int i49 = (c16 == true ? 1 : 0) & 256;
                            char c56 = c16;
                            if (i49 != 256) {
                                c56 = c16;
                                if (hVar.b() > 0) {
                                    this.f312226t = new ArrayList();
                                    c56 = (c16 == true ? 1 : 0) | '\u0100';
                                }
                            }
                            while (hVar.b() > 0) {
                                this.f312226t.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD4);
                            c16 = c56;
                            z16 = true;
                            c16 = c16;
                        case 176:
                            int i56 = (c16 == true ? 1 : 0) & 262144;
                            char c57 = c16;
                            if (i56 != 262144) {
                                this.F = new ArrayList();
                                c57 = (c16 == true ? 1 : 0) | 0;
                            }
                            this.F.add(Integer.valueOf(hVar.f()));
                            c16 = c57;
                            z16 = true;
                            c16 = c16;
                        case 178:
                            int iD5 = hVar.d(hVar.k());
                            int i57 = (c16 == true ? 1 : 0) & 262144;
                            char c58 = c16;
                            if (i57 != 262144) {
                                c58 = c16;
                                if (hVar.b() > 0) {
                                    this.F = new ArrayList();
                                    c58 = (c16 == true ? 1 : 0) | 0;
                                }
                            }
                            while (hVar.b() > 0) {
                                this.F.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD5);
                            c16 = c58;
                            z16 = true;
                            c16 = c16;
                        case 186:
                            int i58 = (c16 == true ? 1 : 0) & 524288;
                            char c59 = c16;
                            if (i58 != 524288) {
                                this.H = new ArrayList();
                                c59 = (c16 == true ? 1 : 0) | 0;
                            }
                            this.H.add(hVar.g(l1.A, lVar));
                            c16 = c59;
                            z16 = true;
                            c16 = c16;
                        case 192:
                            int i59 = (c16 == true ? 1 : 0) & 1048576;
                            char c66 = c16;
                            if (i59 != 1048576) {
                                this.I = new ArrayList();
                                c66 = (c16 == true ? 1 : 0) | 0;
                            }
                            this.I.add(Integer.valueOf(hVar.f()));
                            c16 = c66;
                            z16 = true;
                            c16 = c16;
                        case 194:
                            int iD6 = hVar.d(hVar.k());
                            int i66 = (c16 == true ? 1 : 0) & 1048576;
                            char c67 = c16;
                            if (i66 != 1048576) {
                                c67 = c16;
                                if (hVar.b() > 0) {
                                    this.I = new ArrayList();
                                    c67 = (c16 == true ? 1 : 0) | 0;
                                }
                            }
                            while (hVar.b() > 0) {
                                this.I.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD6);
                            c16 = c67;
                            z16 = true;
                            c16 = c16;
                        case 242:
                            u1 u1VarE = (this.f312215f & 64) == 64 ? this.K.e() : null;
                            v1 v1Var = (v1) hVar.g(v1.f312358n, lVar);
                            this.K = v1Var;
                            if (u1VarE != null) {
                                u1VarE.d(v1Var);
                                this.K = u1VarE.c();
                            }
                            this.f312215f |= 64;
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        case 248:
                            int i67 = (c16 == true ? 1 : 0) & 4194304;
                            char c68 = c16;
                            if (i67 != 4194304) {
                                this.L = new ArrayList();
                                c68 = (c16 == true ? 1 : 0) | 0;
                            }
                            this.L.add(Integer.valueOf(hVar.f()));
                            c16 = c68;
                            z16 = true;
                            c16 = c16;
                        case 250:
                            int iD7 = hVar.d(hVar.k());
                            int i68 = (c16 == true ? 1 : 0) & 4194304;
                            char c69 = c16;
                            if (i68 != 4194304) {
                                c69 = c16;
                                if (hVar.b() > 0) {
                                    this.L = new ArrayList();
                                    c69 = (c16 == true ? 1 : 0) | 0;
                                }
                            }
                            while (hVar.b() > 0) {
                                this.L.add(Integer.valueOf(hVar.f()));
                            }
                            hVar.c(iD7);
                            c16 = c69;
                            z16 = true;
                            c16 = c16;
                        case CdnLogic.kAppTypeFestivalVideo /* 258 */:
                            if ((this.f312215f & 128) == 128) {
                                g2 g2Var = this.M;
                                g2Var.getClass();
                                f2Var = new f2();
                                f2Var.d(g2Var);
                            } else {
                                f2Var = null;
                            }
                            g2 g2Var2 = (g2) hVar.g(g2.f312039i, lVar);
                            this.M = g2Var2;
                            if (f2Var != null) {
                                f2Var.d(g2Var2);
                                this.M = f2Var.c();
                            }
                            this.f312215f |= 128;
                            c16 = c16;
                            z16 = true;
                            c16 = c16;
                        default:
                            z16 = true;
                            if (!j(hVar, jVarJ, lVar, iN)) {
                                z17 = z16;
                            }
                            c16 = c16;
                    }
                } catch (uj5.z e16) {
                    e16.a(this);
                    throw e16;
                } catch (IOException e17) {
                    uj5.z zVar = new uj5.z(e17.getMessage());
                    zVar.a(this);
                    throw zVar;
                }
            } catch (Throwable th6) {
                if (((c16 == true ? 1 : 0) & 32) == 32) {
                    this.f312221o = Collections.unmodifiableList(this.f312221o);
                }
                if (((c16 == true ? 1 : 0) & 8) == 8) {
                    this.f312219m = Collections.unmodifiableList(this.f312219m);
                }
                if (((c16 == true ? 1 : 0) & 16) == 16) {
                    this.f312220n = Collections.unmodifiableList(this.f312220n);
                }
                if (((c16 == true ? 1 : 0) & 64) == 64) {
                    this.f312223q = Collections.unmodifiableList(this.f312223q);
                }
                if (((c16 == true ? 1 : 0) & 512) == 512) {
                    this.f312228v = Collections.unmodifiableList(this.f312228v);
                }
                if (((c16 == true ? 1 : 0) & 1024) == 1024) {
                    this.f312229w = Collections.unmodifiableList(this.f312229w);
                }
                if (((c16 == true ? 1 : 0) & 2048) == 2048) {
                    this.f312230x = Collections.unmodifiableList(this.f312230x);
                }
                if (((c16 == true ? 1 : 0) & 4096) == 4096) {
                    this.f312231y = Collections.unmodifiableList(this.f312231y);
                }
                if (((c16 == true ? 1 : 0) & 8192) == 8192) {
                    this.f312232z = Collections.unmodifiableList(this.f312232z);
                }
                if (((c16 == true ? 1 : 0) & 16384) == 16384) {
                    this.A = Collections.unmodifiableList(this.A);
                }
                if (((c16 == true ? 1 : 0) & 128) == 128) {
                    this.f312225s = Collections.unmodifiableList(this.f312225s);
                }
                if (((c16 == true ? 1 : 0) & 256) == 256) {
                    this.f312226t = Collections.unmodifiableList(this.f312226t);
                }
                if (((c16 == true ? 1 : 0) & 262144) == 262144) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                if (((c16 == true ? 1 : 0) & 524288) == 524288) {
                    this.H = Collections.unmodifiableList(this.H);
                }
                if (((c16 == true ? 1 : 0) & 1048576) == 1048576) {
                    this.I = Collections.unmodifiableList(this.I);
                }
                if (((c16 == true ? 1 : 0) & 4194304) == 4194304) {
                    this.L = Collections.unmodifiableList(this.L);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312214e = fVarM.c();
                    throw th7;
                }
                this.f312214e = fVarM.c();
                h();
                throw th6;
            }
        }
        if (((c16 == true ? 1 : 0) & 32) == 32) {
            this.f312221o = Collections.unmodifiableList(this.f312221o);
        }
        if (((c16 == true ? 1 : 0) & 8) == 8) {
            this.f312219m = Collections.unmodifiableList(this.f312219m);
        }
        if (((c16 == true ? 1 : 0) & 16) == 16) {
            this.f312220n = Collections.unmodifiableList(this.f312220n);
        }
        if (((c16 == true ? 1 : 0) & 64) == 64) {
            this.f312223q = Collections.unmodifiableList(this.f312223q);
        }
        if (((c16 == true ? 1 : 0) & 512) == 512) {
            this.f312228v = Collections.unmodifiableList(this.f312228v);
        }
        if (((c16 == true ? 1 : 0) & 1024) == 1024) {
            this.f312229w = Collections.unmodifiableList(this.f312229w);
        }
        if (((c16 == true ? 1 : 0) & 2048) == 2048) {
            this.f312230x = Collections.unmodifiableList(this.f312230x);
        }
        if (((c16 == true ? 1 : 0) & 4096) == 4096) {
            this.f312231y = Collections.unmodifiableList(this.f312231y);
        }
        if (((c16 == true ? 1 : 0) & 8192) == 8192) {
            this.f312232z = Collections.unmodifiableList(this.f312232z);
        }
        if (((c16 == true ? 1 : 0) & 16384) == 16384) {
            this.A = Collections.unmodifiableList(this.A);
        }
        if (((c16 == true ? 1 : 0) & 128) == 128) {
            this.f312225s = Collections.unmodifiableList(this.f312225s);
        }
        if (((c16 == true ? 1 : 0) & 256) == 256) {
            this.f312226t = Collections.unmodifiableList(this.f312226t);
        }
        if (((c16 == true ? 1 : 0) & 262144) == 262144) {
            this.F = Collections.unmodifiableList(this.F);
        }
        if (((c16 == true ? 1 : 0) & 524288) == 524288) {
            this.H = Collections.unmodifiableList(this.H);
        }
        if (((c16 == true ? 1 : 0) & 1048576) == 1048576) {
            this.I = Collections.unmodifiableList(this.I);
        }
        if (((c16 == true ? 1 : 0) & 4194304) == 4194304) {
            this.L = Collections.unmodifiableList(this.L);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312214e = fVarM.c();
            throw th8;
        }
        this.f312214e = fVarM.c();
        h();
    }
}
