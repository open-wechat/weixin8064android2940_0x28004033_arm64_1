package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.autogen.events.EmojiUpdatePanelEvent;
import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class qm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final nx4.c f192193d;

    public qm(nx4.c cVar) {
        this.f192193d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemEmojiBase$EmojiCaptureTipsClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiCaptureTipsClickListener", "onClick: ", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EMOJI_CAPTURE_PANEL_FROM_TIPS_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15982, 24, 0, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, 0);
        EmojiUpdatePanelEvent emojiUpdatePanelEvent = new EmojiUpdatePanelEvent();
        emojiUpdatePanelEvent.f51452g.f214072a = 2;
        emojiUpdatePanelEvent.e();
        new RefreshSmileyPanelEvent().e();
        boolean z16 = emojiUpdatePanelEvent.f51453h.f214143a;
        nx4.c cVar = this.f192193d;
        if (!z16) {
            hs4.c.f264708b.a(-29414086, "capture");
            ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e.setDefaultSmileyByDetail("capture");
        }
        ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e.V0();
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[scrollToLast]0", null);
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) cVar.f315265m;
        chattingUIFragment.getClass();
        chattingUIFragment.K0(false, Looper.myLooper() != Looper.getMainLooper(), true);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemEmojiBase$EmojiCaptureTipsClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
