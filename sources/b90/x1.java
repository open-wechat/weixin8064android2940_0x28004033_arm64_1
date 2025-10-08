package b90;

import com.tencent.mm.autogen.events.ReportScreenRecordInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.er;

/* loaded from: classes11.dex */
public class x1 extends com.tencent.mm.sdk.event.n {
    public x1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        er erVar = ((ReportScreenRecordInfoEvent) iEvent).f52035g;
        int i16 = erVar.f212736a;
        String str = erVar.f212738c;
        long j16 = erVar.f212739d;
        int i17 = erVar.f212740e;
        String str2 = erVar.f212737b;
        ((rd5.t0) rd5.t0.f344539d).h(new a90.m(i16, str, j16, i17, str2), "SIRWorker");
        return false;
    }
}
