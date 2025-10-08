package b90;

import com.tencent.mm.autogen.events.ReportCCDataByFinderEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.yq;

/* loaded from: classes6.dex */
public class r1 extends com.tencent.mm.sdk.event.n {
    public r1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        yq yqVar;
        ReportCCDataByFinderEvent reportCCDataByFinderEvent = (ReportCCDataByFinderEvent) iEvent;
        if (reportCCDataByFinderEvent == null || (yqVar = reportCCDataByFinderEvent.f52029g) == null) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new a90.l(yqVar.f214673a), "SIRWorker");
        return false;
    }
}
