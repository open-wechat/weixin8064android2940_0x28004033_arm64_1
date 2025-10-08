package o74;

import b94.e2;
import b94.l2;
import b94.m2;
import b94.w4;
import b94.y4;
import bv4.n0;
import com.tencent.mm.autogen.events.TingFloatBallAddedChangedEvent;
import f74.k8;
import f74.v4;
import gf5.ad0;
import oh5.f0;
import urgen.ur_0025.UR_04B4;
import urgen.ur_0025.UR_B9B9;
import vj.i9;
import wt.z;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: b */
    public static boolean f317224b;

    /* renamed from: c */
    public static ad0 f317225c;

    /* renamed from: a */
    public static final i f317223a = new i();

    /* renamed from: d */
    public static final oh5.g f317226d = oh5.h.a(g.f317219d);

    /* renamed from: e */
    public static volatile boolean f317227e = true;

    public final void a() {
        w4 w4Var;
        l2 l2Var;
        i9 i9Var = (i9) n0.c(i9.class);
        if (i9Var != null && (w4Var = (w4) ((oh5.n) ((k8) i9Var).f226805n).getValue()) != null && (l2Var = (l2) UR_B9B9.UR_7F97(((y4) w4Var).getCppPointer())) != null) {
            UR_04B4.UR_692D(((m2) l2Var).getCppPointer(), true);
        }
        TingFloatBallAddedChangedEvent tingFloatBallAddedChangedEvent = new TingFloatBallAddedChangedEvent();
        tingFloatBallAddedChangedEvent.f52235g.f214686a = true;
        tingFloatBallAddedChangedEvent.e();
    }

    public final void b(e2 task) {
        kotlin.jvm.internal.o.g(task, "task");
        a();
        if (!f317227e) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Ting.FloatBallController", "addFloatBall could not show, ignore", null);
        } else {
            f317224b = true;
            zs4.b.g(new f(task));
        }
    }

    public final z c() {
        Object value = ((oh5.n) f317226d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (z) value;
    }

    public final void d(boolean z16) {
        f0 f0Var;
        gi1.b bVarMa;
        ad0 ad0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Ting.FloatBallController", "showTingFloatBall show: " + z16 + ", couldShow: " + f317227e, null);
        e2 e2VarH0 = r.f317237d.h0();
        if (e2VarH0 != null) {
            i iVar = f317223a;
            if (z16) {
                iVar.b(e2VarH0);
            }
            iVar.e(e2VarH0, z16);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null || !f317224b || (bVarMa = ((vt.b) c()).ma()) == null || (ad0Var = f317225c) == null) {
            return;
        }
        if (!f(ad0Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Ting.FloatBallController", "getPanelPlayInfo invalid snapshot", null);
            return;
        }
        gi1.b bVarH = v4.h(ad0Var);
        if (!kotlin.jvm.internal.o.b(bVarH != null ? bVarH.f394658n : null, bVarMa.f394658n)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Ting.FloatBallController", "not the same snapshot", null);
            return;
        }
        if (z16) {
            a();
            f317224b = true;
            f317225c = ad0Var;
            zs4.b.g(new e(ad0Var));
        }
        zs4.b.g(new h(bVarMa, false, z16));
    }

    public final void e(e2 task, boolean z16) {
        kotlin.jvm.internal.o.g(task, "task");
        ad0 ad0VarD = v4.d(task);
        gi1.b bVarH = null;
        if (ad0VarD != null) {
            if (f(ad0VarD)) {
                bVarH = v4.h(ad0VarD);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Ting.FloatBallController", "getPanelPlayInfo invalid taskSnapshot", null);
            }
        }
        if (bVarH != null) {
            zs4.b.g(new h(bVarH, v4.b(task).h(), z16));
        }
    }

    public final boolean f(ad0 ad0Var) {
        return (ad0Var.b() == null && ad0Var.c() == null) ? false : true;
    }
}
