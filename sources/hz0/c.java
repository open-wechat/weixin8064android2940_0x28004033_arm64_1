package hz0;

import com.tencent.mm.autogen.events.CloseAAEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d3;
import rg0.j1;

/* loaded from: classes4.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CloseAAEvent closeAAEvent = (CloseAAEvent) iEvent;
        d3 d3Var = closeAAEvent.f51411g;
        m2.j("CloseAAEventIListener", "closeAAEvent callback, billNo: %s, chatroom: %s", d3Var.f212550a, d3Var.f212551b);
        d3 d3Var2 = closeAAEvent.f51411g;
        if (x8.K0(d3Var2.f212550a) || x8.K0(d3Var2.f212551b)) {
            return false;
        }
        iz0.s sVar = new iz0.s();
        iz0.p pVar = sVar.f275185a;
        pVar.getClass();
        j1.i();
        j1.n().f345592b.a(1530, pVar);
        String str = d3Var2.f212550a;
        String str2 = d3Var2.f212551b;
        long j16 = d3Var2.f212552c;
        iz0.q qVar = sVar.f275187c;
        qVar.getClass();
        ((e65.q) ((e65.q) e65.u.h(str, 3, str2, Long.valueOf(j16))).u(qVar).i(new b(this, sVar))).p(new a(this, sVar));
        return false;
    }
}
