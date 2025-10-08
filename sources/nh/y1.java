package nh;

import android.os.Handler;
import c70.p3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.i2;
import fl0.r6;
import fl0.z6;
import java.util.HashMap;
import java.util.List;
import yg.o2;

/* loaded from: classes11.dex */
public final class y1 extends rg.d {

    /* renamed from: l, reason: collision with root package name */
    public yh.k f311442l;

    /* renamed from: m, reason: collision with root package name */
    public v1 f311443m;

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // rg.d, yg.g, yg.a, yg.e3
    public void c() {
        super.c();
        v1 v1Var = this.f311443m;
        v1Var.getClass();
        wd5.g.f391266a = new u1(v1Var);
    }

    @Override // yg.g, yg.a, yg.e3
    public void e() {
        super.e();
        wd5.g.f391266a = this.f311443m.f311415a;
    }

    @Override // yg.g, yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        Math.max(d.f311218k, 5);
        this.f311443m = new v1(this, wd5.g.f391266a, null);
        xg.w wVar = f0Var.f423264d.f423212b;
        if (wVar instanceof yh.k) {
            this.f311442l = (yh.k) wVar;
        }
        z6 z6Var = (z6) ((p3) bv4.n0.c(p3.class));
        z6Var.getClass();
        Handler battHandler = f0Var.f423266f;
        kotlin.jvm.internal.o.g(battHandler, "battHandler");
        battHandler.post(new r6(z6Var, battHandler));
    }

    @Override // yg.g
    public i2 o(int i16, long j16, long j17) {
        return super.o(i16, j16, j17);
    }

    @Override // yg.g
    public void q(String str, int i16, int i17) {
    }

    @Override // yg.g
    public void s(List list) {
        o2 o2Var;
        yh.k kVar = this.f311442l;
        if (kVar != null) {
            m2.j("Matrix.battery.listener", "#onTraceOverHeat, size = " + list.size(), null);
            if (list.isEmpty() || (o2Var = (o2) list.get(0)) == null || ((Long) ((yg.f) o2Var.f436476c).f436367g.f436542a).longValue() <= 0) {
                return;
            }
            xg.u uVar = new xg.u();
            uVar.i();
            uVar.f423316a.append((Object) "| ThreadPool Task Jiffies Tracing OverHeat");
            uVar.a("\n");
            w0 w0Var = new w0(kVar.f423317d, "overheat");
            ((HashMap) w0Var.f436315g).put(y1.class, list);
            new yh.m().a(w0Var, uVar);
            uVar.f();
            uVar.d();
            new yh.n("overheat").a(w0Var);
        }
    }

    @Override // rg.d, yg.g
    public boolean t(o2 o2Var) {
        return super.t(o2Var);
    }

    @Override // yg.g
    public void v(o2 o2Var) {
        super.v(o2Var);
    }

    @Override // rg.d
    public void w(String str, int i16) {
        super.w(str, i16);
    }

    @Override // rg.d
    public void x(String str, int i16) {
        super.x(str, i16);
    }
}
