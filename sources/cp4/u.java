package cp4;

import com.tencent.mm.autogen.events.GetEmojiIsUseUnicodeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes6.dex */
public class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetEmojiIsUseUnicodeEvent getEmojiIsUseUnicodeEvent = (GetEmojiIsUseUnicodeEvent) iEvent;
        try {
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b() != null) {
                x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("AndroidUseUnicodeEmoji"), 0);
            }
        } catch (Exception unused) {
        }
        getEmojiIsUseUnicodeEvent.f51738g.getClass();
        return false;
    }
}
