package f01;

import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.wz;

/* loaded from: classes7.dex */
public class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        wz wzVar = ((UpdateLocalVerifySwitchEvent) iEvent).f52259g;
        d01.j.b(wzVar.f214512a, wzVar.f214513b);
        return false;
    }
}
