package me4;

import com.tencent.mm.autogen.events.ReceiveCommonPayAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Table;
import dl.vp;

/* loaded from: classes7.dex */
public final class x0 extends com.tencent.mm.sdk.event.n {
    public x0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReceiveCommonPayAppMsgEvent event = (ReceiveCommonPayAppMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("ReceiveCommonPayAppMsgEvent: ");
        vp vpVar = event.f52000g;
        sb6.append(vpVar.f214392b);
        sb6.append(", ");
        sb6.append(vpVar.f214391a);
        m2.j("MicroMsg.ReceiveCommonPayAppMsgEventListener", sb6.toString(), null);
        if (!x8.K0(vpVar.f214392b) && vpVar.f214391a >= 0) {
            try {
                oh5.g gVar = t13.g.f360236a;
                Table table = (Table) ((oh5.n) t13.g.f360238c).getValue();
                da5.u uVar = new da5.u();
                uVar.f209741a = vpVar.f214392b;
                uVar.f209742b = Long.valueOf(vpVar.f214391a);
                uVar.f209743c = vpVar.f214393c;
                table.insertOrReplaceObject(uVar);
            } catch (Exception e16) {
                m2.n("MicroMsg.ReceiveCommonPayAppMsgEventListener", e16, "", new Object[0]);
            }
        }
        return false;
    }
}
