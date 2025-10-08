package b90;

import com.tencent.mm.autogen.events.ReportSensorDataEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.fr;

/* loaded from: classes6.dex */
public class a2 extends com.tencent.mm.sdk.event.n {
    public a2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        fr frVar = ((ReportSensorDataEvent) iEvent).f52036g;
        String str = frVar.f212860b;
        byte[] bArr = frVar.f212859a;
        ((rd5.t0) rd5.t0.f344539d).h(new a90.j(str, bArr), "SIRWorker");
        return false;
    }
}
