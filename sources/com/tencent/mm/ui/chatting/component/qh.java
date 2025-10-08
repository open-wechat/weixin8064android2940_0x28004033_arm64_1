package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.view.MMChattingListView;

@ym.c(exportInterface = hx4.r1.class)
@Deprecated
/* loaded from: classes7.dex */
public class qh extends a implements hx4.r1, com.tencent.mm.storage.i7 {

    /* renamed from: e */
    public final IListener f188019e = new SilenceMsgComponent$1(this, com.tencent.mm.app.b0.f50648d);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f188019e.dead();
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).f183703h.j(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f186947d.B();
    }

    @Override // com.tencent.mm.storage.i7
    public void c(com.tencent.mm.storage.p3 p3Var, com.tencent.mm.storage.o7 o7Var) {
        com.tencent.mm.storage.i8 i8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify cvs.getUsername[%s] tid[%d]", p3Var.l1(), Long.valueOf(Thread.currentThread().getId()));
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.SilenceMsgComponent", "[onMsgChangeNotify] ChattingUI is not in Foreground!!", null);
            return;
        }
        if (cVar.B() && this.f186947d.s().h1().equals(p3Var.l1())) {
            hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
            int iW0 = p3Var.W0();
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
            int iH0 = kVar.H0();
            Integer numValueOf = Integer.valueOf(iW0);
            Integer numValueOf2 = Integer.valueOf(iH0);
            Boolean bool = Boolean.FALSE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify newCvsCount[%d], total[%d], dealHistoryGetMsg[%b], UnDeliverCount[%d]", numValueOf, numValueOf2, bool, Integer.valueOf(p3Var.f1()));
            if (iW0 <= iH0 || (i8Var = p3Var.L1) == null || i8Var.getMsgId() == 0) {
                return;
            }
            int i16 = iW0 - iH0;
            int iF0 = i8Var.F0();
            Long lValueOf = Long.valueOf(i8Var.P0());
            Long lValueOf2 = Long.valueOf(i8Var.L0());
            Integer numValueOf3 = Integer.valueOf(iF0);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify receive get msg svrId[%d], seq[%d], flag[%d], stack[%s]", lValueOf, lValueOf2, numValueOf3, new com.tencent.mm.sdk.platformtools.c4());
            if ((iF0 & 2) == 0) {
                return;
            }
            if (this.f186947d.o() != null) {
                nx4.c cVar2 = this.f186947d;
                if (cVar2.f315266n != null) {
                    if ((iF0 & 4) == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify down dealHistoryGetMsg: %b", bool);
                        int iJ = this.f186947d.j();
                        int count = kVar.getCount();
                        int count2 = kVar.getCount();
                        int i17 = count2 - count;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify down talker[%s],firstVisiblePosition:%d, new oldTotal[%d,%d,%d], now preCount:[%d,%d,%d] fromcount:%d, needCheckHistoryTips:%b", this.f186947d.s().h1(), Integer.valueOf(iJ), Integer.valueOf(iW0), Integer.valueOf(iH0), Integer.valueOf(i16), Integer.valueOf(count2), Integer.valueOf(count), Integer.valueOf(i17), 0, bool);
                        if (i17 > 1) {
                            com.tencent.mm.pluginsdk.ui.tools.m3 m3VarO = this.f186947d.o();
                            int firstVisiblePosition = m3VarO.getFirstVisiblePosition();
                            View view = (iJ < firstVisiblePosition || iJ > (m3VarO.getChildCount() + firstVisiblePosition) + (-1)) ? m3VarO.q().getView(iJ, null, m3VarO.d()) : m3VarO.getChildAt(iJ - firstVisiblePosition);
                            int top = view == null ? 0 : view.getTop();
                            MMChattingListView mMChattingListView = ((ChattingUIFragment) this.f186947d.f315266n).A;
                            int bottomHeight = top - (mMChattingListView == null ? 0 : mMChattingListView.getBottomHeight());
                            this.f186947d.o().h(this.f186947d.o().q());
                            this.f186947d.Q(iJ, bottomHeight, false, false);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr firstVisiblePosition %s firstView %s scrollY %s %s", Integer.valueOf(iJ), view, Integer.valueOf(top), Integer.valueOf(bottomHeight));
                            this.f186947d.o().post(new nh(this, iJ, bottomHeight, kVar));
                            this.f186947d.o().postDelayed(new oh(this, iJ, bottomHeight, kVar), 200L);
                            return;
                        }
                        return;
                    }
                    int iJ2 = cVar2.j();
                    int iN = this.f186947d.n();
                    com.tencent.mm.storage.i8 item = kVar.getItem(iJ2);
                    com.tencent.mm.storage.i8 item2 = kVar.getItem(iN);
                    int count3 = kVar.getCount();
                    int count4 = kVar.getCount();
                    int i18 = count4 - count3;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify up talker[%s],new oldTotal[%d,%d,%d], now preCount:[%d,%d,%d] fromcount:%d needCheckHistoryTips:%b", this.f186947d.s().h1(), Integer.valueOf(iW0), Integer.valueOf(iH0), Integer.valueOf(i16), Integer.valueOf(count4), Integer.valueOf(count3), Integer.valueOf(i18), 0, bool);
                    if (item2 != null && item2.getMsgId() != 0 && item2.getCreateTime() < i8Var.getCreateTime()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr lastVisibleMsg getCreateTime < lastInsert msg", null);
                    } else if (i18 > 0) {
                        kVar.D0(i18);
                        Object[] objArr = new Object[5];
                        objArr[0] = Integer.valueOf(iJ2);
                        objArr[1] = Integer.valueOf(iN);
                        objArr[2] = Long.valueOf(item == null ? -1L : item.getCreateTime());
                        objArr[3] = Long.valueOf(item2 != null ? item2.getCreateTime() : -1L);
                        objArr[4] = Long.valueOf(i8Var.getCreateTime());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr firstVisiblePosition %s, lastVisiblePosition %s, createtime[%s, %s, %s]", objArr);
                        Integer numValueOf4 = Integer.valueOf(i18);
                        int i19 = i18 + 1;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify up nowCount > preCount on set select:%d position %d, firstVisiblePosition %s", numValueOf4, Integer.valueOf(i19), Integer.valueOf(iJ2));
                        nx4.c cVar3 = this.f186947d;
                        cVar3.Q(i19, ((tb) ((hx4.r0) cVar3.f315255c.a(hx4.r0.class))).n0() + ((ChattingUIFragment) this.f186947d.f315266n).A.getTopHeight(), false, false);
                        com.tencent.mm.sdk.platformtools.x3.h(new ph(this, i18));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr onMsgChangeNotify up incTotal incCount[%d, %d, %d] keep same", Integer.valueOf(i16), Integer.valueOf(i18), 0);
                    }
                    ((ChattingUIFragment) this.f186947d.f315266n).A.d(false);
                    if (p3Var.f1() < 1) {
                        ((cd) ((hx4.s0) this.f186947d.f315255c.a(hx4.s0.class))).m0(true);
                        return;
                    }
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr something is null %s %s %s", this.f186947d.o(), kVar, this.f186947d.f315266n);
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 0) {
            try {
                i0();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.SilenceMsgComponent", e16, "silenceMsgImp handleIdelScrollChange", new Object[0]);
            }
        }
    }

    public void i0() {
        com.tencent.mm.storage.i8 item;
        nx4.c cVar = this.f186947d;
        View viewF = cVar.f(cVar.j());
        if (viewF != null && viewF.getTop() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange forceTopLoadData true", null);
            if (!this.f186947d.B() || (item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getItem(0)) == null || item.getMsgId() == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange check fault[%d, %d, %d, %d, %d, %d, %d, %s]", Integer.valueOf(item.F0()), Integer.valueOf(item.J0()), Long.valueOf(item.getMsgId()), Long.valueOf(item.P0()), Long.valueOf(item.L0()), Long.valueOf(item.getCreateTime()), Integer.valueOf(item.getType()), item.V0());
            if ((item.F0() & 1) == 0 || (item.F0() & 4) == 0) {
                return;
            }
            ((ChattingUIFragment) this.f186947d.f315266n).A.setIsTopShowAll(false);
            return;
        }
        if (this.f186947d.B()) {
            nx4.c cVar2 = this.f186947d;
            if (cVar2.f(cVar2.o().getChildCount() - 1) != null) {
                hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
                if (this.f186947d.n() == this.f186947d.o().q().getCount() - 1) {
                    com.tencent.mm.storage.i8 item2 = null;
                    int i16 = 1;
                    while (true) {
                        if (i16 >= 5) {
                            break;
                        }
                        item2 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getItem(((com.tencent.mm.ui.chatting.adapter.k) wVar).getCount() - i16);
                        if (item2 != null && item2.getMsgId() != 0 && (item2.F0() & 1) != 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange bottom check fault found i[%s]", Integer.valueOf(i16));
                            break;
                        }
                        i16++;
                    }
                    if (item2 == null || item2.getMsgId() == 0) {
                        if ((item2 != null) && ((item2.F0() & 2) != 0)) {
                            com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).b6(item2.V0());
                            if (i8VarB6 == null || i8VarB6.getMsgId() == 0 || i8VarB6.getCreateTime() <= item2.getCreateTime()) {
                                return;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange bottom check fault[%d, %d, %d, %d, %d, %d, %d, %s] not need notify", Integer.valueOf(i8VarB6.F0()), Integer.valueOf(i8VarB6.J0()), Long.valueOf(i8VarB6.getMsgId()), Long.valueOf(i8VarB6.P0()), Long.valueOf(i8VarB6.L0()), Long.valueOf(i8VarB6.getCreateTime()), Integer.valueOf(i8VarB6.getType()), i8VarB6.V0());
                            return;
                        }
                        return;
                    }
                    com.tencent.mm.storage.i8 i8VarD2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().D2(item2.V0(), item2.L0());
                    if (i8VarD2.getMsgId() != 0 && i8VarD2.getMsgId() == item2.getMsgId() && (i8VarD2.F0() & 1) == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange found msg not fault msgId[%s] flag[%s]", Long.valueOf(i8VarD2.getMsgId()), Integer.valueOf(i8VarD2.F0()));
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange bottom check fault[%d, %d, %d, %d, %d, %d, %d, %s]", Integer.valueOf(item2.F0()), Integer.valueOf(item2.J0()), Long.valueOf(item2.getMsgId()), Long.valueOf(item2.P0()), Long.valueOf(item2.L0()), Long.valueOf(item2.getCreateTime()), Integer.valueOf(item2.getType()), item2.V0());
                    if ((item2.F0() & 1) == 0 || (item2.F0() & 4) != 0) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange forceBottomLoadData", null);
                    ((ChattingUIFragment) this.f186947d.f315266n).N0(false);
                    ((ChattingUIFragment) this.f186947d.f315266n).M0(true);
                    ((ChattingUIFragment) this.f186947d.f315266n).A.c(true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr handleScrollChange bottom check fault found", null);
                    rg0.j1.e().j(new mh(this, item2));
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }
}
