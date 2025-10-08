package r;

import android.os.Bundle;
import b94.g1;
import b94.l2;
import b94.n1;
import b94.p1;
import b94.u1;
import b94.w1;
import b94.w4;
import b94.y4;
import bv4.n0;
import com.tencent.mm.autogen.events.TingFloatBallAddedChangedEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.ad0;
import gf5.bc0;
import gf5.gc0;
import o74.i;
import oh5.n;
import pa0.z2;
import urgen.ur_0025.UR_04B4;
import urgen.ur_0025.UR_882D;
import urgen.ur_0025.UR_B9B9;
import vj.i9;
import vj.q8;
import vt.i0;
import wt.e0;
import zh1.h0;

/* loaded from: classes15.dex */
public final class g extends h0 {
    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }

    @Override // zh1.h0, zh1.a0
    public void z2(BallInfo ballInfo) {
        g1 g1Var;
        w4 w4Var;
        l2 l2Var;
        if (!((z2) ((q8) n0.c(q8.class))).Fa() || ballInfo == null || ballInfo.f87633J || i.f317224b) {
            return;
        }
        Bundle bundle = ballInfo.G;
        if (bundle == null ? false : bundle.getBoolean("key_state_float_ball_need_persist")) {
            byte[] byteArray = ballInfo.G.getByteArray("key_state_float_ball_context_data");
            if (byteArray == null) {
                m2.e("MicroMsg.TingMusicFloatBallEventListener", "onFloatBallInfoExposed contextData is null", null);
                return;
            }
            try {
                if (((z2) ((q8) n0.c(q8.class))).Fa() && ((i0) ((e0) n0.c(e0.class))).fa()) {
                    m2.j("MicroMsg.TingMusicFloatBallEventListener", "onFloatBallInfoRestore", null);
                    ad0 from = new ad0().parseFrom(byteArray);
                    i9 i9Var = (i9) n0.c(i9.class);
                    if (i9Var != null && (w4Var = (w4) ((n) ((k8) i9Var).f226805n).getValue()) != null && (l2Var = (l2) UR_B9B9.UR_7F97(((y4) w4Var).getCppPointer())) != null) {
                        UR_04B4.UR_692D(((b94.m2) l2Var).getCppPointer(), true);
                    }
                    TingFloatBallAddedChangedEvent tingFloatBallAddedChangedEvent = new TingFloatBallAddedChangedEvent();
                    tingFloatBallAddedChangedEvent.f52235g.f214686a = true;
                    tingFloatBallAddedChangedEvent.e();
                    gc0 gc0Var = new gc0();
                    boolean[] zArr = gc0Var.f240308i;
                    gc0Var.f240303d = from.c();
                    zArr[1] = true;
                    gc0Var.f240305f = from.b();
                    zArr[3] = true;
                    gc0Var.f240306g = from.f238292n[6] ? from.f238290i : bc0.Basic;
                    zArr[4] = true;
                    gc0Var.f240309q2 = com.tencent.mm.protobuf.g.b(byteArray);
                    zArr[6] = true;
                    u1 u1VarA = w1.f13530d.a();
                    n1 n1VarG0 = u1VarA != null ? ((w1) u1VarA).g0(bc0.TingMusic) : null;
                    if (n1VarG0 == null || (g1Var = (g1) UR_882D.UR_A4E2(((p1) n1VarG0).getCppPointer())) == null) {
                        return;
                    }
                    g1Var.n(gc0Var);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.TingMusicFloatBallEventListener", "onFloatBallInfoExposed " + e16.getMessage(), null);
            }
        }
    }
}
