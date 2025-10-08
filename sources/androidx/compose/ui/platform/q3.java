package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;

/* loaded from: classes12.dex */
public final class q3 {

    /* renamed from: a, reason: collision with root package name */
    public i3.f f6377a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6378b;

    /* renamed from: c, reason: collision with root package name */
    public final Outline f6379c;

    /* renamed from: d, reason: collision with root package name */
    public long f6380d;

    /* renamed from: e, reason: collision with root package name */
    public a2.a1 f6381e;

    /* renamed from: f, reason: collision with root package name */
    public a2.p0 f6382f;

    /* renamed from: g, reason: collision with root package name */
    public a2.p0 f6383g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6384h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6385i;

    /* renamed from: j, reason: collision with root package name */
    public a2.p0 f6386j;

    /* renamed from: k, reason: collision with root package name */
    public z1.i f6387k;

    /* renamed from: l, reason: collision with root package name */
    public float f6388l;

    /* renamed from: m, reason: collision with root package name */
    public long f6389m;

    /* renamed from: n, reason: collision with root package name */
    public long f6390n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6391o;

    /* renamed from: p, reason: collision with root package name */
    public i3.s f6392p;

    /* renamed from: q, reason: collision with root package name */
    public a2.m0 f6393q;

    public q3(i3.f density) {
        kotlin.jvm.internal.o.g(density, "density");
        this.f6377a = density;
        this.f6378b = true;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f6379c = outline;
        int i16 = z1.k.f441027d;
        long j16 = z1.k.f441025b;
        this.f6380d = j16;
        this.f6381e = a2.v0.f747a;
        int i17 = z1.e.f441010e;
        this.f6389m = z1.e.f441007b;
        this.f6390n = j16;
        this.f6392p = i3.s.Ltr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Type inference failed for: r5v2, types: [a2.p0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [a2.i, a2.p0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [a2.p0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(a2.u r15) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.q3.a(a2.u):void");
    }

    public final Outline b() {
        e();
        if (this.f6391o && this.f6378b) {
            return this.f6379c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(long r19) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.q3.c(long):boolean");
    }

    public final boolean d(a2.a1 shape, float f16, boolean z16, float f17, i3.s layoutDirection, i3.f density) {
        kotlin.jvm.internal.o.g(shape, "shape");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(density, "density");
        this.f6379c.setAlpha(f16);
        boolean z17 = !kotlin.jvm.internal.o.b(this.f6381e, shape);
        if (z17) {
            this.f6381e = shape;
            this.f6384h = true;
        }
        boolean z18 = z16 || f17 > 0.0f;
        if (this.f6391o != z18) {
            this.f6391o = z18;
            this.f6384h = true;
        }
        if (this.f6392p != layoutDirection) {
            this.f6392p = layoutDirection;
            this.f6384h = true;
        }
        if (!kotlin.jvm.internal.o.b(this.f6377a, density)) {
            this.f6377a = density;
            this.f6384h = true;
        }
        return z17;
    }

    public final void e() {
        if (this.f6384h) {
            this.f6389m = z1.e.f441007b;
            long j16 = this.f6380d;
            this.f6390n = j16;
            this.f6388l = 0.0f;
            this.f6383g = null;
            this.f6384h = false;
            this.f6385i = false;
            boolean z16 = this.f6391o;
            Outline outline = this.f6379c;
            if (!z16 || z1.k.d(j16) <= 0.0f || z1.k.b(this.f6380d) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f6378b = true;
            a2.m0 m0VarA = this.f6381e.a(this.f6380d, this.f6392p, this.f6377a);
            this.f6393q = m0VarA;
            if (m0VarA instanceof a2.k0) {
                z1.g gVar = ((a2.k0) m0VarA).f735a;
                float f16 = gVar.f441013a;
                float f17 = gVar.f441014b;
                this.f6389m = z1.f.a(f16, f17);
                float f18 = gVar.f441015c;
                float f19 = gVar.f441013a;
                float f26 = gVar.f441016d;
                this.f6390n = z1.l.a(f18 - f19, f26 - f17);
                outline.setRect(fi5.d.b(f19), fi5.d.b(f17), fi5.d.b(f18), fi5.d.b(f26));
                return;
            }
            if (m0VarA instanceof a2.l0) {
                z1.i iVar = ((a2.l0) m0VarA).f736a;
                float fB = z1.a.b(iVar.f441021e);
                float f27 = iVar.f441017a;
                float f28 = iVar.f441018b;
                this.f6389m = z1.f.a(f27, f28);
                float f29 = iVar.f441019c;
                float f36 = iVar.f441020d;
                this.f6390n = z1.l.a(f29 - f27, f36 - f28);
                if (z1.j.b(iVar)) {
                    this.f6379c.setRoundRect(fi5.d.b(f27), fi5.d.b(f28), fi5.d.b(f29), fi5.d.b(f36), fB);
                    this.f6388l = fB;
                    return;
                }
                a2.p0 p0VarA = this.f6382f;
                if (p0VarA == null) {
                    p0VarA = a2.k.a();
                    this.f6382f = p0VarA;
                }
                a2.i iVar2 = (a2.i) p0VarA;
                iVar2.c();
                iVar2.a(iVar);
                int i16 = Build.VERSION.SDK_INT;
                Path path = iVar2.f721a;
                if (i16 > 28 || path.isConvex()) {
                    outline.setConvexPath(path);
                    this.f6385i = true ^ outline.canClip();
                } else {
                    this.f6378b = false;
                    outline.setEmpty();
                    this.f6385i = true;
                }
                this.f6383g = iVar2;
            }
        }
    }
}
