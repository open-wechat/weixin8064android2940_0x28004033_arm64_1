package nh;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import yg.o2;

/* loaded from: classes11.dex */
public final class g1 extends yg.g {

    /* renamed from: l, reason: collision with root package name */
    public static final long f311248l;

    /* renamed from: m, reason: collision with root package name */
    public static final long f311249m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f311250n = 0;

    /* renamed from: k, reason: collision with root package name */
    public yh.k f311251k;

    static {
        boolean zA = nl.o.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f311248l = zA ? timeUnit.toMillis(30L) : timeUnit.toMillis(60L);
        f311249m = timeUnit.toMillis(zA ? 10L : 60L);
    }

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.g, yg.a, yg.e3
    public void c() {
        super.c();
        if (a3.q()) {
            rg0.j1.e().d().setTaskWatch(new e1(this));
        }
    }

    @Override // yg.g, yg.a, yg.e3
    public void e() {
        super.e();
    }

    @Override // yg.g, yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        xg.w wVar = f0Var.f423264d.f423212b;
        if (wVar instanceof yh.k) {
            this.f311251k = (yh.k) wVar;
        }
    }

    @Override // yg.g, yg.a
    public String i() {
        return "Matrix.battery.MMHandlerJiffies";
    }

    @Override // yg.g
    public void r(int i16, String str, long j16) {
        super.r(i16, str, j16);
    }

    @Override // yg.g
    public void s(List list) {
        o2 o2Var;
        yh.k kVar = this.f311251k;
        if (kVar != null) {
            m2.j("Matrix.battery.listener", "#onMMHandlerOverHeat, size = " + list.size(), null);
            if (list.isEmpty() || (o2Var = (o2) list.get(0)) == null || ((Long) ((yg.f) o2Var.f436476c).f436367g.f436542a).longValue() <= 0) {
                return;
            }
            xg.u uVar = new xg.u();
            uVar.i();
            uVar.f423316a.append((Object) "| MMHandler Task Jiffies Tracing OverHeat");
            uVar.a("\n");
            w0 w0Var = new w0(kVar.f423317d, "overheat");
            ((HashMap) w0Var.f436315g).put(g1.class, list);
            new yh.m().a(w0Var, uVar);
            uVar.f();
            uVar.d();
            new yh.n("overheat").a(w0Var);
        }
    }

    @Override // yg.g
    public boolean t(o2 o2Var) {
        return super.t(o2Var);
    }
}
