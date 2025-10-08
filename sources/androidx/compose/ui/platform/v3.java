package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.os.Build;

/* loaded from: classes12.dex */
public final class v3 implements q2.o1 {

    /* renamed from: d, reason: collision with root package name */
    public final AndroidComposeView f6440d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f6441e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f6442f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6443g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f6444h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6445i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6446m;

    /* renamed from: n, reason: collision with root package name */
    public a2.n0 f6447n;

    /* renamed from: o, reason: collision with root package name */
    public final l3 f6448o;

    /* renamed from: p, reason: collision with root package name */
    public final a2.v f6449p;

    /* renamed from: q, reason: collision with root package name */
    public long f6450q;

    /* renamed from: r, reason: collision with root package name */
    public final p2 f6451r;

    public v3(AndroidComposeView ownerView, di5.l drawBlock, di5.a invalidateParentLayer) {
        kotlin.jvm.internal.o.g(ownerView, "ownerView");
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        kotlin.jvm.internal.o.g(invalidateParentLayer, "invalidateParentLayer");
        this.f6440d = ownerView;
        this.f6441e = drawBlock;
        this.f6442f = invalidateParentLayer;
        this.f6444h = new q3(ownerView.getDensity());
        this.f6448o = new l3(u3.f6430d);
        this.f6449p = new a2.v();
        int i16 = a2.i1.f731c;
        this.f6450q = a2.i1.f730b;
        p2 s3Var = Build.VERSION.SDK_INT >= 29 ? new s3(ownerView) : new r3(ownerView);
        s3Var.p(true);
        this.f6451r = s3Var;
    }

    @Override // q2.o1
    public void a(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Canvas canvas2 = a2.c.f688a;
        Canvas canvas3 = ((a2.b) canvas).f684a;
        boolean zIsHardwareAccelerated = canvas3.isHardwareAccelerated();
        p2 p2Var = this.f6451r;
        if (zIsHardwareAccelerated) {
            h();
            boolean z16 = p2Var.H() > 0.0f;
            this.f6446m = z16;
            if (z16) {
                canvas.s();
            }
            p2Var.i(canvas3);
            if (this.f6446m) {
                canvas.l();
                return;
            }
            return;
        }
        float left = p2Var.getLeft();
        float top = p2Var.getTop();
        float right = p2Var.getRight();
        float bottom = p2Var.getBottom();
        if (p2Var.getAlpha() < 1.0f) {
            a2.n0 gVar = this.f6447n;
            if (gVar == null) {
                gVar = new a2.g();
                this.f6447n = gVar;
            }
            a2.g gVar2 = (a2.g) gVar;
            gVar2.c(p2Var.getAlpha());
            canvas3.saveLayer(left, top, right, bottom, gVar2.f713a);
        } else {
            canvas.c();
        }
        canvas.g(left, top);
        canvas.v(this.f6448o.b(p2Var));
        if (p2Var.n() || p2Var.C()) {
            this.f6444h.a(canvas);
        }
        di5.l lVar = this.f6441e;
        if (lVar != null) {
            lVar.invoke(canvas);
        }
        canvas.b();
        j(false);
    }

    @Override // q2.o1
    public void b(di5.l drawBlock, di5.a invalidateParentLayer) {
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        kotlin.jvm.internal.o.g(invalidateParentLayer, "invalidateParentLayer");
        j(false);
        this.f6445i = false;
        this.f6446m = false;
        int i16 = a2.i1.f731c;
        this.f6450q = a2.i1.f730b;
        this.f6441e = drawBlock;
        this.f6442f = invalidateParentLayer;
    }

    @Override // q2.o1
    public void c(z1.d rect, boolean z16) {
        kotlin.jvm.internal.o.g(rect, "rect");
        p2 p2Var = this.f6451r;
        l3 l3Var = this.f6448o;
        if (!z16) {
            a2.j0.c(l3Var.b(p2Var), rect);
            return;
        }
        float[] fArrA = l3Var.a(p2Var);
        if (fArrA != null) {
            a2.j0.c(fArrA, rect);
            return;
        }
        rect.f441003a = 0.0f;
        rect.f441004b = 0.0f;
        rect.f441005c = 0.0f;
        rect.f441006d = 0.0f;
    }

    @Override // q2.o1
    public long d(long j16, boolean z16) {
        p2 p2Var = this.f6451r;
        l3 l3Var = this.f6448o;
        if (!z16) {
            return a2.j0.b(l3Var.b(p2Var), j16);
        }
        float[] fArrA = l3Var.a(p2Var);
        if (fArrA != null) {
            return a2.j0.b(fArrA, j16);
        }
        int i16 = z1.e.f441010e;
        return z1.e.f441008c;
    }

    @Override // q2.o1
    public void destroy() {
        p2 p2Var = this.f6451r;
        if (p2Var.m()) {
            p2Var.B();
        }
        this.f6441e = null;
        this.f6442f = null;
        this.f6445i = true;
        j(false);
        AndroidComposeView androidComposeView = this.f6440d;
        androidComposeView.A = true;
        androidComposeView.q(this);
    }

