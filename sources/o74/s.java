package o74;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.ad0;
import pa0.z2;
import vj.q8;
import vt.i0;
import wt.e0;
import zh1.h0;

/* loaded from: classes9.dex */
public final class s extends h0 {
    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }

    @Override // zh1.h0, zh1.a0
    public void z2(BallInfo ballInfo) {
        if (((z2) ((q8) n0.c(q8.class))).Fa() || ballInfo == null || ballInfo.f87633J) {
            return;
        }
        i iVar = i.f317223a;
        if (i.f317224b) {
            return;
        }
        Bundle bundle = ballInfo.G;
        if (bundle == null ? false : bundle.getBoolean("key_state_float_ball_need_persist")) {
            byte[] byteArray = ballInfo.G.getByteArray("key_state_float_ball_context_data");
            if (byteArray == null) {
                m2.e("MicroMsg.TingFloatBallEventIListener", "onFloatBallInfoExposed contextData is null", null);
                return;
            }
            try {
                if (((i0) ((e0) n0.c(e0.class))).fa()) {
                    m2.j("MicroMsg.TingFloatBallEventIListener", "onFloatBallInfoRestore", null);
                    ad0 from = new ad0().parseFrom(byteArray);
                    kotlin.jvm.internal.o.d(from);
                    iVar.a();
                    i.f317224b = true;
                    i.f317225c = from;
                    zs4.b.g(new e(from));
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.TingFloatBallEventIListener", "onFloatBallInfoExposed " + e16.getMessage(), null);
            }
        }
    }
}
