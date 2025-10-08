package t35;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import com.tencent.mm.ui.chatting.component.g2;
import com.tencent.mm.ui.chatting.component.wi;
import dl.my;
import hx4.x1;
import java.util.LinkedList;
import tw4.e1;
import tw4.i9;
import x03.x0;

/* loaded from: classes7.dex */
public final class x implements i9 {

    /* renamed from: a */
    public final /* synthetic */ y f360720a;

    public x(y yVar) {
        this.f360720a = yVar;
    }

    @Override // tw4.i9
    public void a(String fromWhere) {
        kotlin.jvm.internal.o.g(fromWhere, "fromWhere");
        y yVar = this.f360720a;
        ((wi) ((x1) yVar.f360721e.f315255c.a(x1.class))).j0(fromWhere);
        yVar.f360723g.i0();
    }

    @Override // tw4.i9
    public void b() {
        boolean z16;
        y yVar = this.f360720a;
        if (gp.b.C(yVar.f360721e.g()) || gp.b.v(yVar.f360721e.g()) || gp.b.e(yVar.f360721e.g())) {
            return;
        }
        LinkedList linkedListB = ((x0) xv0.d.a()).b(yVar.f360721e.s().h1());
        kotlin.jvm.internal.o.f(linkedListB, "getTrackRoomInfo(...)");
        m2.j("MicroMsg.ChattingUI.TrackRoomComponent", "Click banner : %d", Integer.valueOf(linkedListB.size()));
        if (((x0) xv0.d.a()).f(yVar.f360721e.s().h1())) {
            nx4.c cVar = yVar.f360721e;
            z16 = ((g2) ((hx4.n) cVar.f315255c.a(hx4.n.class))).q0() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).M;
            if (d3.E4(cVar.v()) && !z16) {
                e1.r(cVar.g(), cVar.q().getString(R.string.k1l), null);
                return;
            }
            TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
            talkRoomServerEvent.f52222g.f213549a = true;
            talkRoomServerEvent.e();
            my myVar = talkRoomServerEvent.f52223h;
            if (x8.K0(myVar.f213620a) || kotlin.jvm.internal.o.b(cVar.v(), myVar.f213620a)) {
                yVar.q(cVar.v());
                return;
            }
            TalkRoomServerEvent talkRoomServerEvent2 = new TalkRoomServerEvent();
            talkRoomServerEvent2.f52222g.f213550b = true;
            talkRoomServerEvent2.e();
            yVar.q(cVar.v());
            return;
        }
        nx4.c cVar2 = yVar.f360721e;
        z16 = ((g2) ((hx4.n) cVar2.f315255c.a(hx4.n.class))).q0() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar2.f315255c.a(hx4.g.class))).M;
        if (d3.E4(cVar2.v()) && !z16) {
            e1.r(cVar2.g(), cVar2.q().getString(R.string.joi), null);
            return;
        }
        TalkRoomServerEvent talkRoomServerEvent3 = new TalkRoomServerEvent();
        talkRoomServerEvent3.f52222g.f213549a = true;
        talkRoomServerEvent3.e();
        my myVar2 = talkRoomServerEvent3.f52223h;
        if (x8.K0(myVar2.f213620a) || kotlin.jvm.internal.o.b(cVar2.v(), myVar2.f213620a)) {
            yVar.p(cVar2.v());
            return;
        }
        TalkRoomPopupNav talkRoomPopupNav = yVar.f360723g.f378100f;
        if (talkRoomPopupNav == null || talkRoomPopupNav.getVisibility() != 0) {
            e1.t(cVar2.g(), cVar2.q().getString(R.string.jo_), null, new v(yVar), w.f360719d);
        }
    }
}
