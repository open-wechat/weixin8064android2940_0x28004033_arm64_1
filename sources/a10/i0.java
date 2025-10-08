package a10;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.q2;

/* loaded from: classes11.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(s0 s0Var) {
        super(0);
        this.f367d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        if (a3.q()) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s0 s0Var = this.f367d;
            s0Var.getClass();
            if (s0Var.f385e == null || (!r3.f14404k)) {
                m2.j("MicroMsg.FlutterEngineService", "initEngineGroup", null);
                rq2.f0 f0Var = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_group_report_mem, false) ? new rq2.f0() : null;
                if (f0Var != null) {
                    f0Var.b(new rq2.b0(f0Var));
                }
                String[] args = s0Var.aa();
                kotlin.jvm.internal.o.g(args, "args");
                q2 q2VarB = rq2.x.f348616a.b();
                d0 d0Var = new d0(s0Var);
                bd0.q qVar = new bd0.q(context, args, q2VarB);
                qVar.f14411r = d0Var;
                s0Var.f385e = qVar;
                m2.j("MicroMsg.FlutterEngineService", "initEngineGroup: create " + s0Var.f385e, null);
                s0Var.f387g = kotlinx.coroutines.l.d(s0Var.f384d, null, null, new f0(s0Var, f0Var, null), 3, null);
                boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_keep_engine_group_alive_android, false);
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                c0Var.f292771d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_recreate, false);
                boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_group_release_gpu_context, true);
                boolean zNa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_group_release_in_background, true);
                if (s0Var.f389i || s0Var.f391n) {
                    c0Var.f292771d = false;
                    zNa = true;
                    z16 = false;
                } else {
                    z16 = zNa3;
                }
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_flutter_engine_auto_release_interval, zNa ? 30 : c0Var.f292771d ? 60 : 300);
                bd0.q qVar2 = s0Var.f385e;
                kotlin.jvm.internal.o.d(qVar2);
                s0Var.f386f = new rq2.o(qVar2, iSa * 1000, !zNa, c0Var.f292771d, zNa2, z16, s0Var.f391n, s0Var.f390m, f0Var, new g0(s0Var, c0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
