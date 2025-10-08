package wt1;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ds;

/* loaded from: classes7.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
        if (!(revokeMsgEvent instanceof RevokeMsgEvent)) {
            return false;
        }
        if (revokeMsgEvent.f52060g.f212649a != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiRevokeMsgListener", "has handle in sys cmd msg extension.", null);
            return false;
        }
        com.tencent.mm.feature.emoji.b0 b0Var = (com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class);
        ds dsVar = revokeMsgEvent.f52060g;
        long j16 = dsVar.f212653e;
        b0Var.f62369g.put(Long.valueOf(j16), dsVar.f212650b);
        return false;
    }
}
