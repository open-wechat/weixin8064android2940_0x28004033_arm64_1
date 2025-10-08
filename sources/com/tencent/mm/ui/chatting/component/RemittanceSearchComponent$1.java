package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.ScrollChattingUIConversationListEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.gt;

/* loaded from: classes7.dex */
class RemittanceSearchComponent$1 extends IListener<ScrollChattingUIConversationListEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f186934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemittanceSearchComponent$1(eg egVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186934d = egVar;
        this.__eventId = -477523102;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ScrollChattingUIConversationListEvent scrollChattingUIConversationListEvent = (ScrollChattingUIConversationListEvent) iEvent;
        gt gtVar = scrollChattingUIConversationListEvent.f52089g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RemittanceSearchComponent", "ScrollChattingUIConversationList: %s, %s", gtVar.f212960a, Long.valueOf(gtVar.f212961b));
        eg egVar = this.f186934d;
        egVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = jCurrentTimeMillis - egVar.f187325e < 1200;
        egVar.f187325e = jCurrentTimeMillis;
        if (!z16) {
            nx4.c cVar = egVar.f186947d;
            cVar.f315268p = true;
            hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
            gt gtVar2 = scrollChattingUIConversationListEvent.f52089g;
            ((com.tencent.mm.ui.chatting.adapter.k) wVar).O0(gtVar2.f212962c, gtVar2.f212961b, true, false, false, 0, false, hy4.m.ACTION_POSITION);
            if (egVar.f186947d.o() != null) {
                egVar.f186947d.o().postDelayed(new dg(this), 220L);
            }
        }
        return false;
    }
}
