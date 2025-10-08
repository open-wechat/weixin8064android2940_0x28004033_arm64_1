package y62;

import com.tencent.mm.autogen.mmdata.rpt.FinderLivePAGStatisticReportStruct;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes14.dex */
public final class gm extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f430743m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430743m = "LivePAGReportController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
        s65.k2 k2Var = s65.k2.f352543a;
        s65.h2 h2Var = (s65.h2) ((oh5.n) s65.k2.f352544b).getValue();
        long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
        long j17 = h2Var.f352478a;
        if (j17 == j16) {
            return;
        }
        if (j17 != 0) {
            h2Var.f352478a = 0L;
        }
        h2Var.f352478a = j16;
        h2Var.f352479b = new s65.g2(j16, 0, 0, 0.0d, 0.0d, 0, 0, 0.0d, 0.0d, x41.g.CTRL_INDEX, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        s65.g2 g2Var;
        super.onLiveDeactivate();
        s65.k2 k2Var = s65.k2.f352543a;
        s65.h2 h2Var = (s65.h2) ((oh5.n) s65.k2.f352544b).getValue();
        if (h2Var.f352478a == 0) {
            g2Var = null;
        } else {
            h2Var.f352478a = 0L;
            g2Var = h2Var.f352479b;
        }
        if (g2Var != null) {
            long j16 = g2Var.f352446a;
            if (j16 != 0) {
                FinderLivePAGStatisticReportStruct finderLivePAGStatisticReportStruct = new FinderLivePAGStatisticReportStruct();
                finderLivePAGStatisticReportStruct.f54428f = finderLivePAGStatisticReportStruct.b("LiveId", ah0.v.t(j16), true);
                int i16 = g2Var.f352451f;
                finderLivePAGStatisticReportStruct.f54426d = i16;
                if (i16 > 0) {
                    finderLivePAGStatisticReportStruct.f54429g = (long) ((g2Var.f352454i * 1000.0d) / g2Var.f352452g);
                    finderLivePAGStatisticReportStruct.f54431i = (long) (g2Var.f352453h * 1000.0d);
                }
                int i17 = g2Var.f352447b;
                finderLivePAGStatisticReportStruct.f54427e = i17;
                if (i17 > 0) {
                    finderLivePAGStatisticReportStruct.f54430h = (long) ((g2Var.f352450e * 1000.0d) / g2Var.f352448c);
                    finderLivePAGStatisticReportStruct.f54432j = (long) (g2Var.f352449d * 1000.0d);
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f430743m, "report31499 liveId:" + finderLivePAGStatisticReportStruct.f54428f + ", mainGiftPagCnt:" + finderLivePAGStatisticReportStruct.f54426d + ", mainGiftPagAvgFrameTimeF:" + finderLivePAGStatisticReportStruct.f54429g + ", mainGiftPagAvgFrameTimeMaxF:" + finderLivePAGStatisticReportStruct.f54431i + ",mainGiftRfxCnt:" + finderLivePAGStatisticReportStruct.f54427e + ", mainGiftRfxAvgFrameTimeF:" + finderLivePAGStatisticReportStruct.f54430h + ", mainGiftRfxAvgFrameTimeMaxF:" + finderLivePAGStatisticReportStruct.f54432j, null);
                finderLivePAGStatisticReportStruct.k();
            }
        }
    }
}
