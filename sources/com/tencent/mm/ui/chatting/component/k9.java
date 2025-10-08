package com.tencent.mm.ui.chatting.component;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;

@ym.c(exportInterface = hx4.l0.class)
/* loaded from: classes7.dex */
public class k9 extends a implements hx4.l0, ht4.x0 {

    /* renamed from: e */
    public j9 f187653e;

    /* renamed from: g */
    public volatile com.tencent.mm.storage.i8 f187655g;

    /* renamed from: f */
    public final HashSet f187654f = new HashSet();

    /* renamed from: h */
    public final Handler f187656h = new i9(this, Looper.getMainLooper());

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        ((ht4.y0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).aa()).e(this);
        com.tencent.mm.modelgetchatroommsg.f.d().a();
        this.f187656h.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onChattingExitAnimStart] talker:%s, talker_name:%s", this.f186947d.s(), this.f186947d.v());
        if (this.f186947d.B()) {
            this.f187653e.b();
            ((ht4.y0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).aa()).e(this);
            if (!this.f187654f.contains(this.f186947d.v())) {
                if (com.tencent.mm.modelgetchatroommsg.b.f66797a == null) {
                    synchronized (com.tencent.mm.modelgetchatroommsg.b.class) {
                        if (com.tencent.mm.modelgetchatroommsg.b.f66797a == null) {
                            com.tencent.mm.modelgetchatroommsg.b.f66797a = new com.tencent.mm.modelgetchatroommsg.b();
                        }
                    }
                }
                com.tencent.mm.modelgetchatroommsg.b bVar = com.tencent.mm.modelgetchatroommsg.b.f66797a;
                String strV = this.f186947d.v();
                bVar.getClass();
                ot4.d.b(new com.tencent.mm.modelgetchatroommsg.a(bVar, strV), "checkDirtyBlock");
                this.f187654f.add(this.f186947d.v());
            }
            com.tencent.mm.modelgetchatroommsg.f.d().a();
            this.f187656h.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (this.f186947d.B()) {
            rg0.j1.e().j(new g9(this, this.f186947d.v()));
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s53.n nVar = (s53.n) obj;
        String str = nVar.f351972b;
        boolean z16 = nVar.f351973c;
        if (str.equals(this.f186947d.v())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onNotifyChange] talker:%s id:%s isInsertForWrap:%s", this.f186947d.v(), Integer.valueOf(nVar.f351971a), Boolean.valueOf(nVar.f351973c));
            if (i16 == 4 && !z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onNotifyChange] resetDataPresenter! username:".concat(str), null);
                this.f187656h.sendEmptyMessage(8);
            }
            if (z16) {
                return;
            }
            if (i16 == 2 || i16 == 4) {
                com.tencent.mm.storage.g2 g2VarI = ((com.tencent.mm.storage.h2) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).aa()).i(this.f186947d.v());
                com.tencent.mm.modelgetchatroommsg.f.d().c(this.f186947d.v(), 1 + g2VarI.field_lastLocalSeq, g2VarI.field_lastPushSeq, 0, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onChattingEnterAnimStart] talker:%s, talker_name:%s", this.f186947d.s(), this.f186947d.v());
        if (this.f186947d.B()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object objAa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).aa();
            ((ht4.y0) objAa).f264851c.a(this, rg0.j1.e().a());
            this.f187653e = new j9(this, this.f186947d.v(), null);
            ((rd5.t0) rd5.t0.f344539d).g(this.f187653e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onChattingEnterAnimStart] cost:%sms talker:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), this.f186947d.v());
        }
    }
}
