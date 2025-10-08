package wt1;

import com.tencent.mm.autogen.events.EmojiFileCheckerEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.o4;

/* loaded from: classes7.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        EmojiFileCheckerEvent emojiFileCheckerEvent = (EmojiFileCheckerEvent) iEvent;
        if (cu1.c.f206111b == null) {
            synchronized (cu1.c.class) {
                cu1.c.f206111b = new cu1.c();
            }
        }
        cu1.c cVar = cu1.c.f206111b;
        cVar.getClass();
        if (emojiFileCheckerEvent == null) {
            return false;
        }
        o4 o4Var = emojiFileCheckerEvent.f51448g;
        o4Var.getClass();
        rg0.j1.e().j(new cu1.b(cVar, o4Var.f213741a));
        return false;
    }
}
