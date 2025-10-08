package com.tencent.mm.view.manager;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.EmojiUpdatePanelEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
class SmileyPanelManager$9 extends IListener<EmojiUpdatePanelEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f200263d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmileyPanelManager$9(d dVar, y yVar) {
        super(yVar);
        this.f200263d = dVar;
        this.__eventId = 281399509;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        EmojiUpdatePanelEvent emojiUpdatePanelEvent = (EmojiUpdatePanelEvent) iEvent;
        int i16 = emojiUpdatePanelEvent.f51452g.f214072a;
        String str = i16 == 1 ? "custom" : i16 == 2 ? "capture" : null;
        if (x8.K0(str)) {
            return false;
        }
        x3.i(new n(this, str), 500L);
        emojiUpdatePanelEvent.f51453h.f214143a = true;
        return false;
    }
}
