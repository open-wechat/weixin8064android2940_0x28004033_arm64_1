package qv1;

import bv4.n0;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import rg0.j1;

/* loaded from: classes10.dex */
public class a0 extends com.tencent.mm.sdk.event.n {
    public a0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AppActiveEvent appActiveEvent = (AppActiveEvent) iEvent;
        if (!j1.b().m()) {
            m2.j("RtosOnForegroundListener", "account not ready", null);
            return false;
        }
        mm3.e eVar = (mm3.e) n0.c(mm3.e.class);
        Boolean boolValueOf = Boolean.valueOf(appActiveEvent.f51323g.f213887a);
        sm3.l lVar = (sm3.l) eVar;
        lVar.getClass();
        boolean zBooleanValue = boolValueOf.booleanValue();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "onForegroundChange isForeground:%b errorcode:%d", Boolean.valueOf(zBooleanValue), Integer.valueOf(lVar.f357509g.f338139d));
        if (x8.K0(lVar.f357508f) || x8.K0(lVar.f357507e)) {
            return false;
        }
        int i16 = lVar.f357509g.f338139d;
        if (i16 != 1 && i16 != 10) {
            return false;
        }
        com.tencent.mm.ipcinvoker.d0.f(z9.f182653e, new IPCBoolean(zBooleanValue), om3.o.class);
        return false;
    }
}
