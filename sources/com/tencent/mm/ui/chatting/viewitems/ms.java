package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.VoipEvent;
import dl.x00;

/* loaded from: classes7.dex */
public class ms extends com.tencent.mm.ui.chatting.q5 {
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b7  */
    @Override // com.tencent.mm.ui.chatting.q5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r20, nx4.c r21, com.tencent.mm.storage.i8 r22) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ms.a(android.view.View, nx4.c, com.tencent.mm.storage.i8):void");
    }

    public final void b(gt gtVar) {
        gtVar.f180291a.C1(6);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(gtVar.f180291a.getMsgId(), gtVar.f180291a);
        nx4.c cVar = this.f190062d;
        com.tencent.mm.ui.chatting.component.n8 n8Var = (com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class));
        n8Var.getClass();
        try {
            if (n8Var.f187816e.o0()) {
                n8Var.f187816e.setBottomPanelVisibility(8);
            }
        } catch (Exception unused) {
        }
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = gtVar.f180291a.V0();
        x00Var.f214527d = cVar.g();
        x00Var.f214529f = 2;
        voipEvent.e();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = 3;
        objArr[1] = 1;
        String str = gtVar.f180291a.G;
        objArr[2] = Integer.valueOf((str == null || str.length() <= 0) ? 1 : 3);
        g0Var.c(11033, objArr);
    }
}
