package m84;

import android.content.Context;
import b94.c0;
import b94.d0;
import b94.e2;
import b94.k2;
import b94.m1;
import b94.n1;
import b94.p1;
import bi1.a0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.plugin.ting.playapp.chatroom.TingChatRoomFloatBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.unit_rc.BaseObjectDef;
import f74.k8;
import gf5.jx;
import ji1.j0;
import urgen.ur_0025.UR_5D5A;
import vj.ba;
import vj.h9;
import vj.i9;
import wt.z;

/* loaded from: classes9.dex */
public final class l extends h84.g {
    public final oh5.g A;
    public boolean B;
    public final oh5.g C;
    public boolean D;

    public l() {
        super(g74.a.f236590g);
        this.A = oh5.h.a(new k(this));
        this.C = oh5.h.a(h.f303571d);
    }

    @Override // h84.g, h84.a
    public void A(q74.b info) {
        kotlin.jvm.internal.o.g(info, "info");
        super.A(info);
        if (x74.m.a(info.f333584c)) {
            if (((a0) ((vt.b) ((z) n0.c(z.class))).fa()).f16240t) {
                wt.a0 a0VarFa = ((vt.b) ((z) n0.c(z.class))).fa();
                ba baVar = ba.f382964e;
                ((a0) a0VarFa).n2(4, 28);
                return;
            }
            boolean zRa = ((k8) ((i9) n0.c(i9.class))).Ra();
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "checkRemoveTingFloatBallOrStop isIdle: " + zRa, null);
            if (zRa) {
                return;
            }
            ((k8) ((i9) n0.c(i9.class))).Zb();
        }
    }

    public final void A2() {
        e2 e2VarO0;
        c0 c0VarT1;
        n1 n1VarK2 = k2();
        if (n1VarK2 == null || (e2VarO0 = ((p1) n1VarK2).o0()) == null || (c0VarT1 = ((k2) e2VarO0).t1()) == null) {
            return;
        }
        d0 d0Var = (d0) c0VarT1;
        jx jxVarG0 = d0Var.g0();
        if (jxVarG0 == null) {
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "exitChatRoom chatRoomCategory is null", null);
            return;
        }
        boolean zC = v.f303586a.c(k2());
        m2.j("MicroMsg.TingChatRoomFloatBallHelper", "exitChatRoom exitChatRoom " + zC, null);
        if (zC) {
            jx jxVar = new jx();
            jxVar.j(jxVarG0.c());
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h9.a(h9VarKa, context, jxVar, null, true, null, 20, null);
            return;
        }
        jx jxVarG02 = d0Var.g0();
        if (jxVarG02 != null) {
            byte[] byteArray = jxVarG02.toByteArray();
            long cppPointer = d0Var.getCppPointer();
            kotlin.jvm.internal.o.d(byteArray);
            UR_5D5A.UR_2E85(cppPointer, byteArray);
        }
    }

    public boolean B2() {
        return l2() != null;
    }

    @Override // h84.g, h84.a
    public void Z0(boolean z16) {
        if (this.B) {
            return;
        }
        this.B = true;
        z2(z16);
    }

    @Override // h84.g
    public q74.a h2() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new TingChatRoomFloatBallView(context, null);
    }

    @Override // h84.g
    public String i2() {
        return "TingChatRoomFloatBall";
    }

    @Override // h84.g
    public int j2() {
        return 53;
    }

    @Override // h84.a
    public void k() {
        if (v.f303586a.b(k2())) {
            return;
        }
        a0();
    }

    @Override // h84.g
    public void m2() {
        A2();
    }

    @Override // h84.g
    public void n2(j0 permissionCheckResult) {
        kotlin.jvm.internal.o.g(permissionCheckResult, "permissionCheckResult");
        oh5.g gVar = this.C;
        if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue() && !permissionCheckResult.h()) {
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "onFloatBallPermissionCheckResult: " + permissionCheckResult + " not ok and stop", null);
            stop();
        }
        if (permissionCheckResult == j0.Already_Has) {
            q74.b bVar = this.f259900o;
            p84.c.c(bVar != null ? bVar.f333587f : null, bVar != null ? bVar.f333588g : null);
            return;
        }
        if (permissionCheckResult == j0.Allow) {
            q74.b bVar2 = this.f259900o;
            p84.c.f(bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null);
        } else if (permissionCheckResult == j0.Refuse && ((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            Context context = a3.f181960a;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.oab);
            b4Var.c();
        }
    }

    @Override // h84.g, h84.a
    public void p() {
        super.p();
        this.B = false;
    }

    @Override // h84.g
    public void p2() {
        q74.b bVar = this.f259900o;
        p84.c.d(false, bVar != null ? bVar.f333587f : null, bVar != null ? bVar.f333588g : null);
    }

    @Override // h84.g
    public void q2() {
        q74.b bVar = this.f259900o;
        p84.c.d(true, bVar != null ? bVar.f333587f : null, bVar != null ? bVar.f333588g : null);
    }

    @Override // h84.g
    public void r2() {
        q74.b bVar = this.f259900o;
        p84.c.e(bVar != null ? bVar.f333587f : null, bVar != null ? bVar.f333588g : null);
    }

    @Override // h84.g
    public void s2() {
        m1 m1VarJ0;
        m1 m1VarJ02;
        BaseObjectDef baseObjectDefF;
        n1 n1VarK2 = k2();
        if (n1VarK2 == null || (m1VarJ0 = ((p1) n1VarK2).j0()) == null || !(m1VarJ0 instanceof r)) {
            return;
        }
        boolean z16 = !this.D;
        n1 n1VarK22 = k2();
        if (n1VarK22 == null || (m1VarJ02 = ((p1) n1VarK22).j0()) == null || (baseObjectDefF = m1VarJ02.F()) == null) {
            return;
        }
        if (z16) {
            ((do5.n) baseObjectDefF).o0();
        } else {
            ((do5.n) baseObjectDefF).Z0();
        }
    }

    @Override // h84.g
    public void u2(BallInfo ballInfo, BallInfo ballInfo2) {
        A2();
    }

    @Override // h84.g
    public boolean v2(int i16) {
        m1 m1VarJ0;
        n1 n1VarK2 = k2();
        if (n1VarK2 == null || (m1VarJ0 = ((p1) n1VarK2).j0()) == null || !(m1VarJ0 instanceof r)) {
            return false;
        }
        boolean z16 = i16 == 3;
        this.D = z16;
        return !z16;
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        e2 e2VarO0;
        super.x(i16, str);
        this.f259902q = true;
        A1().f87673f = 28;
        n1 n1VarK2 = k2();
        if (n1VarK2 == null || (e2VarO0 = ((p1) n1VarK2).o0()) == null) {
            return;
        }
        ((k2) e2VarO0).s1((j) ((oh5.n) this.A).getValue());
    }

    public final boolean z2(boolean z16) {
        boolean zB2;
        e2 e2VarO0;
        c0 c0VarT1;
        if (!this.B) {
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "checkAndAddFloatBall can not add floatball, not isBackground", null);
            return false;
        }
        n1 n1VarK2 = k2();
        if (((n1VarK2 == null || (e2VarO0 = ((p1) n1VarK2).o0()) == null || (c0VarT1 = ((k2) e2VarO0).t1()) == null) ? null : ((d0) c0VarT1).g0()) == null) {
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "onEnterBackground getCurRoomCategoryItem is null", null);
            return false;
        }
        if (((k8) ((i9) n0.c(i9.class))).cb()) {
            m2.s("MicroMsg.TingChatRoomFloatBallHelper", "canAddFloatBall ting is playing", null);
            zB2 = false;
        } else {
            zB2 = B2();
        }
        if (zB2) {
            if (!B1()) {
                return g2();
            }
            m2.s("MicroMsg.TingChatRoomFloatBallHelper", "checkAndAddFloatBall has ball and ignore", null);
            return false;
        }
        m2.j("MicroMsg.TingChatRoomFloatBallHelper", "checkAndAddFloatBall can not add floatball", null);
        if (z16 | (!TingFlutterActivity.B)) {
            m2.j("MicroMsg.TingChatRoomFloatBallHelper", "checkAndAddFloatBall can not add floatball and STOP!", null);
            stop();
        }
        this.f259903r = false;
        this.f259900o = null;
        this.f259908w = null;
        return false;
    }
}
