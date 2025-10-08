package se3;

import bv4.n0;
import com.tencent.mm.autogen.events.ReceivePocketMoneyAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.zp;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReceivePocketMoneyAppMsgEvent event = (ReceivePocketMoneyAppMsgEvent) iEvent;
        o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("ReceivePocketMoneyAppMsgEvent: ");
        zp zpVar = event.f52004g;
        sb6.append(zpVar.f214776b);
        sb6.append(", ");
        sb6.append(zpVar.f214775a);
        m2.j("MicroMsg.ReceivePocketMoneyAppMsgEventListener", sb6.toString(), null);
        if (x8.K0(zpVar.f214776b) || zpVar.f214775a < 0) {
            return false;
        }
        bv4.m mVarC = n0.c(l.class);
        o.f(mVarC, "getService(...)");
        ue3.a aVar = new ue3.a();
        aVar.field_msgId = zpVar.f214775a;
        aVar.field_payMsgId = zpVar.f214776b;
        ((l) mVarC).f355201d.insert(aVar);
        return false;
    }
}
