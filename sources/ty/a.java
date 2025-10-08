package ty;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d50.j;
import g63.q;
import gf5.y4;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import ox.d2;
import ox.g2;
import pp2.f5;
import wq4.dr;
import wq4.it3;
import y42.l0;
import y42.t2;

@cv4.b
/* loaded from: classes8.dex */
public final class a extends w implements g2 {
    public final gy.c aa() {
        dr drVar = ((q) ((j) n0.c(j.class))).f236235i;
        int i16 = drVar.f397520d;
        FinderJumpInfo finderJumpInfo = drVar.f397521e;
        return new gy.c(i16, finderJumpInfo != null ? finderJumpInfo.getIcon_url() : null, drVar.f397522f, 0);
    }

    public gy.c da() {
        if (!ma()) {
            m2.j("MicroMsg.EcsOrderService", "getOrderAndCardEntranceInfo use finder logic", null);
            return aa();
        }
        sx.a aVar = sx.a.f359436a;
        aVar.getClass();
        y4 y4Var = (y4) sx.a.f359438c.b(aVar, sx.a.f359437b[0]);
        o.d(y4Var);
        if (fa(y4Var)) {
            m2.j("MicroMsg.EcsOrderService", "getOrderAndCardEntranceInfo use new logic, but info null, fallback to finder logic", null);
            return aa();
        }
        m2.j("MicroMsg.EcsOrderService", "getOrderAndCardEntranceInfo use new logic", null);
        return new gy.c(y4Var.f246300d, y4Var.f246304h[4] ? y4Var.f246303g : "", y4Var.f246302f, y4Var.f246305q2);
    }

    public final boolean fa(y4 y4Var) {
        if (y4Var.f246300d != 2) {
            return false;
        }
        return y4Var.b() == null || y4Var.b().d() == null || (x8.K0(y4Var.b().d().getAppid()) && x8.K0(y4Var.b().d().b()));
    }

    public final int ga(Context context) {
        dr drVar = ((q) ((j) n0.c(j.class))).f236235i;
        FinderJumpInfo finderJumpInfo = drVar.f397521e;
        if (finderJumpInfo != null) {
            new HashMap().put(oa.b.SOURCE, 1);
            it3 it3Var = new it3();
            it3Var.set(6, Boolean.TRUE);
            ((f5) n0.c(f5.class)).getClass();
            o.g(context, "context");
            t2 t2Var = t2.f429717a;
            l0 l0Var = new l0(finderJumpInfo);
            l0Var.f429611c = it3Var;
            t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        return drVar.f397521e != null ? 2 : 1;
    }

    public final boolean ma() {
        return ((sx.j) ((d2) n0.c(d2.class))).aa();
    }
}
