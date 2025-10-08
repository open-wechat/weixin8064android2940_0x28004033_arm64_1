package bi1;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import f74.b6;
import f74.v5;
import gf5.tc0;
import pa0.m4;
import vj.g9;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f16274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a0 a0Var, boolean z16) {
        super(0);
        this.f16273d = a0Var;
        this.f16274e = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        a0 a0Var = this.f16273d;
        boolean zB1 = a0Var.B1();
        StringBuilder sb6 = new StringBuilder("onInPageStateChanged: ");
        boolean z16 = this.f16274e;
        sb6.append(z16);
        sb6.append(" hasFloatBall: ");
        sb6.append(zB1);
        sb6.append(", mHeaderOpen: ");
        sb6.append(a0Var.f16241u);
        sb6.append(", mHeaderViewPaused: ");
        sb6.append(a0Var.f16242v);
        m2.j("MicroMsg.AudioPanelFloatBallHelper", sb6.toString(), null);
        if (z16) {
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
        } else if (zB1) {
            a0Var.s2();
        } else if (!((m4) a0Var.k2()).Ba() && (!a0Var.f16241u || a0Var.f16242v || a0Var.f16244x)) {
            a0Var.h2(a0Var.f16240t);
        }
        return oh5.f0.f319900a;
    }
}
