package hu0;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f264868d;

    public b3(c3 c3Var) {
        this.f264868d = c3Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof j2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SubCoreCdnTransport", "get cdn dns on scene end but is not [NetSceneGetCdnDns]", null);
            return;
        }
        Integer numValueOf = Integer.valueOf(hashCode());
        Integer numValueOf2 = Integer.valueOf(i16);
        Integer numValueOf3 = Integer.valueOf(i17);
        c3 c3Var = this.f264868d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreCdnTransport", "%d get cdn dns on scene end errType[%d] errCode[%d] errMsg[%s] lastGetDnsErrorTime[%d]", numValueOf, numValueOf2, numValueOf3, str, Long.valueOf(c3Var.f264882r));
        if ("doScene failed".equals(str)) {
            return;
        }
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(546L, i16 + 10, 1L, true);
        if (i16 == 0) {
            if (c3Var.f264882r > 0) {
                fVar.idkeyStat(546L, 52L, 1L, true);
                c3Var.f264882r = 0L;
                return;
            }
            return;
        }
        if (i16 != 4) {
            if (c3Var.f264882r != 0) {
                c3Var.f264882r = 0L;
                fVar.idkeyStat(546L, 51L, 1L, true);
                return;
            }
            int i18 = ((j2) n1Var).f265006g;
            boolean z16 = x8.f182599a;
            c3Var.f264882r = System.currentTimeMillis();
            c3Var.f264883s.removeMessages(1);
            q3 q3Var = c3Var.f264883s;
            q3Var.sendMessageDelayed(q3Var.obtainMessage(1, i18, 0), 30000L);
            fVar.idkeyStat(546L, 50L, 1L, true);
        }
    }
}
