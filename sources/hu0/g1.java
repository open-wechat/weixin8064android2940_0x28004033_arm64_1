package hu0;

import com.tencent.mm.sdk.platformtools.d4;
import nt0.c8;
import nt0.x7;

/* loaded from: classes13.dex */
public class g1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f264929d;

    public g1(h1 h1Var) {
        this.f264929d = h1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        h1 h1Var = this.f264929d;
        int i16 = h1Var.f264941g;
        if (i16 == 0 && h1Var.f264942h == 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "CdnDataFlowStat id:%s send:%d recv:%d", h1Var.f264943i, Integer.valueOf(i16), Integer.valueOf(h1Var.f264942h));
        c8 c8Var = x7.f314543a;
        if (c8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "getNetStat null", null);
            return false;
        }
        ((com.tencent.mm.modelstat.v0) c8Var).a(h1Var.f264942h, h1Var.f264941g, 0);
        h1Var.f264941g = 0;
        h1Var.f264942h = 0;
        return true;
    }
}
