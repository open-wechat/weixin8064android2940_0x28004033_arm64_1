package wt1;

import com.tencent.mm.autogen.events.RePullEmojiInfoDescEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import dl.op;

/* loaded from: classes10.dex */
public class w2 extends com.tencent.mm.sdk.event.n {
    public w2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        op opVar;
        RePullEmojiInfoDescEvent rePullEmojiInfoDescEvent = (RePullEmojiInfoDescEvent) iEvent;
        if (rePullEmojiInfoDescEvent == null || (opVar = rePullEmojiInfoDescEvent.f51993g) == null) {
            return false;
        }
        String str = opVar.f213781a;
        if (x8.K0(str)) {
            return false;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        if (!r4.f().b().O0(str)) {
            return false;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).fa().g();
        return false;
    }
}
