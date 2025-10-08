package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.SilenceNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
class SilenceMsgComponent$1 extends IListener<SilenceNotifyEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qh f186935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SilenceMsgComponent$1(qh qhVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186935d = qhVar;
        this.__eventId = 562497440;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        byte[] bArr = ((SilenceNotifyEvent) iEvent).f52127g.f214185a;
        if (bArr != null) {
            wq4.c4 c4Var = new wq4.c4();
            try {
                c4Var.parseFrom(bArr);
                String strG = yy0.j1.g(c4Var.f396118d);
                qh qhVar = this.f186935d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr SilenceNotifyEvent callback chatRoomId[%s], current talker[%s]", strG, qhVar.f186947d.s().h1());
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strG) && strG.equals(qhVar.f186947d.s().h1())) {
                    rg0.j1.e().j(new lh(this, c4Var.f396120f, c4Var.f396122h, strG));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.SilenceMsgComponent", e16, "summerbadcr SilenceNotifyEvent callback parse:", new Object[0]);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr silenceNotifyListener callback event data is null", null);
        }
        return false;
    }
}
