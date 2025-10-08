package wt1;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class t2 extends com.tencent.mm.sdk.event.n {
    public t2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ManualAuthEvent manualAuthEvent = (ManualAuthEvent) iEvent;
        if (manualAuthEvent == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiEvent", "manualAuthEventListener callback", null);
        if (!manualAuthEvent.f51837g.f213769a) {
            return false;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN;
        Boolean bool = Boolean.TRUE;
        r2VarD.x(y2Var, bool);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_CAPTURE_EMOJI_BATCH_DOWNLOAD_BOOLEAN, bool);
        return false;
    }
}
