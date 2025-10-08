package o84;

import android.content.Context;
import b94.a2;
import b94.a5;
import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import b94.q;
import b94.s;
import b94.z1;
import bi1.a0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.playapp.finderaudio.FinderAudioFloatBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.unit_rc.BaseObjectDef;
import f74.k8;
import gf5.cb0;
import gf5.jx;
import gf5.yc0;
import ji1.j0;
import kotlin.jvm.internal.o;
import oh5.n;
import urgen.ur_0025.UR_BC1F;
import vj.ba;
import vj.i9;
import wt.z;
import x74.m;

/* loaded from: classes9.dex */
public final class e extends h84.g {
    public final oh5.g A;
    public boolean B;
    public final oh5.g C;

    public e() {
        super(g74.a.f236592i);
        this.A = oh5.h.a(new d(this));
        this.C = oh5.h.a(a.f317324d);
    }

    @Override // h84.g, h84.a
    public void A(q74.b info) {
        o.g(info, "info");
        super.A(info);
        if (m.a(info.f333584c)) {
            if (((a0) ((vt.b) ((z) n0.c(z.class))).fa()).f16240t) {
                wt.a0 a0VarFa = ((vt.b) ((z) n0.c(z.class))).fa();
                ba baVar = ba.f382964e;
                ((a0) a0VarFa).n2(4, 29);
                return;
            }
            boolean zRa = ((k8) ((i9) n0.c(i9.class))).Ra();
            m2.j("MicroMsg.FinderAudioFloatBallHelper", "checkRemoveTingFloatBallOrStop isIdle: " + zRa, null);
            if (zRa) {
                return;
            }
            ((k8) ((i9) n0.c(i9.class))).Zb();
        }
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
        o.f(context, "getContext(...)");
        return new FinderAudioFloatBallView(context, null);
    }

    @Override // h84.g
    public String i2() {
        return "FinderAudioFloatBallKey";
    }

    @Override // h84.g
    public int j2() {
        return 52;
    }

    @Override // h84.a
    public void k() {
        jx jxVarB;
        e2 e2VarO0;
        z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        int i16 = s.f13496d;
        q qVar = (q) UR_BC1F.UR_8AEC();
        jx jxVar = qVar != null ? (jx) a5.d(UR_BC1F.UR_A31C(((s) qVar).getCppPointer()), new jx()) : null;
        n1 n1VarK2 = k2();
        yc0 yc0VarG0 = (n1VarK2 == null || (e2VarO0 = ((p1) n1VarK2).o0()) == null || (z1VarV1 = ((k2) e2VarO0).v1()) == null || (baseObjectDefG0 = ((a2) z1VarV1).g0()) == null) ? null : ((do5.c) baseObjectDefG0).g0();
        if (yc0VarG0 != null) {
            String strC = jxVar != null ? jxVar.c() : null;
            cb0 cb0VarB = yc0VarG0.b();
            if (o.b(strC, (cb0VarB == null || (jxVarB = cb0VarB.b()) == null) ? null : jxVarB.c())) {
                bv4.m mVarC = n0.c(o00.e.class);
                o.f(mVarC, "getService(...)");
                Context context = a3.f181960a;
                o.f(context, "getContext(...)");
                o00.e.jf((o00.e) mVarC, context, null, null, 6, null);
                return;
            }
        }
        bv4.m mVarC2 = n0.c(o00.e.class);
        o.f(mVarC2, "getService(...)");
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        ((mp2.g) ((o00.e) mVarC2)).fa(context2, null, null, true);
    }

    @Override // h84.g
    public void n2(j0 permissionCheckResult) {
        o.g(permissionCheckResult, "permissionCheckResult");
        oh5.g gVar = this.C;
        if (((Boolean) ((n) gVar).getValue()).booleanValue() && !permissionCheckResult.h()) {
            m2.j("MicroMsg.FinderAudioFloatBallHelper", "onFloatBallPermissionCheckResult: " + permissionCheckResult + " not ok and stop", null);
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
        } else if (permissionCheckResult == j0.Refuse && ((Boolean) ((n) gVar).getValue()).booleanValue()) {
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
    }

    @Override // h84.g
    public void q2() {
    }

    @Override // h84.g
    public void r2() {
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        e2 e2VarO0;
        super.x(i16, str);
        A1().f87673f = 29;
        n1 n1VarK2 = k2();
        if (n1VarK2 == null || (e2VarO0 = ((p1) n1VarK2).o0()) == null) {
            return;
        }
        ((k2) e2VarO0).s1((c) ((n) this.A).getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean z2(boolean r5) {
        /*
            r4 = this;
            boolean r0 = r4.B
            r1 = 0
            java.lang.String r2 = "MicroMsg.FinderAudioFloatBallHelper"
            r3 = 0
            if (r0 != 0) goto Le
            java.lang.String r5 = "checkAndAddFloatBall can not add floatball, not isBackground"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r3)
            return r1
        Le:
            java.lang.Class<vj.i9> r0 = vj.i9.class
            bv4.m r0 = bv4.n0.c(r0)
            vj.i9 r0 = (vj.i9) r0
            f74.k8 r0 = (f74.k8) r0
            boolean r0 = r0.cb()
            if (r0 == 0) goto L25
            java.lang.String r0 = "canAddFloatBall ting is playing"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r3)
        L23:
            r0 = r1
            goto L36
        L25:
            b94.e2 r0 = r4.l2()
            if (r0 != 0) goto L2c
            goto L23
        L2c:
            b94.k2 r0 = (b94.k2) r0
            int r0 = r0.c()
            boolean r0 = x74.m.a(r0)
        L36:
            if (r0 != 0) goto L53
            java.lang.String r0 = "checkAndAddFloatBall can not add floatball"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            boolean r0 = com.tencent.mm.plugin.ting.TingFlutterActivity.B
            r0 = r0 ^ 1
            r5 = r5 | r0
            if (r5 == 0) goto L4c
            java.lang.String r5 = "checkAndAddFloatBall can not add floatball and STOP!"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r3)
            r4.stop()
        L4c:
            r4.f259903r = r1
            r4.f259900o = r3
            r4.f259908w = r3
            return r1
        L53:
            boolean r5 = r4.B1()
            if (r5 == 0) goto L5f
            java.lang.String r5 = "checkAndAddFloatBall has ball and ignore"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r5, r3)
            return r1
        L5f:
            boolean r5 = r4.g2()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o84.e.z2(boolean):boolean");
    }
}
