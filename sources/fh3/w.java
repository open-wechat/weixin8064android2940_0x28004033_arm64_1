package fh3;

import com.tencent.mm.autogen.events.RollbackTencentNewsEvent;
import com.tencent.mm.sdk.event.IEvent;
import nt0.da;

/* loaded from: classes7.dex */
public class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RollbackTencentNewsEvent rollbackTencentNewsEvent = (RollbackTencentNewsEvent) iEvent;
        if (!(rollbackTencentNewsEvent instanceof RollbackTencentNewsEvent)) {
            return false;
        }
        long j16 = rollbackTencentNewsEvent.f52062g.f212861a;
        d0.fa(d0.ga().x0(j16, 20), 20);
        da daVarGa = d0.ga();
        if (daVarGa.f314178d.i(daVarGa.O0(20), "delete from " + daVarGa.O0(20) + " where reserved2 = " + j16)) {
            daVarGa.R0(20);
            daVarGa.doNotify();
        }
        return true;
    }
}
