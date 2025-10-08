package h43;

import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class j0 extends com.tencent.mm.sdk.event.n {
    public j0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws ExecutionException, InterruptedException {
        if (!"clicfg_masssend_image_migration_enabled".equals(((ConfigUpdatedEvent) iEvent).f51420g.f213570a)) {
            return false;
        }
        if (k0.ma()) {
            m2.j("MicroMsg.SubCoreMassSend", "Enable MassSend image migration", null);
            f0.c(false);
        }
        return true;
    }
}
