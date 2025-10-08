package ac0;

import com.tencent.mm.autogen.events.WebviewReportTmplTransferEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class z1 extends com.tencent.mm.sdk.event.n {
    public z1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WebviewReportTmplTransferEvent webviewReportTmplTransferEvent = (WebviewReportTmplTransferEvent) iEvent;
        if (!(webviewReportTmplTransferEvent instanceof WebviewReportTmplTransferEvent)) {
            return false;
        }
        tj4.a.b(974, webviewReportTmplTransferEvent.f52337g.f214441a, 1, false);
        return true;
    }
}
