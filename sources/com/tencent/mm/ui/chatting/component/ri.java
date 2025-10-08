package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import dl.my;

/* loaded from: classes7.dex */
public class ri implements tw4.i9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wi f188053a;

    public ri(wi wiVar) {
        this.f188053a = wiVar;
    }

    @Override // tw4.i9
    public void a(String str) {
        this.f188053a.j0(str);
    }

    @Override // tw4.i9
    public void b() throws Resources.NotFoundException {
        wi wiVar = this.f188053a;
        if (gp.b.C(wiVar.f186947d.g()) || gp.b.v(wiVar.f186947d.g()) || gp.b.e(wiVar.f186947d.g())) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TrackRoomComponent", "Click banner : %d", Integer.valueOf(((x03.x0) xv0.d.a()).b(wiVar.f186947d.s().h1()).size()));
        if (!((x03.x0) xv0.d.a()).f(wiVar.f186947d.s().h1())) {
            wiVar.k0(true);
            return;
        }
        boolean z16 = ((g2) ((hx4.n) wiVar.f186947d.f315255c.a(hx4.n.class))).q0() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) wiVar.f186947d.f315255c.a(hx4.g.class))).M;
        if (com.tencent.mm.storage.d3.E4(wiVar.f186947d.v()) && !z16) {
            tw4.e1.r(wiVar.f186947d.g(), wiVar.f186947d.q().getString(R.string.k1l), null);
            return;
        }
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213549a = true;
        talkRoomServerEvent.e();
        my myVar = talkRoomServerEvent.f52223h;
        if (com.tencent.mm.sdk.platformtools.x8.K0(myVar.f213620a) || wiVar.f186947d.v().equals(myVar.f213620a)) {
            wiVar.m0(wiVar.f186947d.v(), "fromBanner", false);
            return;
        }
        TalkRoomServerEvent talkRoomServerEvent2 = new TalkRoomServerEvent();
        talkRoomServerEvent2.f52222g.f213550b = true;
        talkRoomServerEvent2.e();
        wiVar.m0(wiVar.f186947d.v(), "fromBanner", false);
    }
}
