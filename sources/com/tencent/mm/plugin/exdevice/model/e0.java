package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceGetTicketEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.c6;
import java.util.Iterator;
import wq4.p73;
import wq4.q73;
import wq4.tl3;

/* loaded from: classes.dex */
public class e0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExDeviceGetTicketEvent f93335d;

    public e0(o0 o0Var, ExDeviceGetTicketEvent exDeviceGetTicketEvent) {
        this.f93335d = exDeviceGetTicketEvent;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        String str3;
        com.tencent.mm.protobuf.f fVar;
        ExDeviceGetTicketEvent exDeviceGetTicketEvent = this.f93335d;
        if (n1Var == null || n1Var.getType() != 543) {
            c6 c6Var = exDeviceGetTicketEvent.f51488h;
            c6Var.f212466a = true;
            c6Var.f212467b = null;
            Runnable runnable = exDeviceGetTicketEvent.f181874d;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        rg0.j1.n().f345592b.s(543, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "getTicketSceneEndImpl errType = [%s], errCode = [%s]\uff0c errMsg = [%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
            c6 c6Var2 = exDeviceGetTicketEvent.f51488h;
            c6Var2.f212466a = true;
            c6Var2.f212467b = null;
            Runnable runnable2 = exDeviceGetTicketEvent.f181874d;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "getTicketSceneEndImpl errType = [%s], errCode = [%s]\uff0c errMsg = [%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.modelbase.o oVar = ((t2) n1Var).f93523d;
        Iterator it = ((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (p73) fVar).f407162d.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            q73 q73Var = (q73) it.next();
            if (q73Var != null) {
                tl3 tl3Var = q73Var.f408082e;
                if (tl3Var != null) {
                    str3 = tl3Var.f410857e;
                    str2 = tl3Var.f410856d;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if (q73Var.f408081d != 0 || x8.K0(q73Var.f408083f)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "deviceId(%s) get ticket fail. ret=%d, ticket=%s", str3, Integer.valueOf(q73Var.f408081d), q73Var.f408083f);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "GetHardDeviceOperTicket end. deviceId=%s, deviceType=%s, ticket=%s, oper=%d", str3, str2, q73Var.f408083f, Integer.valueOf(q73Var.f408084g));
                    c6 c6Var3 = exDeviceGetTicketEvent.f51488h;
                    c6Var3.f212466a = true;
                    c6Var3.f212467b = q73Var.f408083f;
                    Runnable runnable3 = exDeviceGetTicketEvent.f181874d;
                    if (runnable3 != null) {
                        runnable3.run();
                        z16 = true;
                    }
                }
            }
        }
        if (z16) {
            return;
        }
        c6 c6Var4 = exDeviceGetTicketEvent.f51488h;
        c6Var4.f212466a = true;
        c6Var4.f212467b = null;
        Runnable runnable4 = exDeviceGetTicketEvent.f181874d;
        if (runnable4 != null) {
            runnable4.run();
        }
    }
}
