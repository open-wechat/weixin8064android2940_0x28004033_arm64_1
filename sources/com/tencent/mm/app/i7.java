package com.tencent.mm.app;

import nt0.n8;
import wq4.ce3;
import wq4.de3;

/* loaded from: classes7.dex */
public class i7 implements com.tencent.mm.modelbase.u0 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n8.e().s(1145, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "onSceneEnd(GetServiceNotifyOptions), errType : %d, errCode : %d, errMsg : %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0 && n1Var.getType() == 1145) {
            vt0.t0 t0Var = (vt0.t0) ((vt0.i0) n1Var);
            com.tencent.mm.modelbase.o oVar = t0Var.f385991d;
            if ((((ce3) oVar.f66620a.f66594a).f396350d & 1) == 0) {
                return;
            }
            boolean z16 = ((de3) oVar.f66621b.f66604a).f397301d;
            com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC;
            if (z16 != r2VarQ.o(y2Var, true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "service notify message notice switch changed(to : %b)", Boolean.valueOf(z16));
                n8.b().q().x(y2Var, Boolean.valueOf(z16));
                mh0.g.f304931a.i("USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC", z16);
                ((tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class)).B3(new Object());
            }
            boolean z17 = ((de3) t0Var.f385991d.f66621b.f66604a).f397303f;
            com.tencent.mm.storage.r2 r2VarQ2 = n8.b().q();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC;
            if (z17 != r2VarQ2.o(y2Var2, true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "wxa custom session notify message notice switch changed(to : %b)", Boolean.valueOf(z17));
                n8.b().q().x(y2Var2, Boolean.valueOf(z17));
                mh0.g.f304931a.i("USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC", z17);
                ((tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class)).B3(new Object());
            }
        }
    }
}
