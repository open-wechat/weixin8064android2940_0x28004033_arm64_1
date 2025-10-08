package m24;

import com.tencent.mm.autogen.events.GetJDUrlEvent;
import com.tencent.mm.plugin.subapp.jdbiz.q;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;

/* loaded from: classes9.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetJDUrlEvent getJDUrlEvent = (GetJDUrlEvent) iEvent;
        if (getJDUrlEvent == null) {
            return false;
        }
        getJDUrlEvent.f51749g.f212700a = q.ga().ya();
        return false;
    }
}
