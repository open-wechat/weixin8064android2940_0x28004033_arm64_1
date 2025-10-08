package rz0;

import com.tencent.mm.autogen.events.BindQQEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;

/* loaded from: classes7.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((BindQQEvent) iEvent).f51347g.getClass();
        try {
            int iO = nt0.w1.o() | 4096;
            rg0.j1.u().d().w(34, Integer.valueOf(iO));
            s53.g0 g0VarMa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma();
            ((lv0.b0) g0VarMa).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", iO, "", 0, "", 0));
            return false;
        } catch (Exception e16) {
            m2.n("MicroMsg.FriendBindQQ.EventListener", e16, "", new Object[0]);
            return false;
        }
    }
}
