package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class k1 extends uj5.q {

    /* renamed from: g */
    public int f312137g;

    /* renamed from: h */
    public List f312138h = Collections.emptyList();

    /* renamed from: i */
    public boolean f312139i;

    /* renamed from: m */
    public int f312140m;

    /* renamed from: n */
    public l1 f312141n;

    /* renamed from: o */
    public int f312142o;

    /* renamed from: p */
    public int f312143p;

    /* renamed from: q */
    public int f312144q;

    /* renamed from: r */
    public int f312145r;

    /* renamed from: s */
    public int f312146s;

    /* renamed from: t */
    public l1 f312147t;

    /* renamed from: u */
    public int f312148u;

    /* renamed from: v */
    public l1 f312149v;

    /* renamed from: w */
    public int f312150w;

    /* renamed from: x */
    public int f312151x;

    public k1() {
        l1 l1Var = l1.f312154z;
        this.f312141n = l1Var;
        this.f312147t = l1Var;
        this.f312149v = l1Var;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        l1 l1VarD = d();
        if (l1VarD.isInitialized()) {
            return l1VarD;
        }
        throw new uj5.x0(l1VarD);
    }

    public Object clone() {
        k1 k1Var = new k1();
        k1Var.b(d());
        return k1Var;
    }

    public l1 d() {
        l1 l1Var = new l1(this, null);
        int i16 = this.f312137g;
        if ((i16 & 1) == 1) {
            this.f312138h = Collections.unmodifiableList(this.f312138h);
            this.f312137g &= -2;
        }
        l1Var.f312157g = this.f312138h;
        int i17 = (i16 & 2) != 2 ? 0 : 1;
        l1Var.f312158h = this.f312139i;
        if ((i16 & 4) == 4) {
            i17 |= 2;
        }
        l1Var.f312159i = this.f312140m;
        if ((i16 & 8) == 8) {
            i17 |= 4;
        }
        l1Var.f312160m = this.f312141n;
        if ((i16 & 16) == 16) {
            i17 |= 8;
        }
        l1Var.f312161n = this.f312142o;
        if ((i16 & 32) == 32) {
            i17 |= 16;
        }
        l1Var.f312162o = this.f312143p;
        if ((i16 & 64) == 64) {
            i17 |= 32;
        }
        l1Var.f312163p = this.f312144q;
        if ((i16 & 128) == 128) {
            i17 |= 64;
        }
        l1Var.f312164q = this.f312145r;
        if ((i16 & 256) == 256) {
            i17 |= 128;
        }
        l1Var.f312165r = this.f312146s;
        if ((i16 & 512) == 512) {
            i17 |= 256;
        }
        l1Var.f312166s = this.f312147t;
        if ((i16 & 1024) == 1024) {
            i17 |= 512;
        }
        l1Var.f312167t = this.f312148u;
        if ((i16 & 2048) == 2048) {
            i17 |= 1024;
        }
        l1Var.f312168u = this.f312149v;
        if ((i16 & 4096) == 4096) {
            i17 |= 2048;
        }
        l1Var.f312169v = this.f312150w;
        if ((i16 & 8192) == 8192) {
            i17 |= 4096;
        }
        l1Var.f312170w = this.f312151x;
        l1Var.f312156f = i17;
        return l1Var;
    }

    @Override // uj5.p
    /* renamed from: e */
    public k1 b(l1 l1Var) {
        l1 l1Var2;
        l1 l1Var3;
        l1 l1Var4;
        l1 l1Var5 = l1.f312154z;
        if (l1Var == l1Var5) {
            return this;
        }
        if (!l1Var.f312157g.isEmpty()) {
            if (this.f312138h.isEmpty()) {
                this.f312138h = l1Var.f312157g;
                this.f312137g &= -2;
            } else {
                if ((this.f312137g & 1) != 1) {
                    this.f312138h = new ArrayList(this.f312138h);
                    this.f312137g |= 1;
                }
                this.f312138h.addAll(l1Var.f312157g);
            }
        }
        int i16 = l1Var.f312156f;
        if ((i16 & 1) == 1) {
            boolean z16 = l1Var.f312158h;
            this.f312137g |= 2;
            this.f312139i = z16;
        }
        if ((i16 & 2) == 2) {
            int i17 = l1Var.f312159i;
            this.f312137g |= 4;
            this.f312140m = i17;
        }
        if ((i16 & 4) == 4) {
            l1 l1Var6 = l1Var.f312160m;
            if ((this.f312137g & 8) != 8 || (l1Var4 = this.f312141n) == l1Var5) {
                this.f312141n = l1Var6;
            } else {
                k1 k1VarM = l1.m(l1Var4);
                k1VarM.b(l1Var6);
                this.f312141n = k1VarM.d();
            }
            this.f312137g |= 8;
        }
        int i18 = l1Var.f312156f;
        if ((i18 & 8) == 8) {
            int i19 = l1Var.f312161n;
            this.f312137g |= 16;
            this.f312142o = i19;
        }
        if ((i18 & 16) == 16) {
            int i26 = l1Var.f312162o;
            this.f312137g |= 32;
            this.f312143p = i26;
        }
        if ((i18 & 32) == 32) {
            int i27 = l1Var.f312163p;
            this.f312137g |= 64;
            this.f312144q = i27;
        }
        if ((i18 & 64) == 64) {
            int i28 = l1Var.f312164q;
            this.f312137g |= 128;
            this.f312145r = i28;
        }
        if ((i18 & 128) == 128) {
            int i29 = l1Var.f312165r;
            this.f312137g |= 256;
            this.f312146s = i29;
        }
        if ((i18 & 256) == 256) {
            l1 l1Var7 = l1Var.f312166s;
            if ((this.f312137g & 512) != 512 || (l1Var3 = this.f312147t) == l1Var5) {
                this.f312147t = l1Var7;
            } else {
                k1 k1VarM2 = l1.m(l1Var3);
                k1VarM2.b(l1Var7);
                this.f312147t = k1VarM2.d();
            }
            this.f312137g |= 512;
        }
        int i36 = l1Var.f312156f;
        if ((i36 & 512) == 512) {
            int i37 = l1Var.f312167t;
            this.f312137g |= 1024;
            this.f312148u = i37;
        }
        if ((i36 & 1024) == 1024) {
            l1 l1Var8 = l1Var.f312168u;
            if ((this.f312137g & 2048) != 2048 || (l1Var2 = this.f312149v) == l1Var5) {
                this.f312149v = l1Var8;
            } else {
                k1 k1VarM3 = l1.m(l1Var2);
                k1VarM3.b(l1Var8);
                this.f312149v = k1VarM3.d();
            }
            this.f312137g |= 2048;
        }
        int i38 = l1Var.f312156f;
        if ((i38 & 2048) == 2048) {
            int i39 = l1Var.f312169v;
            this.f312137g |= 4096;
            this.f312150w = i39;
        }
        if ((i38 & 4096) == 4096) {
            int i46 = l1Var.f312170w;
            this.f312137g |= 8192;
            this.f312151x = i46;
        }
        c(l1Var);
        this.f373507d = this.f373507d.e(l1Var.f312155e);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001b  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.l1.A     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.f1 r0 = (nj5.f1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.l1 r2 = (nj5.l1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.b(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.l1 r3 = (nj5.l1) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.b(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.k1.q(uj5.h, uj5.l):uj5.g0");
    }
}
