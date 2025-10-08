package ut;

import android.content.Context;
import com.tencent.mm.autogen.events.BackupUSBStopActionEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class n2 extends com.tencent.mm.sdk.event.n {
    public n2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BackupUSBStopActionEvent backupUSBStopActionEvent = (BackupUSBStopActionEvent) iEvent;
        if (backupUSBStopActionEvent == null) {
            return false;
        }
        tg1.d.a(-1).c((Context) backupUSBStopActionEvent.f51342g.f213555a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive BackupUSBStopActionEvent.", null);
        return false;
    }
}
