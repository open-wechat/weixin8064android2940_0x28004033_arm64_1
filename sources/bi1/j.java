package bi1;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import f74.b6;
import f74.v5;
import gf5.tc0;
import pa0.m4;
import vj.g9;

/* loaded from: classes9.dex */
public final class j extends zh1.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16265d;

    public j(a0 a0Var) {
        this.f16265d = a0Var;
    }

    @Override // zh1.s
    public void j0(gi1.b playInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        a0 a0Var = this.f16265d;
        a0Var.getClass();
        a0Var.f16239s = gi1.b.f247256t.a(playInfo);
        boolean zB1 = a0Var.B1();
        a0Var.p2(zB1 ? true : a0Var.f16245y);
        boolean zBa = ((m4) a0Var.k2()).Ba();
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onPlayingInfoAdded hasFloatBall: " + zB1 + ", hasPerm: " + a0Var.f16245y + ", mHeaderOpen: " + a0Var.f16241u + ", mHeaderViewPaused: " + a0Var.f16242v + ", isBackground: " + a0Var.f16244x + ", isInTingPlayerPage: " + zBa + ", playInfo: " + playInfo, null);
        if (!zB1 && ((!a0Var.f16241u || a0Var.f16242v) && !zBa)) {
            a0Var.h2(false);
        } else if (zB1) {
            a0Var.s2();
        }
        s0 s0Var = s0.f16295a;
        s0.f16297c = false;
        r4 r4Var = s0.f16296b;
        if (r4Var != null) {
            r4Var.putBoolean("key_clear_data_flag", false);
        }
    }

    @Override // zh1.s
    public void t(gi1.b playInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        StringBuilder sb6 = new StringBuilder("onPlayingInfoUpdated mHeaderOpen: ");
        a0 a0Var = this.f16265d;
        sb6.append(a0Var.f16241u);
        sb6.append(", isBackground: ");
        sb6.append(a0Var.f16244x);
        sb6.append(", mFloatBallAdded: ");
        sb6.append(a0Var.f16240t);
        sb6.append(", newPlayInfo: ");
        sb6.append(playInfo.b());
        m2.j("MicroMsg.AudioPanelFloatBallHelper", sb6.toString(), null);
        if (!a0Var.f16240t || a0Var.f16239s == null) {
            return;
        }
        a0Var.f16239s = gi1.b.f247256t.a(playInfo);
        boolean zB1 = a0Var.B1();
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "operateFloatBall hasFloatBall: " + zB1 + ", mHeaderOpen: " + a0Var.f16241u + ", mHeaderViewPaused: " + a0Var.f16242v, null);
        if (playInfo.f394654g) {
            if (zB1) {
                a0Var.s2();
                return;
            }
            if (((m4) a0Var.k2()).Ba()) {
                return;
            }
            if (!a0Var.f16241u || a0Var.f16242v || a0Var.f16244x) {
                a0Var.h2(a0Var.f16240t);
                return;
            }
            return;
        }
        if (zB1) {
            m2.j("MicroMsg.AudioPanelFloatBallHelper", "operateFloatBall remove", null);
            a0Var.a0();
            g9 g9Var = (g9) bv4.n0.c(g9.class);
            tc0 tc0Var = tc0.TingReportAction_PageDisappear;
            b6 b6Var = (b6) g9Var;
            b6Var.getClass();
            tc0Var.toString();
            b6Var.Ca(new v5(tc0Var));
        }
    }
}
