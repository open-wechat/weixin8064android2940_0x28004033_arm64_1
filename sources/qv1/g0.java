package qv1;

import bv4.n0;
import com.tencent.mm.autogen.events.ExDeviceUploadXlogEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import rg0.j1;

/* loaded from: classes10.dex */
public class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExDeviceUploadXlogEvent exDeviceUploadXlogEvent = (ExDeviceUploadXlogEvent) iEvent;
        if (!j1.b().m()) {
            m2.j("RtosOnXlogUploadEvent", "account not ready", null);
            return false;
        }
        mm3.e eVar = (mm3.e) n0.c(mm3.e.class);
        exDeviceUploadXlogEvent.f51534g.getClass();
        sm3.l lVar = (sm3.l) eVar;
        lVar.getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "onXlogUpload", null);
        if (x8.K0(lVar.f357508f) || x8.K0(lVar.f357507e)) {
            return false;
        }
        com.tencent.mm.ipcinvoker.d0.f(z9.f182653e, new IPCString(null), om3.p.class);
        return false;
    }
}
