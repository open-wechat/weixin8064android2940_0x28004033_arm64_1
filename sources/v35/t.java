package v35;

import com.tencent.mm.ui.base.TalkRoomPopupNav;
import com.tencent.mm.ui.chatting.component.cd;
import hx4.s0;
import java.util.LinkedList;
import java.util.List;
import x03.x0;

/* loaded from: classes7.dex */
public final class t extends a implements xv0.c {

    /* renamed from: f */
    public TalkRoomPopupNav f378100f;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        TalkRoomPopupNav talkRoomPopupNav = this.f378100f;
        if (talkRoomPopupNav != null) {
            talkRoomPopupNav.i();
        }
    }

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369708q;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        if (xv0.d.a() == null) {
            return null;
        }
        x0 x0Var = (x0) xv0.d.a();
        String str = talkerInfo.f315289a;
        if (!x0Var.f(str)) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedListB = ((x0) xv0.d.a()).b(str);
        kotlin.jvm.internal.o.f(linkedListB, "getTrackRoomInfo(...)");
        linkedList.add(new u35.i(linkedListB));
        return linkedList;
    }

    @Override // xv0.c
    public void j(String str, String str2, String str3) {
        nx4.c cVar = this.f186947d;
        if (cVar == null || !kotlin.jvm.internal.o.b(str, cVar.v())) {
            return;
        }
        k0();
    }

    @Override // v35.a
    public void j0() {
        TalkRoomPopupNav talkRoomPopupNav = this.f378100f;
        if (talkRoomPopupNav != null) {
            talkRoomPopupNav.setVisibility(8);
            talkRoomPopupNav.a();
            talkRoomPopupNav.c(-1, 0);
            talkRoomPopupNav.i();
            ((cd) ((s0) this.f186947d.f315255c.a(s0.class))).v0(-1, false);
        }
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.y(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        xv0.a aVarA = xv0.d.a();
        if (aVarA != null) {
            x0 x0Var = (x0) aVarA;
            synchronized (x0Var) {
                ((LinkedList) x0Var.f419307d).add(this);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        xv0.a aVarA = xv0.d.a();
        if (aVarA != null) {
            x0 x0Var = (x0) aVarA;
            synchronized (x0Var) {
                ((LinkedList) x0Var.f419307d).remove(this);
            }
        }
    }
}
