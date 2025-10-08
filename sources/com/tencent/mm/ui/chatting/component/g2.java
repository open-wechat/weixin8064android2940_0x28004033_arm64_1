package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChatroomMemberDataUpdatedEvent;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TrackRemoveTipEvent;
import com.tencent.mm.chatroom.ui.DelChatroomMemberUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;

@ym.c(exportInterface = hx4.n.class)
/* loaded from: classes7.dex */
public class g2 extends a implements hx4.n, com.tencent.mm.modelbase.u0, ht4.x0 {

    /* renamed from: t */
    public static int f187405t = -1;

    /* renamed from: e */
    public boolean f187406e = false;

    /* renamed from: f */
    public final Map f187407f = new HashMap();

    /* renamed from: g */
    public ProgressDialog f187408g = null;

    /* renamed from: h */
    public ProgressDialog f187409h = null;

    /* renamed from: i */
    public final IListener f187410i;

    /* renamed from: m */
    public final ht4.o0 f187411m;

    /* renamed from: n */
    public final IListener f187412n;

    /* renamed from: o */
    public boolean f187413o;

    /* renamed from: p */
    public Integer f187414p;

    /* renamed from: q */
    public com.tencent.mm.roomsdk.model.factory.a f187415q;

    /* renamed from: r */
    public com.tencent.mm.roomsdk.model.factory.j f187416r;

    /* renamed from: s */
    public boolean f187417s;

