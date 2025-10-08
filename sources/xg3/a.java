package xg3;

import com.tencent.mm.autogen.events.BindQQEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import nt0.w1;
import r53.i3;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BindQQEvent bindQQEvent = (BindQQEvent) iEvent;
        if (bindQQEvent instanceof BindQQEvent) {
            bindQQEvent.f51347g.getClass();
            String str = (String) rg0.j1.u().d().m(y2.USERINFO_EXT_BIND_XMAIL_STRING_SYNC, null);
            m2.j("MicroMsg.QQMail.EventListener", "unbind qq, bindXMail is [%s]", str);
            if (x8.K0(str)) {
                try {
                    rg0.j1.u().d().w(17, 2);
                    int iO = w1.o() | 1;
                    rg0.j1.u().d().w(34, Integer.valueOf(iO));
                    ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", iO, "", 0, "", 0));
                    yg3.e.b();
                } catch (Exception e16) {
                    m2.n("MicroMsg.QQMail.EventListener", e16, "", new Object[0]);
                }
            }
        } else {
            m2.f("MicroMsg.QQMail.EventListener", "not bind qq event", null);
        }
        return false;
    }
}
