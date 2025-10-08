package ak;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c1 extends com.tencent.mm.sdk.event.n {
    public c1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.RequestAccountSyncEventListener", "requestAccountSync()", null);
        if (a3.f181960a != null) {
            return true;
        }
        m2.s("MicroMsg.RequestAccountSyncEventListener", "MMApplicationContext.getContext() == null", null);
        return false;
    }
}
