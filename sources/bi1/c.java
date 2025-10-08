package bi1;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.j4;
import f74.k8;
import pa0.m4;
import vj.i9;
import vj.k9;
import vj.u8;

/* loaded from: classes9.dex */
public final class c extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16249d;

    public c(a0 a0Var) {
        this.f16249d = a0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        boolean zPa = i9VarMa != null ? ((k8) i9VarMa).Pa() : false;
        a0 a0Var = this.f16249d;
        ((m4) a0Var.k2()).Ba();
        boolean z16 = a0Var.f16241u;
        boolean z17 = a0Var.f16242v;
        boolean z18 = a0Var.f16244x;
        boolean z19 = a0Var.f16240t;
        if (z18) {
            return;
        }
        a0Var.f16244x = true;
        ((j4) ((u8) bv4.n0.c(u8.class))).fa(true);
        if (a0Var.f16240t || zPa) {
            a0Var.f16238r = true;
            a0Var.q2(true);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        a0 a0Var = this.f16249d;
        a0Var.getClass();
        a0Var.f16245y = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        a0Var.p2(a0Var.B1());
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onAppForeground headerOpen: " + a0Var.f16241u + ", mHeaderViewPaused: " + a0Var.f16242v + ", activity: " + str + ", mFloatBallAdded: " + a0Var.f16240t, null);
        a0Var.f16244x = false;
        if (!a0Var.f16241u || a0Var.f16242v) {
            return;
        }
        a0Var.q2(false);
    }
}
