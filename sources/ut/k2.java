package ut;

import com.tencent.mm.autogen.events.BackupStartMergeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class k2 extends com.tencent.mm.sdk.event.n {
    public k2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BackupStartMergeEvent backupStartMergeEvent = (BackupStartMergeEvent) iEvent;
        if (backupStartMergeEvent == null) {
            return false;
        }
        dl.l0 l0Var = backupStartMergeEvent.f51341g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive msgSynchronizeStartEvent, op:%d.", Integer.valueOf(l0Var.f213456a));
        int i16 = l0Var.f213456a;
        if (i16 == 1) {
            if (!vs4.c.a()) {
                return false;
            }
            zf1.l.f444561a = true;
            x3.h(new g2(this));
            return false;
        }
        if (i16 == 2) {
            if (bg1.d.i().j().h()) {
                rg0.j1.e().j(new i2(this));
                return false;
            }
            x3.h(new h2(this));
            return false;
        }
        if (i16 != 3) {
            return false;
        }
        zf1.l.i();
        zf1.l.l(zf1.l.p());
        zf1.l.l(zf1.l.q());
        x3.h(new j2(this));
        return false;
    }
}
