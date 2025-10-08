package nh;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import yg.o2;

/* loaded from: classes11.dex */
public final class v0 extends yg.g {

    /* renamed from: k, reason: collision with root package name */
    public yh.k f311414k;

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.g, yg.a, yg.e3
    public void c() {
        super.c();
        a3.q();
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
            this.f311414k = (yh.k) wVar;
        }
    }

    @Override // yg.g, yg.a
    public String i() {
        return "Matrix.battery.IpcPoolJiffies";
    }

    @Override // yg.g
    public void s(List list) {
        o2 o2Var;
        yh.k kVar = this.f311414k;
        if (kVar != null) {
            m2.j("Matrix.battery.listener", "#onIpcTraceOverHeat, size = " + list.size(), null);
            if (list.isEmpty() || (o2Var = (o2) list.get(0)) == null || ((Long) ((yg.f) o2Var.f436476c).f436367g.f436542a).longValue() <= 0) {
                return;
            }
            xg.u uVar = new xg.u();
            uVar.i();
            uVar.f423316a.append((Object) "| IpcPool Task Jiffies Tracing OverHeat");
            uVar.a("\n");
            w0 w0Var = new w0(kVar.f423317d, "overheat");
            ((HashMap) w0Var.f436315g).put(v0.class, list);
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
