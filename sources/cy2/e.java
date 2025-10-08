package cy2;

import bv4.n0;
import com.tencent.mm.autogen.events.ReceiveHoneyPayAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.wp;
import dy2.h;

/* loaded from: classes4.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReceiveHoneyPayAppMsgEvent receiveHoneyPayAppMsgEvent = (ReceiveHoneyPayAppMsgEvent) iEvent;
        wp wpVar = receiveHoneyPayAppMsgEvent.f52001g;
        m2.j("ReceiveHoneyPayAppMsgEventIListener", "receive honey pay msg: %s, %s", wpVar.f214490b, Long.valueOf(wpVar.f214489a));
        wp wpVar2 = receiveHoneyPayAppMsgEvent.f52001g;
        if (x8.K0(wpVar2.f214490b) || wpVar2.f214489a <= -1) {
            return false;
        }
        if (!x8.K0(wpVar2.f214492d)) {
            String strJ = h.j(wpVar2.f214491c, wpVar2.f214492d, 6);
            if (strJ.equals(wpVar2.f214491c)) {
                wpVar2.f214491c = null;
            } else {
                wpVar2.f214491c = strJ;
            }
        }
        dy2.b bVar = new dy2.b();
        bVar.field_msgId = wpVar2.f214489a;
        bVar.field_payMsgId = wpVar2.f214490b;
        ((dy2.c) ((zx2.f) n0.c(zx2.f.class)).f447891d.a()).insert(bVar);
        return false;
    }
}
