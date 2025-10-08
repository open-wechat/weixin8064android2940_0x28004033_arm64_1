package ik;

import bv4.n0;
import ho4.f;
import ho4.j0;
import ho4.k0;
import kotlin.jvm.internal.o;
import mf1.j;
import wk.h;

/* loaded from: classes13.dex */
public final class a extends j {

    /* renamed from: k */
    public final f f270548k;

    /* renamed from: l */
    public j0 f270549l;

    /* renamed from: m */
    public final boolean f270550m;

    /* renamed from: n */
    public boolean f270551n;

    /* renamed from: o */
    public boolean f270552o;

    /* renamed from: p */
    public boolean f270553p;

    /* renamed from: q */
    public h f270554q;

    public a(f onAudioFocusChanged) {
        o.g(onAudioFocusChanged, "onAudioFocusChanged");
        this.f270548k = onAudioFocusChanged;
        this.f270550m = true;
        this.f270551n = true;
        h();
        nf1.f.f310832h.h(this, "music");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean C(boolean r6, boolean r7) {
        /*
            r5 = this;
            wk.h r0 = r5.f270554q
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isPlaying()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L19
            wk.h r0 = r5.f270554q
            if (r0 == 0) goto L19
            boolean r6 = r0.f(r6)
            goto L1a
        L19:
            r6 = r1
        L1a:
            java.lang.Class<nf1.f> r0 = nf1.f.class
            bv4.m r2 = bv4.n0.c(r0)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            nf1.f r2 = (nf1.f) r2
            mf1.h r2 = r2.f310834e
            if (r2 != 0) goto L4a
            mf1.j r2 = new mf1.j
            r2.<init>()
            bv4.m r4 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.f(r4, r3)
            nf1.f r4 = (nf1.f) r4
            r4.f310834e = r2
            bv4.m r0 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.f(r0, r3)
            nf1.f r0 = (nf1.f) r0
            java.lang.String r3 = "music"
            java.lang.String[] r0 = r0.f310836g
            r0[r1] = r3
        L4a:
            r2.u()
            boolean r0 = r5.f270552o
            if (r0 == 0) goto L67
            if (r7 == 0) goto L67
            ho4.j0 r7 = r5.f270549l
            if (r7 == 0) goto L62
            java.lang.Class<ho4.k0> r0 = ho4.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            ho4.k0 r0 = (ho4.k0) r0
            r0.nh(r7)
        L62:
            r7 = 0
            r5.f270549l = r7
            r5.f270552o = r1
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ik.a.C(boolean, boolean):boolean");
    }

    public final void D(boolean z16) {
        u();
        if (!z16) {
            p("music");
        }
        if (this.f270552o) {
            j0 j0Var = this.f270549l;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            this.f270549l = null;
            this.f270552o = false;
        }
    }

    @Override // mf1.h, jt.u0
    public void a(boolean z16) {
        h hVar;
        if (this.f270553p == z16 || (hVar = this.f270554q) == null) {
            return;
        }
        boolean z17 = false;
        if (hVar != null && hVar.isPlaying()) {
            z17 = true;
        }
        if (z17) {
            z(z16);
            h hVar2 = this.f270554q;
            if (hVar2 != null) {
                hVar2.e(z16);
            }
            this.f270553p = z16;
        }
    }

    @Override // mf1.h
    public void n(int i16) {
        if (i16 == 2) {
            a(false);
        }
    }
}
