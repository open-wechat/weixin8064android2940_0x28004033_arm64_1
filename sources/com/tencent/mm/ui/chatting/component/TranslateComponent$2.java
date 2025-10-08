package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.hz;

/* loaded from: classes4.dex */
class TranslateComponent$2 extends IListener<TranslateMessageResultEvent> {

    /* renamed from: d */
    public final /* synthetic */ cj f186937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateComponent$2(cj cjVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186937d = cjVar;
        this.__eventId = -1739498572;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        TranslateMessageResultEvent translateMessageResultEvent = (TranslateMessageResultEvent) iEvent;
        if (translateMessageResultEvent instanceof TranslateMessageResultEvent) {
            hz hzVar = translateMessageResultEvent.f52244g;
            String str = hzVar.f213101d;
            int i16 = hzVar.f213098a;
            String str2 = hzVar.f213103f;
            int i17 = i16 == 5 ? 2000 : 0;
            int i18 = hzVar.f213102e;
            if (i18 == 1 || i18 == 0) {
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new fj(this, i16, str, translateMessageResultEvent, str2), i17);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.TranslateComponent", "type error, %s", Integer.valueOf(i18));
            }
        }
        return false;
    }
}
