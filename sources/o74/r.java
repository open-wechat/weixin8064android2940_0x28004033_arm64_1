package o74;

import ah0.v;
import b94.a2;
import b94.e2;
import b94.i2;
import b94.k2;
import b94.z1;
import bv4.n0;
import com.tencent.mm.plugin.mv.ui.shake.y;
import com.tencent.mm.plugin.mv.ui.shake.z;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.BaseObjectDef;
import f74.a5;
import f74.k8;
import f74.m5;
import f74.n8;
import f74.u7;
import f74.v4;
import java.util.Iterator;
import pa0.k3;
import pa0.z2;
import vj.i9;
import vj.ka;
import vj.q8;
import vj.w8;
import z74.b0;
import z74.i1;

/* loaded from: classes9.dex */
public final class r extends BaseObject implements z74.t, i2 {

    /* renamed from: f */
    public static boolean f317239f;

    /* renamed from: d */
    public static final r f317237d = new r();

    /* renamed from: e */
    public static final String f317238e = "MicroMsg.Ting.TingController";

    /* renamed from: g */
    public static final oh5.g f317240g = oh5.h.a(n.f317233d);

    /* renamed from: h */
    public static final oh5.g f317241h = oh5.h.a(o.f317234d);

    /* renamed from: i */
    public static final oh5.g f317242i = oh5.h.a(q.f317236d);

    /* renamed from: m */
    public static final oh5.g f317243m = oh5.h.a(p.f317235d);

    @Override // z74.t
    public void A(a84.c cVar, ka currentState, ka oldState) {
        kotlin.jvm.internal.o.g(currentState, "currentState");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        Iterator it = ((k3) ((w8) n0.c(w8.class))).f326008f.iterator();
        while (it.hasNext()) {
            ((n8) it.next()).a(currentState, oldState);
        }
    }

    public final i1 G0() {
        return (i1) ((oh5.n) f317243m).getValue();
    }

    @Override // b94.i2
    public void I(e2 e2Var) {
        if (e2Var == null) {
            v4.f("onPlayingTaskChanged task is null", null);
        } else {
            i.f317223a.e(e2Var, true);
        }
    }

    public final void Z0(e2 task) {
        BaseObjectDef baseObjectDefG0;
        kotlin.jvm.internal.o.g(task, "task");
        z1 z1VarV1 = ((k2) task).v1();
        int iJ0 = (z1VarV1 == null || (baseObjectDefG0 = ((a2) z1VarV1).g0()) == null) ? 0 : ((do5.c) baseObjectDefG0).j0();
        if (f317239f) {
            f317239f = false;
        } else if (iJ0 > 1000 || iJ0 == 5) {
            u7 u7Var = (u7) ((k8) ((i9) n0.c(i9.class))).Ka();
            u7Var.M(true);
            u7Var.K(true);
        }
    }

    public final a84.b c1(String taskId) {
        BaseObjectDef baseObjectDefJ0;
        b0 b0Var;
        BaseObjectDef baseObjectDefJ02;
        kotlin.jvm.internal.o.g(taskId, "taskId");
        if (!((z2) ((q8) n0.c(q8.class))).Ba()) {
            b0 b0Var2 = G0().f442471d;
            if (kotlin.jvm.internal.o.b((b0Var2 == null || (baseObjectDefJ0 = b0Var2.j0()) == null) ? null : ((do5.n) baseObjectDefJ0).g0(), taskId)) {
                a84.c cVarO0 = b0Var2.o0();
                if (cVarO0 instanceof a84.b) {
                    return (a84.b) cVarO0;
                }
                return null;
            }
            b0 b0Var3 = (b0) G0().f442478n.get(taskId);
            if (b0Var3 == null) {
                return null;
            }
            a84.c cVarO02 = b0Var3.o0();
            if (cVarO02 instanceof a84.b) {
                return (a84.b) cVarO02;
            }
            return null;
        }
        b0 b0Var4 = r0().f442539c;
        if (kotlin.jvm.internal.o.b((b0Var4 == null || (baseObjectDefJ02 = b0Var4.j0()) == null) ? null : ((do5.n) baseObjectDefJ02).g0(), taskId)) {
            a84.c cVarO03 = b0Var4.o0();
            if (cVarO03 instanceof a84.b) {
                return (a84.b) cVarO03;
            }
            return null;
        }
        z74.b bVarO0 = o0();
        synchronized (bVarO0) {
            b0Var = (b0) bVarO0.f442416a.get(taskId);
        }
        if (b0Var == null) {
            return null;
        }
        a84.c cVarO04 = b0Var.o0();
        if (cVarO04 instanceof a84.b) {
            return (a84.b) cVarO04;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final b94.n2 g0(java.util.List r10, gf5.jx r11, gf5.nb0 r12, x74.e r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o74.r.g0(java.util.List, gf5.jx, gf5.nb0, x74.e):b94.n2");
    }

    public final e2 h0() {
        if (((z2) ((q8) n0.c(q8.class))).Ba()) {
            b0 b0Var = r0().f442539c;
            if (b0Var != null) {
                return b0Var.j0();
            }
            return null;
        }
        b0 b0Var2 = G0().f442471d;
        if (b0Var2 != null) {
            return b0Var2.j0();
        }
        return null;
    }

    public final e2 j0() {
        return ((z2) ((q8) n0.c(q8.class))).Ba() ? r0().b("default") : G0().u("default");
    }

    public final z74.b o0() {
        return (z74.b) ((oh5.n) f317240g).getValue();
    }

    public final z74.s r0() {
        return (z74.s) ((oh5.n) f317241h).getValue();
    }

    @Override // z74.t
    public void t(a84.c player, long j16, long j17) {
        kotlin.jvm.internal.o.g(player, "player");
        Iterator it = ((k3) ((w8) n0.c(w8.class))).f326007e.iterator();
        while (it.hasNext()) {
            v.V(new y(j16, j17, ((z) ((m5) it.next())).f142157a));
        }
    }

    @Override // z74.t
    public void x(a84.c player, int i16) {
        kotlin.jvm.internal.o.g(player, "player");
        Iterator it = ((k3) ((w8) n0.c(w8.class))).f326006d.iterator();
        while (it.hasNext()) {
            ((a5) it.next()).a(i16, player.i());
        }
    }
}
