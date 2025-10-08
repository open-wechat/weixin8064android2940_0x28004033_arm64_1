package sx;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.av;
import gf5.bv;
import gf5.cv;
import gf5.y4;

/* loaded from: classes8.dex */
public final class h implements p {
    @Override // sx.p
    public av a() {
        return av.INIT_CMD_GET_CARD_HOLDER_ENTRANCE_INFO;
    }

    @Override // sx.p
    public void b(cv resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        try {
            if (resp.f239071g != 0) {
                StringBuilder sb6 = new StringBuilder("[Ecs_EcInit] EcsInitCmdCardHolderEntranceInfoHandler error: ");
                sb6.append(resp.f239071g);
                sb6.append(", ");
                sb6.append(resp.f239073i[5] ? resp.f239072h : "");
                m2.j("MicroMsg.EcsInitCmdCardHolderEntranceInfo", sb6.toString(), null);
                return;
            }
            if (resp.b() != null) {
                y4 y4Var = new y4();
                y4Var.parseFrom(resp.b().g());
                m2.j("MicroMsg.EcsInitCmdCardHolderEntranceInfo", "handleResp show_type:" + y4Var.f246300d + " title_type:" + y4Var.f246305q2, null);
                a aVar = a.f359436a;
                aVar.getClass();
                a.f359438c.c(aVar, a.f359437b[0], y4Var);
            }
        } catch (Exception unused) {
        }
    }

    @Override // sx.p
    public bv c(Bundle bundle) {
        bv bvVar = new bv();
        bvVar.f238691d = 1;
        bvVar.f238693f[1] = true;
        return bvVar;
    }
}
