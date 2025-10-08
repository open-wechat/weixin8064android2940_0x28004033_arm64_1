package we2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a */
    public final String f391395a;

    /* renamed from: b */
    public final boolean f391396b;

    /* renamed from: c */
    public Activity f391397c;

    /* renamed from: d */
    public long f391398d;

    /* renamed from: e */
    public long f391399e;

    /* renamed from: f */
    public long f391400f;

    /* renamed from: g */
    public String f391401g;

    public q(String finderContextId) {
        boolean z16;
        kotlin.jvm.internal.o.g(finderContextId, "finderContextId");
        this.f391395a = finderContextId;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        this.f391396b = z17;
        this.f391401g = "";
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        d("onStop " + this.f391401g);
        if (kotlin.jvm.internal.o.b(this.f391397c, activity)) {
            this.f391397c = null;
        }
    }

    public final void b() {
        this.f391398d = System.currentTimeMillis();
        d("pageIn pageInEnterTimeMs=" + this.f391398d);
    }

    public final void c() {
        d("pageOut pageInEnterTimeMs=" + this.f391398d);
        String str = this.f391401g;
        if (this.f391398d > 0) {
            rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f391398d;
            long j17 = jCurrentTimeMillis - j16;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ux1.j[] jVarArr = ux1.j.f376747d;
            ((qz.k) pVar).aa(new vx1.g(strYa, str, j17, j16, jCurrentTimeMillis2, null, null, 0, false, null, null, this.f391395a, true, 0, false, 0, 0, null, 255840, null));
            this.f391398d = 0L;
        }
    }

    public final void d(String str) {
        if (this.f391396b) {
            m2.j("MegaVideo19943Report_" + this.f391395a, str, null);
        }
    }

    public final void e() {
        this.f391399e = System.currentTimeMillis();
        d("sessionIn sessionInEnterTimeMs=" + this.f391399e);
    }

    public final void f() {
        d("sessionOut sessionInEnterTimeMs=" + this.f391399e + ",activity=" + this.f391401g);
        String str = this.f391401g;
        if (this.f391399e > 0) {
            this.f391400f = System.currentTimeMillis();
            rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            long j16 = this.f391400f;
            long j17 = this.f391399e;
            ux1.j[] jVarArr = ux1.j.f376747d;
            ((qz.k) pVar).aa(new vx1.g(strYa, str, j16 - j17, j17, j16, null, null, 1, false, null, null, this.f391395a, true, 0, false, 0, 0, null, 255840, null));
            this.f391399e = 0L;
            this.f391400f = 0L;
        }
    }
}
