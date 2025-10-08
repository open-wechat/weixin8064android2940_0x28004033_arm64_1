package p20;

import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.u2;

/* loaded from: classes6.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdatePreOperationEvent checkResUpdatePreOperationEvent = (CheckResUpdatePreOperationEvent) iEvent;
        int i16 = checkResUpdatePreOperationEvent.f51402g.f214200a;
        if (i16 != 200) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(i16);
        u2 u2Var = checkResUpdatePreOperationEvent.f51402g;
        m2.j("MicroMsg.WxPayGetA8KeyResUpdateOperationListener", "get notify res type:%d subType:%d operation:%d", numValueOf, Integer.valueOf(u2Var.f214201b), Integer.valueOf(u2Var.f214202c));
        if (u2Var.f214202c == 0) {
            boolean z16 = x8.f182599a;
            w.f323741d = System.currentTimeMillis();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 0);
        }
        return true;
    }
}
