package gq3;

import com.tencent.mm.autogen.events.ReportClickFindFriendShakeEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReportClickFindFriendShakeEvent reportClickFindFriendShakeEvent = (ReportClickFindFriendShakeEvent) iEvent;
        if (!(reportClickFindFriendShakeEvent instanceof ReportClickFindFriendShakeEvent)) {
            m2.e("MicroMsg.OnReportClickFindFriendShake", "mismatch event listener for ReportClickFindFriendShakeEvent", null);
            return false;
        }
        g0 g0Var = g0.INSTANCE;
        reportClickFindFriendShakeEvent.f52030g.getClass();
        g0Var.c(10221, 1);
        return false;
    }
}
