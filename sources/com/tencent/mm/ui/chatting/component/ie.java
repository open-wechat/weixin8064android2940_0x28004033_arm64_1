package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
public class ie extends a implements ym.e {

    /* renamed from: e */
    public String f187543e = null;

    /* renamed from: f */
    public final IListener f187544f;

    public ie() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187544f = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.MusicComponent$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                nx4.c cVar;
                int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
                if ((i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 7) || (cVar = this.f186932d.f186947d) == null) {
                    return false;
                }
                cVar.G();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f187544f.alive();
        if (!(this.f186947d != null ? !com.tencent.mm.sdk.platformtools.x8.K0(r0.v()) : false)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicComponent", "onChattingEnterAnimEnd not init", null);
            return;
        }
        vj.i9 i9VarMa = ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).Ma();
        String strFa = i9VarMa != null ? ((f74.k8) i9VarMa).Fa(0) : null;
        if ((com.tencent.mm.sdk.platformtools.x8.K0(strFa) || strFa.equals(this.f187543e)) && (com.tencent.mm.sdk.platformtools.x8.K0(this.f187543e) || this.f187543e.equals(strFa))) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicComponent", "onChattingEnterAnimEnd playingMsgId: %s, last: %s", strFa, this.f187543e);
        nx4.c cVar = this.f186947d;
        if (cVar != null) {
            cVar.G();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187544f.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187544f.dead();
        try {
            vj.i9 i9VarMa = ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).Ma();
            if (i9VarMa != null) {
                this.f187543e = ((f74.k8) i9VarMa).Fa(0);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MusicComponent", e16, "getPlayingMusicId exception", new Object[0]);
        }
    }
}
