package p20;

import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.u2;

/* loaded from: classes6.dex */
public final class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdatePreOperationEvent event = (CheckResUpdatePreOperationEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        u2 u2Var = event.f51402g;
        int i16 = u2Var.f214200a;
        if (i16 != 216) {
            return false;
        }
        m2.j("MicroMsg.WxPayWPHKUrlResUpdateOperationListener", "get notify res type:%d subType:%d operation:%d", Integer.valueOf(i16), Integer.valueOf(u2Var.f214201b), Integer.valueOf(u2Var.f214202c));
        if (u2Var.f214202c != 0) {
            return false;
        }
        m2.j("MicroMsg.WxPayWPHKUrlResUpdateOperationListener", "report get res update", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1882, 113);
        return false;
    }
}