    public g2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187410i = new IListener<ChatroomMemberDataUpdatedEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.ChatroomComponent$1
            {
                this.__eventId = 1070867558;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChatroomMemberDataUpdatedEvent chatroomMemberDataUpdatedEvent = (ChatroomMemberDataUpdatedEvent) iEvent;
                g2 g2Var = this.f186912d;
                g2Var.f186947d.Y();
                if (!(chatroomMemberDataUpdatedEvent instanceof ChatroomMemberDataUpdatedEvent)) {
                    return false;
                }
                g2Var.f186947d.v();
                if (com.tencent.mm.sdk.platformtools.x8.K0(chatroomMemberDataUpdatedEvent.f51387g.f212777a) || !chatroomMemberDataUpdatedEvent.f51387g.f212777a.equals(g2Var.f186947d.v())) {
                    return false;
                }
                g2Var.n0();
                return false;
            }
        };
        this.f187411m = new x1(this);
        this.f187412n = new IListener<TrackRemoveTipEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.ChatroomComponent$3
            {
                this.__eventId = -1360452258;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TrackRemoveTipEvent trackRemoveTipEvent = (TrackRemoveTipEvent) iEvent;
                boolean z16 = trackRemoveTipEvent instanceof TrackRemoveTipEvent;
                g2 g2Var = this.f186913d;
                if ((z16 && !g2Var.f186947d.v().equals(trackRemoveTipEvent.f52240g.f212664a)) || !com.tencent.mm.storage.d3.E4(g2Var.f186947d.v())) {
                    return false;
                }
                tw4.e1.r(g2Var.f186947d.g(), g2Var.f186947d.q().getString(R.string.k1l), null);
                return false;
            }
        };
        this.f187413o = false;
        this.f187414p = 0;
        this.f187415q = null;
        this.f187417s = false;
    }

    public static com.tencent.mm.roomsdk.model.factory.a i0(g2 g2Var, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2, int i16, int i17, boolean z16) {
        g2Var.getClass();
        com.tencent.mm.roomsdk.model.factory.a aVarB = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(g2Var.f186947d.v()).b(g2Var.f186947d.v(), linkedList2, i16);
        aVarB.f181769b = new h1(g2Var, z16, i17, i8Var, linkedList, linkedList2);
        aVarB.f181770c = new k1(g2Var, z16, i17, i8Var, linkedList, linkedList2);
        if (z16) {
            aVarB.b();
        } else {
            aVarB.c(g2Var.f186947d.g(), g2Var.f186947d.q().getString(R.string.yv), g2Var.f186947d.q().getString(R.string.i4_), true, true, new l1(g2Var, aVarB));
        }
        return aVarB;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() throws Resources.NotFoundException {
        nt0.n8.e().a(610, this);
        nt0.n8.e().a(551, this);
        ((ht4.y0) nt0.n8.b().r()).a(this);
        nt0.n8.b().m().add(this.f187411m);
        com.tencent.mm.roomsdk.model.factory.j jVar = this.f187416r;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomWatchCallbackFactory", "dead", null);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(jVar.f181787a, jVar.f181790d);
        }
        com.tencent.mm.roomsdk.model.factory.j jVar2 = (com.tencent.mm.roomsdk.model.factory.j) ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(this.f186947d.v()).e(700);
        jVar2.f181788b = new r1(this);
        jVar2.f181789c = new q1(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomWatchCallbackFactory", "alive", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(jVar2.f181787a, jVar2.f181790d);
        this.f187416r = jVar2;
        this.f187410i.alive();
        this.f187412n.alive();
        if (com.tencent.mm.storage.d3.E4(this.f186947d.v()) && nt0.s1.z(this.f186947d.v())) {
            this.f186947d.v();
            ((nt0.w6) nt0.x7.a()).f(this.f186947d.v(), "");
        }
        if (xv0.d.b() != null && !this.f186947d.v().equals(((x03.v0) xv0.d.b()).f419290u)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "chatting oncreate end track %s", ((x03.v0) xv0.d.b()).f419290u);
            ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
            exitTrackRoomEvent.f51535g.f214558a = this.f186947d.v();
            exitTrackRoomEvent.e();
        }
        n0();
        if (this.f186947d.s() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "getChatroomInfoDetail() talker == null", null);
        } else if (com.tencent.mm.storage.d3.E4(this.f186947d.v())) {
            String strV = this.f186947d.v();
            Boolean boolValueOf = Boolean.valueOf(this.f187413o);
            if (f187405t == -1) {
                f187405t = 1;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "getChatroomInfoDetail() username:%s, isInChatRoom:%s, sw:%s", strV, boolValueOf, Integer.valueOf(f187405t));
            String strV2 = this.f186947d.v();
            if (this.f187413o) {
                if (f187405t == -1) {
                    f187405t = 1;
                }
                if (f187405t == 1) {
                    ((rd5.t0) rd5.t0.f344539d).j(new u1(this, strV2), 1000L);
                }
            }
        }
        if (com.tencent.mm.storage.d3.A4(this.f186947d.v())) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v());
            if (e2VarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImGetRoomInfoDetail member is null", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImGetRoomInfoDetail %s status:%s", this.f186947d.v(), Integer.valueOf(e2VarG0.field_chatroomStatus));
            if (!((((long) e2VarG0.field_chatroomStatus) & 2097152) == 2097152 && com.tencent.mm.sdk.platformtools.x8.K0(e2VarG0.field_associateOpenIMRoomName))) {
                if (e2VarG0.field_openIMRoomMigrateStatus == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImMigrate migration %s", this.f186947d.v());
                    ((nm.j) bv4.n0.c(nm.j.class)).ma().b(this.f186947d.v(), e2VarG0.field_associateOpenIMRoomName);
                    String strV3 = this.f186947d.v();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkConversationsForMigration %s", strV3);
                    ((rd5.t0) rd5.t0.f344539d).g(new w1(this, strV3));
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImMigrate getRoomInfo %s", this.f186947d.v());
            ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(this.f186947d.v()).m(this.f186947d.v()).b();
            String strV4 = this.f186947d.v();
            boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_OPEN_IM_MIGRATE_CHECK_ALL_CONVERSATION_BOOLEAN_SYNC, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "ifCheckAllConversation %s, excludeUsername %s", Boolean.valueOf(zO), strV4);
            if (zO) {
                ((rd5.t0) rd5.t0.f344539d).g(new v1(this, strV4));
                return;
            }
            return;
        }
        if (com.tencent.mm.storage.d3.h4(this.f186947d.v())) {
            jm.j jVarMa = ((nm.j) bv4.n0.c(nm.j.class)).ma();
            String strV5 = this.f186947d.v();
            jVarMa.getClass();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.openIm.OpenImMigrateService", "setCurChatName:%s", strV5);
            jVarMa.f280944d = strV5;
            com.tencent.mm.storage.e2 e2VarG02 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v());
            if (e2VarG02 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImGetRoomInfoDetail member is null", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImGetRoomInfoDetail %s status:%s", this.f186947d.v(), Integer.valueOf(e2VarG02.field_chatroomStatus));
            int i16 = e2VarG02.field_openIMRoomMigrateStatus;
            if (!(i16 == 3)) {
                if (i16 == 2) {
                    jm.j jVarMa2 = ((nm.j) bv4.n0.c(nm.j.class)).ma();
                    String str = e2VarG02.field_associateOpenIMRoomName;
                    String str2 = (String) jVarMa2.f280943c.get(str);
                    Object[] objArr = new Object[3];
                    objArr[0] = str == null ? "" : str;
                    objArr[1] = str2 != null ? str2 : "";
                    ConcurrentLinkedDeque concurrentLinkedDeque = jVarMa2.f280942b;
                    objArr[2] = Boolean.valueOf(concurrentLinkedDeque.contains(str));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.openIm.OpenImMigrateService", "removeMigrateTask %s %s, %s", objArr);
                    if (concurrentLinkedDeque.contains(str)) {
                        concurrentLinkedDeque.remove(str);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImGetRoomInfoDetail remove from cur room", null);
                    return;
                }
                return;
            }
            String string = this.f186947d.q().getString(R.string.b09);
            String string2 = this.f186947d.q().getString(R.string.b0a);
            String string3 = this.f186947d.q().getString(R.string.b0_);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string);
            stringBuffer.append("<_wc_custom_link_ href=\"weixin://jump/chatroom/");
            stringBuffer.append(e2VarG02.field_associateOpenIMRoomName);
            stringBuffer.append("\">");
            stringBuffer.append(string2);
            stringBuffer.append("</_wc_custom_link_>");
            stringBuffer.append(string3);
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            i8Var.p1(0);
            i8Var.G1(this.f186947d.v());
            i8Var.C1(3);
            i8Var.g1(stringBuffer.toString());
            i8Var.h1(nt0.g9.m(this.f186947d.v(), System.currentTimeMillis() / 1000));
            i8Var.setType(10000);
            i8Var.i1(i8Var.F0());
            i8Var.X = 1;
            i8Var.f253154r = true;
            nt0.g9.x(i8Var);
            e2VarG02.field_openIMRoomMigrateStatus = 4;
            boolean zReplace = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(e2VarG02);
            jm.j.d(e2VarG02.field_associateOpenIMRoomName, this.f186947d.v(), 2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "insert migration finish system msg.(result:%s)", Boolean.valueOf(zReplace));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        u0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        jm.j jVarMa = ((nm.j) bv4.n0.c(nm.j.class)).ma();
        jVarMa.getClass();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.openIm.OpenImMigrateService", "setCurChatName:%s", "");
        jVarMa.f280944d = "";
        if (com.tencent.mm.storage.d3.h4(this.f186947d.v())) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v());
            if (e2VarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImMigrate member is null", null);
                return;
            }
            if (e2VarG0.field_openIMRoomMigrateStatus == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkOpenImMigrate start migrate", null);
                ((nm.j) bv4.n0.c(nm.j.class)).ma().b(e2VarG0.field_associateOpenIMRoomName, this.f186947d.v());
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        u0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (this.f186947d.A()) {
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String strV = this.f186947d.v();
            ((hw.a) iVar).getClass();
            this.f187413o = nt0.s1.x(strV, true);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        nx4.c cVar = this.f186947d;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "[onNotifyChange] mChattingContext is null!", null);
            return;
        }
        if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s) {
            this.f187413o = cu0.r.p(((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187066f);
            return;
        }
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strV = this.f186947d.v();
        ((hw.a) iVar).getClass();
        this.f187413o = nt0.s1.x(strV, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(long r13, java.util.LinkedList r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.g2.j0(long, java.util.LinkedList, int, int):void");
    }

    public final void k0(com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2, int i16, int i17, boolean z16) {
        if (linkedList.size() == 1) {
            tw4.e1.B(this.f186947d.g(), z16 ? this.f186947d.q().getString(R.string.i4f, m0((String) linkedList.get(0))) : this.f186947d.q().getString(R.string.i4e, m0((String) linkedList.get(0))), null, z16 ? this.f186947d.q().getString(R.string.i4n) : this.f186947d.q().getString(R.string.i4m), this.f186947d.q().getString(R.string.sg), true, new e1(this, z16, i8Var, linkedList, i17, linkedList2, i16), new f1(this, i17, i8Var, linkedList));
            return;
        }
        Intent intent = new Intent(this.f186947d.g(), (Class<?>) DelChatroomMemberUI.class);
        intent.putExtra("members", com.tencent.mm.sdk.platformtools.x8.c1(linkedList2, ","));
        intent.putExtra("origin_members", com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ","));
        intent.putExtra("select_record_report_opt", this.f187414p);
        intent.putExtra("RoomInfo_Id", this.f186947d.v());
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        intent.putExtra("local_scene", i17);
        intent.putExtra("revoke_record", z16);
        if (i8Var != null) {
            intent.putExtra("msg_id", i8Var.getMsgId());
        }
        nx4.c cVar = this.f186947d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChatroomComponent", "dealDelChatroomMemberImp", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/util/LinkedList;Ljava/util/LinkedList;IIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/component/ChatroomComponent", "dealDelChatroomMemberImp", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/util/LinkedList;Ljava/util/LinkedList;IIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void l0() {
        hx4.g gVar = (hx4.g) this.f186947d.f315255c.a(hx4.g.class);
        boolean zE4 = com.tencent.mm.storage.d3.E4(this.f186947d.v());
        Map map = this.f187407f;
        boolean z16 = false;
        if (!zE4) {
            if (((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187076s) {
                this.f187406e = true;
                return;
            } else {
                this.f187406e = false;
                ((HashMap) map).clear();
                return;
            }
        }
        String strV = this.f186947d.v();
        Map map2 = nt0.s1.f314448a;
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(strV);
        if (e2VarG0 != null) {
            z16 = e2VarG0.field_isShowname > 0;
        }
        this.f187406e = z16;
        if (z16) {
            nt0.s1.a(this.f186947d.v(), map);
        } else {
            ((HashMap) map).clear();
        }
    }

    public final String m0(String str) {
        String strI0 = null;
        if (!((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187076s && !this.f186947d.A()) {
            return null;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            return str;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
            com.tencent.mm.storage.e2 e2VarG0 = ((com.tencent.mm.storage.f2) nt0.n8.b().m()).G0(this.f186947d.v());
            if (e2VarG0 != null) {
                strI0 = e2VarG0.I0(d3VarN.h1());
            }
        } else {
            strI0 = d3VarN.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strI0) ? d3VarN.k2() : strI0;
    }

    public final void n0() {
        if (this.f186947d.s() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "getChatroomMemberDetail() talker == null", null);
        } else if (com.tencent.mm.storage.d3.E4(this.f186947d.v())) {
            this.f186947d.p().postDelayed(new t1(this), 1000L);
        }
    }

    public CharSequence o0(String str) {
        hx4.g gVar = (hx4.g) this.f186947d.f315255c.a(hx4.g.class);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strE = nt0.x1.e(str);
        if (!((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187075r && !com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            return vx0.c.a(d3VarN, strE);
        }
        Map map = this.f187407f;
        if (((HashMap) map).containsKey(str)) {
            String str2 = (String) ((HashMap) map).get(str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return com.tencent.mm.storage.d3.d4(str) ? vx0.c.a(d3VarN, str2) : str2;
            }
        }
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) gVar;
        if (aVar.f187075r) {
            return aVar.f187066f.E0(str);
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        return vx0.c.a(d3VarN, nt0.x1.c(str));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " sceneType:" + n1Var.getType(), null);
        this.f186947d.b();
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "onSceneEnd fragment not foreground, return", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(cVar.g()) && !r0(this.f186947d.g(), i16, i17, str)) {
            this.f186947d.Y();
            if (i16 == 0 && i17 == 0 && n1Var.getType() == 551) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "cpan[refresh top btn]", null);
                iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
                String strV = this.f186947d.v();
                ((hw.a) iVar).getClass();
                this.f187413o = nt0.s1.x(strV, false);
                ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).A0();
            }
        }
    }

    public boolean p0() {
        com.tencent.mm.storage.e2 e2VarG0;
        return com.tencent.mm.storage.d3.A4(this.f186947d.v()) && (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v())) != null && (((long) e2VarG0.field_chatroomStatus) & 131072) == 131072;
    }

    public boolean q0() {
        return this.f187413o || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).M;
    }

    public boolean r0(Activity activity, int i16, int i17, String str) {
        return com.tencent.mm.ui.ic.a(activity, i16, i17, str, 7) || com.tencent.mm.plugin.account.ui.d.a(activity, i16, i17, new Intent().setClass(activity, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str);
    }

    public final void s0(com.tencent.mm.storage.i8 i8Var, int i16, LinkedList linkedList, int i17, int i18, int i19, String str) {
        cp3.h.a(this.f186947d.v(), linkedList != null ? linkedList.size() : 0, i17, i16, i18, i19, com.tencent.mm.sdk.platformtools.x8.E1(i8Var != null ? i8Var.b2() : ""), str);
    }

    public final void u0() {
        nt0.n8.e().s(610, this);
        ((ht4.y0) nt0.n8.b().r()).e(this);
        nt0.n8.e().s(551, this);
        com.tencent.mm.roomsdk.model.factory.j jVar = this.f187416r;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomWatchCallbackFactory", "dead", null);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(jVar.f181787a, jVar.f181790d);
        }
        if (rg0.j1.a()) {
            nt0.n8.b().m().remove(this.f187411m);
            this.f187410i.dead();
            this.f187412n.dead();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (!this.f187417s) {
            l0();
        }
        this.f187417s = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187417s = true;
        l0();
    }
}
