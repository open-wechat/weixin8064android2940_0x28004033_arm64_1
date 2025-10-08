package cp4;

import com.tencent.mm.autogen.events.EmojiUnicodeConfUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes6.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("AndroidUseUnicodeEmoji"), 0);
        EmojiUnicodeConfUpdateEvent emojiUnicodeConfUpdateEvent = new EmojiUnicodeConfUpdateEvent();
        emojiUnicodeConfUpdateEvent.f51451g.getClass();
        emojiUnicodeConfUpdateEvent.e();
        return false;
    }
}
