package u84;

import android.content.Context;
import android.os.Bundle;
import b94.e2;
import b94.k2;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import g74.a;
import gf5.ad0;
import gf5.vc0;
import h84.g;
import kotlin.jvm.internal.o;
import urgen.ur_0025.UR_C8FE;
import vj.h9;
import vj.i9;
import x74.e;
import x74.f;
import xh1.m;
import zh1.s;

/* loaded from: classes9.dex */
public final class b extends g implements s {
    public b() {
        super(a.f236594n);
    }

    @Override // h84.g, h84.a
    public boolean T() {
        return false;
    }

    @Override // h84.g
    public void d() {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            Bundle extra = ballInfo.G;
            o.f(extra, "extra");
            extra.putBoolean("key_state_float_ball_need_persist", true);
            e2 e2VarL2 = l2();
            if (e2VarL2 != null && ((k2) e2VarL2).c() == 1) {
                Bundle bundle = this.f87720d.G;
                e2 e2VarL22 = l2();
                bundle.putByteArray("key_state_float_ball_context_data", e2VarL22 != null ? UR_C8FE.UR_9ACE(((k2) e2VarL22).getCppPointer()) : null);
            }
        }
    }

    @Override // h84.g
    public q74.a h2() {
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        return new TingCustomFlotBallView(context);
    }

    @Override // h84.g
    public String i2() {
        return "TingMusicFloatBall";
    }

    @Override // zh1.s
    public void j0(gi1.b playInfo) {
        o.g(playInfo, "playInfo");
        if (playInfo.f394654g) {
            Z0(true);
        } else {
            p();
        }
    }

    @Override // h84.g
    public int j2() {
        return 64;
    }

    @Override // h84.a
    public void k() {
        vc0 vc0Var = vc0.TingScene_Minimization;
        f sessionExt = (8388603 & 262144) != 0 ? new f(false, false, false, null, null, null, null, 127, null) : null;
        o.g(sessionExt, "sessionExt");
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        ((u7) h9VarKa).K(true);
        Bundle bundle = new Bundle();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        m.d(context, bundle, true);
        Context context2 = a3.f181960a;
        o.d(context2);
        h9.d(h9VarKa, context2, false, null, null, null, bundle, vc0Var, null, 158, null);
    }

    @Override // h84.g
    public void s2() {
        k8 k8Var = (k8) ((i9) n0.c(i9.class));
        if (k8Var.Pa() || k8Var.Sa()) {
            super.s2();
            return;
        }
        e eVar = new e(null, 0, k8Var.ya(), false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        if (k8Var.Hb() != null) {
            k8Var.c();
            return;
        }
        ad0 ad0Var = new ad0();
        BallInfo ballInfo = this.f87720d;
        Bundle bundle = ballInfo != null ? ballInfo.G : null;
        if (bundle != null && bundle.containsKey("key_state_float_ball_context_data")) {
            ad0Var.parseFrom(this.f87720d.G.getByteArray("key_state_float_ball_context_data"));
        }
        boolean[] zArr = ad0Var.f238292n;
        if (!zArr[3] && !zArr[1]) {
            m2.e("MicroMsg.TingMusicFloatBallHelper", "tingTaskSnapshot do not has PlayingItem and TapeItem", null);
        } else {
            this.f259903r = true;
            k8Var.Db(ad0Var, eVar);
        }
    }

    @Override // zh1.s
    public void t(gi1.b playInfo) {
        o.g(playInfo, "playInfo");
        if (playInfo.f394654g) {
            Z0(true);
        } else {
            p();
        }
    }

    @Override // h84.g
    public void t2(BallInfo ballInfo) {
        bv4.m mVarC = n0.c(i9.class);
        o.f(mVarC, "getService(...)");
        i9.s8((i9) mVarC, null, 1, null);
    }
}
