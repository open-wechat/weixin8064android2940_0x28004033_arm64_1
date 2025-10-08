package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class f extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f311991e;

    /* renamed from: g */
    public long f311993g;

    /* renamed from: h */
    public float f311994h;

    /* renamed from: i */
    public double f311995i;

    /* renamed from: m */
    public int f311996m;

    /* renamed from: n */
    public int f311997n;

    /* renamed from: o */
    public int f311998o;

    /* renamed from: r */
    public int f312001r;

    /* renamed from: s */
    public int f312002s;

    /* renamed from: f */
    public g f311992f = g.BYTE;

    /* renamed from: p */
    public k f311999p = k.f312127m;

    /* renamed from: q */
    public List f312000q = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((h) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        h hVarC = c();
        if (hVarC.isInitialized()) {
            return hVarC;
        }
        throw new uj5.x0(hVarC);
    }

    public h c() {
        h hVar = new h(this, null);
        int i16 = this.f311991e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        hVar.f312048f = this.f311992f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        hVar.f312049g = this.f311993g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        hVar.f312050h = this.f311994h;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        hVar.f312051i = this.f311995i;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        hVar.f312052m = this.f311996m;
        if ((i16 & 32) == 32) {
            i17 |= 32;
        }
        hVar.f312053n = this.f311997n;
        if ((i16 & 64) == 64) {
            i17 |= 64;
        }
        hVar.f312054o = this.f311998o;
        if ((i16 & 128) == 128) {
            i17 |= 128;
        }
        hVar.f312055p = this.f311999p;
        if ((i16 & 256) == 256) {
            this.f312000q = Collections.unmodifiableList(this.f312000q);
            this.f311991e &= -257;
        }
        hVar.f312056q = this.f312000q;
        if ((i16 & 512) == 512) {
            i17 |= 256;
        }
        hVar.f312057r = this.f312001r;
        if ((i16 & 1024) == 1024) {
            i17 |= 512;
        }
        hVar.f312058s = this.f312002s;
        hVar.f312047e = i17;
        return hVar;
    }

    public Object clone() {
        f fVar = new f();
        fVar.d(c());
        return fVar;
    }

    public f d(h hVar) {
        k kVar;
        if (hVar == h.f312044v) {
            return this;
        }
        if ((hVar.f312047e & 1) == 1) {
            g gVar = hVar.f312048f;
            gVar.getClass();
            this.f311991e |= 1;
            this.f311992f = gVar;
        }
        int i16 = hVar.f312047e;
        if ((i16 & 2) == 2) {
            long j16 = hVar.f312049g;
            this.f311991e |= 2;
            this.f311993g = j16;
        }
        if ((i16 & 4) == 4) {
            float f16 = hVar.f312050h;
            this.f311991e = 4 | this.f311991e;
            this.f311994h = f16;
        }
        if ((i16 & 8) == 8) {
            double d16 = hVar.f312051i;
            this.f311991e |= 8;
            this.f311995i = d16;
        }
        if ((i16 & 16) == 16) {
            int i17 = hVar.f312052m;
            this.f311991e = 16 | this.f311991e;
            this.f311996m = i17;
        }
        if ((i16 & 32) == 32) {
            int i18 = hVar.f312053n;
            this.f311991e = 32 | this.f311991e;
            this.f311997n = i18;
        }
        if ((i16 & 64) == 64) {
            int i19 = hVar.f312054o;
            this.f311991e = 64 | this.f311991e;
            this.f311998o = i19;
        }
        if ((i16 & 128) == 128) {
            k kVar2 = hVar.f312055p;
            if ((this.f311991e & 128) != 128 || (kVar = this.f311999p) == k.f312127m) {
                this.f311999p = kVar2;
            } else {
                j jVar = new j();
                jVar.d(kVar);
                jVar.d(kVar2);
                this.f311999p = jVar.c();
            }
            this.f311991e |= 128;
        }
        if (!hVar.f312056q.isEmpty()) {
            if (this.f312000q.isEmpty()) {
                this.f312000q = hVar.f312056q;
                this.f311991e &= -257;
            } else {
                if ((this.f311991e & 256) != 256) {
                    this.f312000q = new ArrayList(this.f312000q);
                    this.f311991e |= 256;
                }
                this.f312000q.addAll(hVar.f312056q);
            }
        }
        int i26 = hVar.f312047e;
        if ((i26 & 256) == 256) {
            int i27 = hVar.f312057r;
            this.f311991e |= 512;
            this.f312001r = i27;
        }
        if ((i26 & 512) == 512) {
            int i28 = hVar.f312058s;
            this.f311991e |= 1024;
            this.f312002s = i28;
        }
        this.f373507d = this.f373507d.e(hVar.f312046d);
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
            uj5.j0 r0 = nj5.h.f312045w     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.e r0 = (nj5.e) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.h r2 = (nj5.h) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.h r3 = (nj5.h) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.d(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.f.q(uj5.h, uj5.l):uj5.g0");
    }
}
