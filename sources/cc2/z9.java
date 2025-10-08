package cc2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import dz0.pa;

/* loaded from: classes.dex */
public final class z9 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final String f22824h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22824h = "";
    }

    public final void A(p8 p8Var) {
        d7 d7Var;
        Intent intent = new Intent();
        intent.putExtra("KEY_LOTTERY_HISTORY_SCENE", 2);
        intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0));
        intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", ((zd2.x0) p8Var.c(zd2.x0.class)).f444313m);
        intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_NONCE_ID", ((zd2.x0) p8Var.c(zd2.x0.class)).f444321u);
        intent.putExtra("KEY_LIVE_ANCHOR_USERNAME", ((zd2.v0) p8Var.c(zd2.v0.class)).f444185n);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p8 p8Var2 = this.f209953a;
        pa.t5((pa) mVarC, p8Var2.f22521d, intent, 0L, null, 0, 0, false, 124, null);
        intent.putExtra("KEY_CUSTOM_TITLE", p8Var.f22521d.getString(R.string.dyh));
        bv4.m mVarC2 = bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) mVarC2)).jd(p8Var2.f22521d, intent, false);
        intent.putExtra("KEY_LIVE_COOKIES", ((zd2.x0) p8Var.c(zd2.x0.class)).f444314n);
        intent.putExtra("KEY_LOTTERY_HISTORY_SOURCE", 2);
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        String str = ex1.a.f224471n;
        if (str == null) {
            str = "";
        }
        intent.putExtra("KEY_FROM_COMMENT_SCENE", str);
        bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        yc2.p0.Md((yc2.p0) mVarC3, yc2.c4.f433787o, "", null, 0, null, 28, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        e8 e8Var = p8Var.f22525f;
        ((kq1.a) vVar).hc("finder_live_win_record_clk", (e8Var == null || (d7Var = e8Var.f22200a) == null) ? null : ((m8) d7Var).f22446a.f432195n, null, 25561);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean B() {
        /*
            r4 = this;
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            cc2.p8 r1 = r4.f209953a
            androidx.lifecycle.c1 r0 = r1.c(r0)
            zd2.v0 r0 = (zd2.v0) r0
            boolean r1 = r0.I5
            r2 = 0
            if (r1 == 0) goto L2d
            th0.q r1 = th0.q.Q1
            r3 = 1
            if (r1 == 0) goto L16
            r1 = r3
            goto L17
        L16:
            r1 = r2
        L17:
            if (r1 != 0) goto L25
            di0.b r1 = di0.b.T1
            if (r1 == 0) goto L1f
            r1 = r3
            goto L20
        L1f:
            r1 = r2
        L20:
            if (r1 == 0) goto L23
            goto L25
        L23:
            r1 = r2
            goto L26
        L25:
            r1 = r3
        L26:
            if (r1 != 0) goto L2d
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = r0.J5
            if (r0 == 0) goto L2d
            r2 = r3
        L2d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.z9.B():boolean");
    }

    public final boolean C() {
        return kotlin.jvm.internal.o.b(((qe2.z2) this.f209953a.c(qe2.z2.class)).f336342p.getValue(), Boolean.TRUE);
    }

    @Override // dc2.e
    public String g() {
        return this.f22824h;
    }

    @Override // dc2.e
    public boolean l() {
        return C() || B();
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int iU = u();
        int i16 = p8Var.M;
        if (iU == i16) {
            menu.b(i16, R.string.f47586dy3, R.raw.icons_outlined_winningrecord);
            return;
        }
        int i17 = p8Var.f22541n;
        if (iU == i17) {
            menu.b(i17, R.string.dyh, R.raw.icons_outlined_winningrecord);
            return;
        }
        int i18 = p8Var.f22546p0;
        if (iU == i18) {
            menu.b(i18, R.string.dxd, R.raw.icons_outlined_winningrecord);
        }
    }

    @Override // dc2.g
    public int u() {
        boolean zC = C();
        p8 p8Var = this.f209953a;
        if (zC && B()) {
            return p8Var.M;
        }
        if (C()) {
            return p8Var.f22541n;
        }
        if (B()) {
            return p8Var.f22546p0;
        }
        return -1;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        int iU = u();
        if (iU == p8Var.M) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) p8Var.f22521d, 1, true);
            i1Var.f198461i = new x9(p8Var);
            i1Var.f198469q = new y9(this, p8Var);
            i1Var.u();
            return;
        }
        if (iU == p8Var.f22541n) {
            A(p8Var);
        } else if (iU == p8Var.f22546p0) {
            z(p8Var);
        }
    }

    public final void z(p8 p8Var) {
        FinderJumpInfo finderJumpInfo = ((zd2.v0) p8Var.c(zd2.v0.class)).J5;
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            MMActivity context = p8Var.f22521d;
            kotlin.jvm.internal.o.g(context, "context");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        md2.k4.f304092a.S2(7);
    }
}
