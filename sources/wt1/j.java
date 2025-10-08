package wt1;

import com.tencent.mm.autogen.events.EmojiConfigEvent;
import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class j extends com.tencent.mm.sdk.event.n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int i16 = ((EmojiConfigEvent) iEvent).f51447g.f213646a;
        if (i16 == 1) {
            com.tencent.mm.smiley.s1.a().g(false);
            com.tencent.mm.smiley.d1.b().e();
            new RefreshSmileyPanelEvent().e();
        } else if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiEvent", "unknown event.", null);
        } else {
            com.tencent.mm.smiley.d1.b().e();
            new RefreshSmileyPanelEvent().e();
        }
        return false;
    }
}
