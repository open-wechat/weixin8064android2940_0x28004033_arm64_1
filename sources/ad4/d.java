package ad4;

import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import vt.i0;
import wt.e0;
import yc4.v;
import zh1.x;

/* loaded from: classes13.dex */
public class d extends m4 {
    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return false;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        ((i0) ((e0) n0.c(e0.class))).da().T(false);
        BallInfo ballInfo = this.f87720d;
        ballInfo.M.f87677m = 4;
        x xVar = this.f87724h;
        if (xVar != null) {
            xVar.i(ballInfo);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void s2() {
        ((i0) ((e0) n0.c(e0.class))).da().T(true);
        super.s2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        A1().f87673f = 10;
        if (v.fa() != null) {
            A1().f87674g = String.valueOf(v.fa().n());
        }
        G0();
    }
}
