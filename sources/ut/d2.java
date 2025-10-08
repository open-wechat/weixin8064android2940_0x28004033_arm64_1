package ut;

import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class d2 extends com.tencent.mm.sdk.event.n {
    public d2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        tg1.d.a(1).c(Boolean.valueOf(((BackupProcessMgrExitEvent) iEvent).f51340g.f213367a));
        return false;
    }
}