    @Override // q2.o1
    public void e(long j16) {
        int i16 = (int) (j16 >> 32);
        int iB = i3.q.b(j16);
        long j17 = this.f6450q;
        int i17 = a2.i1.f731c;
        float f16 = i16;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j17 >> 32)) * f16;
        p2 p2Var = this.f6451r;
        p2Var.v(fIntBitsToFloat);
        float f17 = iB;
        p2Var.w(a2.i1.a(this.f6450q) * f17);
        if (p2Var.A(p2Var.getLeft(), p2Var.getTop(), p2Var.getLeft() + i16, p2Var.getTop() + iB)) {
            long jA = z1.l.a(f16, f17);
            q3 q3Var = this.f6444h;
            if (!z1.k.a(q3Var.f6380d, jA)) {
                q3Var.f6380d = jA;
                q3Var.f6384h = true;
            }
            p2Var.x(q3Var.b());
            if (!this.f6443g && !this.f6445i) {
                this.f6440d.invalidate();
                j(true);
            }
            this.f6448o.c();
        }
    }

    @Override // q2.o1
    public boolean f(long j16) {
        float fC = z1.e.c(j16);
        float fD = z1.e.d(j16);
        p2 p2Var = this.f6451r;
        if (p2Var.C()) {
            return 0.0f <= fC && fC < ((float) p2Var.getWidth()) && 0.0f <= fD && fD < ((float) p2Var.getHeight());
        }
        if (p2Var.n()) {
            return this.f6444h.c(j16);
        }
        return true;
    }

    @Override // q2.o1
    public void g(long j16) {
        p2 p2Var = this.f6451r;
        int left = p2Var.getLeft();
        int top = p2Var.getTop();
        int i16 = (int) (j16 >> 32);
        int iB = i3.m.b(j16);
        if (left == i16 && top == iB) {
            return;
        }
        p2Var.t(i16 - left);
        p2Var.l(iB - top);
        int i17 = Build.VERSION.SDK_INT;
        AndroidComposeView androidComposeView = this.f6440d;
        if (i17 >= 26) {
            v5.f6470a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        this.f6448o.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // q2.o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r4 = this;
            boolean r0 = r4.f6443g
            androidx.compose.ui.platform.p2 r1 = r4.f6451r
            if (r0 != 0) goto Lc
            boolean r0 = r1.m()
            if (r0 != 0) goto L2e
        Lc:
            r0 = 0
            r4.j(r0)
            boolean r0 = r1.n()
            if (r0 == 0) goto L24
            androidx.compose.ui.platform.q3 r0 = r4.f6444h
            boolean r2 = r0.f6385i
            r2 = r2 ^ 1
            if (r2 != 0) goto L24
            r0.e()
            a2.p0 r0 = r0.f6383g
            goto L25
        L24:
            r0 = 0
        L25:
            di5.l r2 = r4.f6441e
            if (r2 == 0) goto L2e
            a2.v r3 = r4.f6449p
            r1.F(r3, r0, r2)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.v3.h():void");
    }

    @Override // q2.o1
    public void i(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37, long j16, a2.a1 shape, boolean z16, a2.w0 w0Var, long j17, long j18, i3.s layoutDirection, i3.f density) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(shape, "shape");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(density, "density");
        this.f6450q = j16;
        p2 p2Var = this.f6451r;
        boolean zN = p2Var.n();
        q3 q3Var = this.f6444h;
        boolean z17 = false;
        boolean z18 = zN && !(q3Var.f6385i ^ true);
        p2Var.setScaleX(f16);
        p2Var.setScaleY(f17);
        p2Var.setAlpha(f18);
        p2Var.E(f19);
        p2Var.h(f26);
        p2Var.k(f27);
        p2Var.D(a2.a0.h(j17));
        p2Var.G(a2.a0.h(j18));
        p2Var.u(f36);
        p2Var.q(f28);
        p2Var.s(f29);
        p2Var.o(f37);
        int i16 = a2.i1.f731c;
        p2Var.v(Float.intBitsToFloat((int) (j16 >> 32)) * p2Var.getWidth());
        p2Var.w(a2.i1.a(j16) * p2Var.getHeight());
        a2.a1 a1Var = a2.v0.f747a;
        p2Var.z(z16 && shape != a1Var);
        p2Var.j(z16 && shape == a1Var);
        p2Var.y(w0Var);
        boolean zD = this.f6444h.d(shape, p2Var.getAlpha(), p2Var.n(), p2Var.H(), layoutDirection, density);
        p2Var.x(q3Var.b());
        if (p2Var.n() && !(!q3Var.f6385i)) {
            z17 = true;
        }
        AndroidComposeView androidComposeView = this.f6440d;
        if (z18 != z17 || (z17 && zD)) {
            if (!this.f6443g && !this.f6445i) {
                androidComposeView.invalidate();
                j(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            v5.f6470a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        if (!this.f6446m && p2Var.H() > 0.0f && (aVar = this.f6442f) != null) {
            aVar.invoke();
        }
        this.f6448o.c();
    }

    @Override // q2.o1
    public void invalidate() {
        if (this.f6443g || this.f6445i) {
            return;
        }
        this.f6440d.invalidate();
        j(true);
    }

    public final void j(boolean z16) {
        if (z16 != this.f6443g) {
            this.f6443g = z16;
            this.f6440d.k(this, z16);
        }
    }
}
