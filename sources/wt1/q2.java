package wt1;

import com.tencent.mm.autogen.events.GifErrorCodeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class q2 extends com.tencent.mm.sdk.event.n {
    public q2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        switch (((GifErrorCodeEvent) iEvent).f51769g.f214644a) {
            case 101:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 3L, 1L, false);
                break;
            case 102:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 4L, 1L, false);
                break;
            case 104:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 6L, 1L, false);
                break;
            case 105:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 7L, 1L, false);
                break;
            case 106:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 8L, 1L, false);
                break;
            case 107:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 9L, 1L, false);
                break;
            case 108:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 10L, 1L, false);
                break;
            case 109:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 11L, 1L, false);
                break;
            case 110:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 12L, 1L, false);
                break;
            case 111:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 13L, 1L, false);
                break;
            case 112:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 14L, 1L, false);
                break;
            case 113:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(401L, 15L, 1L, false);
                break;
        }
        return false;
    }
}
