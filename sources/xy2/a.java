package xy2;

import com.tencent.mm.autogen.events.CheckIPCallIsStartedEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes11.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckIPCallIsStartedEvent checkIPCallIsStartedEvent = (CheckIPCallIsStartedEvent) iEvent;
        if (!(checkIPCallIsStartedEvent instanceof CheckIPCallIsStartedEvent)) {
            return false;
        }
        checkIPCallIsStartedEvent.f51397g.f213808a = com.tencent.mm.plugin.ipcall.model.r.Ia().d();
        return false;
    }
}
