package sx;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.av;
import gf5.bv;
import gf5.cv;
import gf5.m6;
import ox.x1;
import ux.d1;

/* loaded from: classes8.dex */
public final class i implements p {
    @Override // sx.p
    public av a() {
        return av.INIT_CMD_GET_PRESENT_ENTRANCE_INFO;
    }

    @Override // sx.p
    public void b(cv resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (resp.f239071g != 0) {
            StringBuilder sb6 = new StringBuilder("[Ecs_EcInit] EcsInitCmdPresentEntranceInfoHandler error: ");
            sb6.append(resp.f239071g);
            sb6.append(", ");
            sb6.append(resp.f239073i[5] ? resp.f239072h : "");
            m2.j("MicroMsg.EcsInitCmdPresentEntranceInfoHandler", sb6.toString(), null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("handleResp respBuffer is null?? ");
        sb7.append(resp.b() == null);
        m2.j("MicroMsg.EcsInitCmdPresentEntranceInfoHandler", sb7.toString(), null);
        if (resp.b() != null) {
            try {
                x1 x1Var = (x1) n0.c(x1.class);
                m6 m6Var = new m6();
                com.tencent.mm.protobuf.g gVarB = resp.b();
                kotlin.jvm.internal.o.d(gVarB);
                m6 from = m6Var.parseFrom(gVarB.g());
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.wechat.aff.proto.EcsPresentEntrance");
                ((d1) x1Var).getClass();
                wx.g gVar = wx.g.f417809a;
                gVar.getClass();
                wx.g.f417811c.c(gVar, wx.g.f417810b[0], from);
            } catch (Exception unused) {
            }
        }
    }

    @Override // sx.p
    public bv c(Bundle bundle) {
        bv bvVar = new bv();
        bvVar.f238691d = 3;
        bvVar.f238693f[1] = true;
        return bvVar;
    }
}
