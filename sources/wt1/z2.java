package wt1;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class z2 extends com.tencent.mm.sdk.event.n {
    public z2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiStorageMgr", "RefreshSmileyPanelEvent was arrived before login, ignore it.", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "REFRESH_PANEL_EVENT", null);
        bq.t tVarG = bq.t.g();
        tVarG.l(true);
        tVarG.n(true);
        tVarG.m(true);
        return false;
    }
}
