package tk3;

import com.tencent.mm.autogen.events.ReceiveTransferAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.aq;
import nt0.w1;
import sn0.g0;

/* loaded from: classes10.dex */
public class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReceiveTransferAppMsgEvent receiveTransferAppMsgEvent = (ReceiveTransferAppMsgEvent) iEvent;
        rk3.p pVarDa = rk3.p.da();
        pVarDa.getClass();
        Long lValueOf = Long.valueOf(receiveTransferAppMsgEvent.f52005g.f212330b);
        aq aqVar = receiveTransferAppMsgEvent.f52005g;
        m2.j("MicroMsg.SubCoreRemittance", "do insert transfer record: %s, %s", lValueOf, aqVar.f212329a);
        rn0.q qVar = aqVar.f212332d;
        if (qVar != null) {
            m2.j("MicroMsg.SubCoreRemittance", "do insert transfer paysubtype: %s", Integer.valueOf(qVar.H0));
            int i16 = aqVar.f212332d.H0;
            if (i16 == 5 || i16 == 25) {
                yk3.a aVar = new yk3.a();
                aVar.field_msgId = aqVar.f212330b;
                aVar.field_transferId = aqVar.f212329a;
                rk3.p.da().fa().insert(aVar);
            }
            i8 i8VarCh = g0.ch(aqVar.f212331c, aqVar.f212330b);
            yk3.c cVarX0 = pVarDa.ma().x0(aqVar.f212329a);
            if (cVarX0 != null) {
                cVarX0.field_receiveStatus = aqVar.f212332d.H0;
                pVarDa.ma().replace(cVarX0);
                if (i8VarCh != null && !i8VarCh.V0().equals(w1.s())) {
                    pVarDa.Ba(i8VarCh.V0(), i8VarCh, null);
                }
            } else if (i8VarCh != null && !i8VarCh.V0().equals(w1.s())) {
                yk3.c cVar = new yk3.c();
                cVar.field_locaMsgId = aqVar.f212330b;
                rn0.q qVar2 = aqVar.f212332d;
                cVar.field_transferId = qVar2.K0;
                cVar.field_receiveStatus = qVar2.H0;
                cVar.field_isSend = false;
                cVar.field_talker = i8VarCh.V0();
                cVar.field_invalidtime = aqVar.f212332d.L0;
                cVar.field_receiveTime = i8VarCh.getCreateTime();
                rn0.q qVarU = rn0.q.u(i8VarCh.j());
                if (qVarU != null) {
                    cVar.field_receiverName = ((rn0.n) qVarU.x(rn0.n.class)).f347372c;
                }
                pVarDa.ma().replace(cVar);
                pVarDa.Ba(i8VarCh.V0(), i8VarCh, null);
            }
        }
        return false;
    }
}
