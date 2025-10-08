package ut;

import com.tencent.mm.autogen.events.BackupGetA8keyRedirectEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class u1 extends com.tencent.mm.sdk.event.n {
    public u1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BackupGetA8keyRedirectEvent backupGetA8keyRedirectEvent = (BackupGetA8keyRedirectEvent) iEvent;
        if (backupGetA8keyRedirectEvent == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive BackupGetA8keyRedirectEvent.", null);
        String url = backupGetA8keyRedirectEvent.f51339g.f213207a;
        if (!((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).da()) {
            tg1.d.a(2).c(url);
            return false;
        }
        u1$$a u1__a = new u1$$a();
        kotlin.jvm.internal.o.g(url, "url");
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return false;
        }
        kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.v(url, u1__a, null), 3, null);
        return false;
    }
}
