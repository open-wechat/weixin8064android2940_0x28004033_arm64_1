package n6;

import android.os.SystemClock;
import j1.p4;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class a extends d2.c {

    /* renamed from: i, reason: collision with root package name */
    public d2.c f309063i;

    /* renamed from: m, reason: collision with root package name */
    public final d2.c f309064m;

    /* renamed from: n, reason: collision with root package name */
    public final w6.g f309065n;

    /* renamed from: o, reason: collision with root package name */
    public final int f309066o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f309067p;

    /* renamed from: q, reason: collision with root package name */
    public final u2 f309068q;

    /* renamed from: r, reason: collision with root package name */
    public long f309069r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f309070s;

    /* renamed from: t, reason: collision with root package name */
    public final u2 f309071t;

    /* renamed from: u, reason: collision with root package name */
    public final u2 f309072u;

    public a(d2.c cVar, d2.c cVar2, w6.g scale, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(scale, "scale");
        this.f309063i = cVar;
        this.f309064m = cVar2;
        this.f309065n = scale;
        this.f309066o = i16;
        this.f309067p = z16;
        this.f309068q = r4.c(0, null, 2, null);
        this.f309069r = -1L;
        this.f309071t = r4.c(Float.valueOf(1.0f), null, 2, null);
        this.f309072u = r4.c(null, null, 2, null);
    }

    @Override // d2.c
    public boolean b(float f16) {
        ((p4) this.f309071t).setValue(Float.valueOf(f16));
        return true;
    }

    @Override // d2.c
    public boolean e(a2.z zVar) {
        ((p4) this.f309072u).setValue(zVar);
        return true;
    }

    @Override // d2.c
    public long h() {
        d2.c cVar = this.f309063i;
        z1.k kVar = cVar == null ? null : new z1.k(cVar.h());
        long j16 = kVar == null ? z1.k.f441025b : kVar.f441028a;
        d2.c cVar2 = this.f309064m;
        z1.k kVar2 = cVar2 != null ? new z1.k(cVar2.h()) : null;
        long j17 = kVar2 == null ? z1.k.f441025b : kVar2.f441028a;
        long j18 = z1.k.f441026c;
        if (j16 != j18) {
            return j17 != j18 ? z1.l.a(Math.max(z1.k.d(j16), z1.k.d(j17)), Math.max(z1.k.b(j16), z1.k.b(j17))) : j18;
        }
        return j18;
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        boolean z16 = this.f309070s;
        d2.c cVar = this.f309064m;
        if (z16) {
            j(iVar, cVar, k());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f309069r == -1) {
            this.f309069r = jUptimeMillis;
        }
        float f16 = (jUptimeMillis - this.f309069r) / this.f309066o;
        float fE = ji5.p.e(f16, 0.0f, 1.0f) * k();
        float fK = this.f309067p ? k() - fE : k();
        this.f309070s = ((double) f16) >= 1.0d;
        j(iVar, this.f309063i, fK);
        j(iVar, cVar, fE);
        if (this.f309070s) {
            this.f309063i = null;
        } else {
            u2 u2Var = this.f309068q;
            ((p4) u2Var).setValue(Integer.valueOf(((Number) ((p4) u2Var).getValue()).intValue() + 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(c2.i r14, d2.c r15, float r16) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n6.a.j(c2.i, d2.c, float):void");
    }

    public final float k() {
        return ((Number) this.f309071t.getValue()).floatValue();
    }
}
