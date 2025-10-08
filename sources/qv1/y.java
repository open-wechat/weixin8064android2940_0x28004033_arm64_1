package qv1;

import bv4.n0;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes10.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int i16;
        LogoutEvent logoutEvent = (LogoutEvent) iEvent;
        if (logoutEvent instanceof LogoutEvent) {
            m2.j("RtosLogoutEvent", "Logout Event callback. reason:%d ", Integer.valueOf(logoutEvent.f51831g.f213154a));
            int i17 = logoutEvent.f51831g.f213154a;
            if (i17 == 0 || i17 == 1 || i17 == 3) {
                sm3.l lVar = (sm3.l) ((mm3.e) n0.c(mm3.e.class));
                if (!x8.K0(lVar.f357508f) && !x8.K0(lVar.f357507e) && ((i16 = lVar.f357509g.f338139d) == 1 || i16 == 10)) {
                    m2.j("MicroMsg.Rtos.RtosServiceImpl", "logout", null);
                    com.tencent.mm.ipcinvoker.d0.f(z9.f182653e, new IPCVoid(), om3.z.class);
                    lVar.Ca();
                    lVar.f357515p = false;
                }
                ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).da();
            }
        }
        return false;
    }
}
