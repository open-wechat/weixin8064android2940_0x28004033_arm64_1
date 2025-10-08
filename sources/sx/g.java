package sx;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.av;
import gf5.bv;
import gf5.cv;
import gu.g2;
import wq4.ae0;
import wq4.zd0;

/* loaded from: classes8.dex */
public final class g implements p {
    @Override // sx.p
    public av a() {
        return av.INIT_CMD_GET_ECS_STRATEGY;
    }

    @Override // sx.p
    public void b(cv resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        try {
            if (resp.f239071g != 0) {
                StringBuilder sb6 = new StringBuilder("[Ecs_EcInit] EcsInitCmdBrandEcsStrategyHandler error: ");
                sb6.append(resp.f239071g);
                sb6.append(", ");
                sb6.append(resp.f239073i[5] ? resp.f239072h : "");
                m2.j("MicroMsg.EcsInitCmdStrategy", sb6.toString(), null);
                return;
            }
            if (resp.b() != null) {
                ae0 ae0Var = new ae0();
                ae0Var.parseFrom(resp.b().g());
                m2.j("MicroMsg.EcsInitCmdStrategy", "handleResp ok", null);
                ((g2) ((iu.j) n0.c(iu.j.class))).getClass();
                wu.d.f417245a.b(1023, ae0Var, "EcsInitCmdStrategy");
            }
        } catch (Exception unused) {
        }
    }

    @Override // sx.p
    public bv c(Bundle bundle) {
        bv bvVar = new bv();
        bvVar.f238691d = 2;
        boolean[] zArr = bvVar.f238693f;
        zArr[1] = true;
        zd0 zd0Var = new zd0();
        zd0Var.f415946d = 1023;
        bvVar.f238692e = com.tencent.mm.protobuf.g.b(zd0Var.toByteArray());
        zArr[2] = true;
        return bvVar;
    }
}
