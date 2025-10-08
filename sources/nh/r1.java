package nh;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f311316d;

    public r1(q1 q1Var) {
        this.f311316d = q1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q1 q1Var = this.f311316d;
        q1Var.f311309b++;
        m2.j("MicroMsg.ThermalExceptionMonitor", "finish, loop count: " + q1Var.f311309b, null);
        yg.c1 c1Var = q1Var.f311310c;
        if (c1Var != null) {
            c1Var.l();
            yg.c1 c1Var2 = q1Var.f311310c;
            if (c1Var2.f436320l != null && ((w0) c1Var2).P()) {
                xg.u uVar = new xg.u();
                uVar.i();
                uVar.a("| AlertBattTest\n");
                new yh.m().a(q1Var.f311310c, uVar);
                uVar.f();
                uVar.d();
                new yh.n("alertBatt").a(q1Var.f311310c);
            }
            q1Var.f311310c.b();
            q1Var.f311310c = null;
        }
        if (q1Var.f311309b >= 5) {
            q1Var.f311308a = false;
            return;
        }
        wg.u uVar2 = q1Var.f311311d;
        if (uVar2 != null) {
            wg.u uVarE = d.e();
            yg.c1 c1Var3 = uVarE == null ? null : new s1(uVarE.f391888h, "alertBatt").f311236a;
            q1Var.f311310c = c1Var3;
            if (c1Var3 != null) {
                m2.j("MicroMsg.ThermalExceptionMonitor", "start, loop count: " + (q1Var.f311309b + 1), null);
                q1Var.f311310c.I();
                uVar2.f391888h.f423266f.postDelayed(this, 60000L);
            }
        }
    }
}
