package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.autogen.events.OpenChattingUIEvent;
import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.repairer.config.global.RepairerConfigHotWordLoadChange;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import dl.jz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

@ym.c(exportInterface = hx4.w0.class)
@Deprecated
/* loaded from: classes7.dex */
public class ud extends a implements hx4.w0 {

    /* renamed from: e */
    public List f188199e;

    /* renamed from: f */
    public int f188200f;

    /* renamed from: g */
    public String f188201g;

    /* renamed from: h */
    public boolean f188202h = false;

    /* renamed from: i */
    public com.tencent.mm.ui.chatting.q9 f188203i = null;

    public static void k0(com.tencent.mm.storage.i8 i8Var, String str) {
        int iA;
        tn0.b bVar;
        com.tencent.wechat.mm.brand_service.e0 e0VarC;
        if (com.tencent.mm.storage.d3.v4(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "dealWithMsgDelete isSuperUserBrandEcsTemplateMsg %d %d %d", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.getCreateTime()), Long.valueOf(i8Var.f183485b2));
            iu.i iVar = (iu.i) bv4.n0.c(iu.i.class);
            long j16 = i8Var.f183485b2;
            ((gu.t0) iVar).getClass();
            if (gu.r.f256012a.f() && (e0VarC = cv.n2.f206282a.c()) != null) {
                e0VarC.a(j16);
                return;
            }
            return;
        }
        if (i8Var.isVideo()) {
            String strI0 = i8Var.I0();
            synchronized (com.tencent.mm.pluginsdk.model.q2.f179120w) {
                com.tencent.mm.pluginsdk.model.p2 p2Var = (com.tencent.mm.pluginsdk.model.p2) com.tencent.mm.pluginsdk.model.q2.f179119v.remove(strI0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "remove remuxing job, filename %s, ret %B", strI0, Boolean.valueOf(p2Var != null));
                if (p2Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "cancel job after remove remuxing job, filename %s", strI0);
                    mu0.m mVar = p2Var.f179117x;
                    if (mVar != null) {
                        ((mu0.d) mVar).f306921a.a();
                    }
                }
            }
        }
        nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
        yx4.a.f440275a.b(i8Var, 0);
        if (i8Var.n2()) {
            iA = rn0.u.a(i8Var);
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
            com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
            if (hVar.b()) {
                hVar.c(i8Var, com.tencent.mm.modelstat.g.delete, iA);
            }
        } else {
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
            com.tencent.mm.modelstat.h hVar2 = com.tencent.mm.modelstat.h.f67379f;
            if (hVar2.b()) {
                hVar2.c(i8Var, com.tencent.mm.modelstat.g.delete, 0);
            }
            iA = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "delete msg, id:%d", Long.valueOf(i8Var.getMsgId()));
        if (!str.equals("medianote")) {
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
        }
        if (i8Var.S0() == 1 && i8Var.J0() == 1) {
            SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
            sendMsgFailEvent.f52095g.f213711a = i8Var;
            sendMsgFailEvent.e();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(i8Var.P0() + "");
        if (iA == 6 && (bVar = (tn0.b) rn0.q.u(i8Var.X1()).x(tn0.b.class)) != null && bVar.f365970b != 0) {
            linkedList.add(bVar.f365970b + "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "add file overwritenewmsgid %s", Long.valueOf(bVar.f365970b));
        }
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ",");
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String strV0 = i8Var.V0();
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.N(strV0, 9, "deleteMessages", strC1);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 4;
        uIStatusChangedEvent.e();
        if (this.f186947d != null) {
            Looper.myQueue().addIdleHandler(new xd(this));
        }
        OpenChattingUIEvent openChattingUIEvent = new OpenChattingUIEvent();
        openChattingUIEvent.f51940g.f213685a = this.f186947d.v();
        openChattingUIEvent.e();
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String strV = this.f186947d.v();
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.M(strV, 2);
        if (!pg.d.c() || this.f186947d.f315264l.getActivity() == null) {
            return;
        }
        this.f188201g = com.tencent.matrix.lifecycle.owners.f0.f34154w;
        com.tencent.matrix.lifecycle.owners.f0.f34155x.g(this.f186947d.f315264l.getActivity().getClass().getName() + "#" + this.f186947d.f315264l.getClass().getSimpleName());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String strV = this.f186947d.v();
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.M(strV, 5);
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60611c = "";
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "[onChattingExitAnimStart]", null);
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 3;
        uIStatusChangedEvent.e();
        String strV = this.f186947d.v();
        ((rd5.t0) rd5.t0.f344539d).g(new wd(this, strV));
        if (pg.d.c()) {
            com.tencent.matrix.lifecycle.owners.f0.f34155x.g(this.f188201g);
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigHotWordLoadChange()) == 1) {
            ((rd5.t0) rd5.t0.f344539d).h(new vd(this), "box.HotWordSearchModel");
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(intent == null);
        objArr[2] = this.f186947d.v();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "onActivityResult requestCode:%d, data is null:%b  rawUserName:%s ", objArr);
        if (i16 != 211) {
            if (i16 != 213) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.MessBoxComponent", "onActivityResult: not found this requestCode", null);
                return;
            } else {
                if (intent != null && intent.getBooleanExtra("_delete_ok_", false)) {
                    this.f186947d.d();
                    return;
                }
                return;
            }
        }
        if (i17 == -1) {
            Uri data = intent.getData();
            nx4.c cVar = this.f186947d;
            Cursor cursorManagedQuery = cVar != null ? cVar.g().managedQuery(data, null, null, null, null) : null;
            if (cursorManagedQuery.moveToFirst()) {
                Intent intent2 = new Intent("android.intent.action.EDIT", Uri.parse("content://com.android.contacts/contacts/" + cursorManagedQuery.getString(cursorManagedQuery.getColumnIndexOrThrow("_id"))));
                BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/MessBoxComponent", "doActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
                ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/MessBoxComponent", "doActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        boolean zBooleanValue = this.f186947d.f315264l.getBooleanExtra("key_is_temp_session", false).booleanValue();
        this.f188202h = zBooleanValue;
        if (zBooleanValue) {
            nt0.n8.e().g(new com.tencent.mm.modelsimple.g0(this.f186947d.v(), this.f186947d.f315264l.getIntExtra("key_temp_session_scene", 5), this.f186947d.f315264l.getStringExtra("key_temp_session_from"), null, 0));
        }
        if (!this.f186947d.s().o2() || this.f186947d.s().u2()) {
            this.f188202h = false;
            return;
        }
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
        if (p3VarP == null) {
            if (this.f188202h) {
                com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3(this.f186947d.v());
                p3Var.f2(4194304);
                p3Var.i2();
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).I(p3Var);
                return;
            }
            return;
        }
        if (p3VarP.g2(4194304)) {
            this.f188202h = true;
            return;
        }
        if (p3VarP.F0() < bu0.x2.hb()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "It is a old version temp session, Set attr flag(talker : %s), %s", this.f186947d.v(), Boolean.valueOf(((com.tencent.mm.storage.q3) nt0.n8.b().s()).b0(this.f186947d.v(), 4194304, true, p3VarP.D0())));
            this.f188202h = true;
            return;
        }
        if (this.f188202h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "It is a temp session, Set attr flag(talker : %s), %s", this.f186947d.v(), Boolean.valueOf(((com.tencent.mm.storage.q3) nt0.n8.b().s()).b0(this.f186947d.v(), 4194304, true, p3VarP.D0())));
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 0) {
            UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
            jz jzVar = uIStatusChangedEvent.f52246g;
            jzVar.f213363a = 5;
            jzVar.f213364b = this.f186947d.j();
            jzVar.f213365c = this.f186947d.n();
            jzVar.f213366d = this.f186947d.m();
            uIStatusChangedEvent.e();
        }
    }

    public final void i0(long j16, int i16, int i17) {
        int iK = this.f186947d.k();
        HashMap map = new HashMap();
        map.put("msgid", Long.valueOf(j16));
        map.put("msgtype", Integer.valueOf(i16));
        map.put("submsgtype", Integer.valueOf(i17));
        map.put("chat_name", this.f186947d.v());
        map.put("enter_sessionid", this.f186947d.f315269q);
        map.put("enter_type", Integer.valueOf(bw.f0.a(iK)));
        map.put("view_id", "yuanbao_msg_collect");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
    }

    /* JADX WARN: Removed duplicated region for block: B:580:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0b17  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(android.view.MenuItem r30, int r31, com.tencent.mm.ui.chatting.viewitems.a0 r32, com.tencent.mm.ui.chatting.viewitems.gt r33) throws org.json.JSONException, android.content.res.Resources.NotFoundException, org.xml.sax.SAXException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 3348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.ud.j0(android.view.MenuItem, int, com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.ui.chatting.viewitems.gt):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0292  */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0(com.tencent.mm.storage.i8 r31) throws org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 907
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.ud.l0(com.tencent.mm.storage.i8):void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        mq4.f0.f306261a = 6;
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        jz jzVar = uIStatusChangedEvent.f52246g;
        jzVar.f213363a = 0;
        nx4.c cVar = this.f186947d;
        if (cVar != null) {
            jzVar.f213366d = cVar.m();
            jzVar.f213364b = this.f186947d.j();
            jzVar.f213365c = this.f186947d.n();
        }
        uIStatusChangedEvent.e();
        com.tencent.mm.sdk.platformtools.f3.a("keep_chatting_silent".concat(this.f186947d.v()));
        nt0.w7 w7VarF = nt0.n8.f();
        String strV = this.f186947d.v();
        com.tencent.mm.booter.notification.x xVar = (com.tencent.mm.booter.notification.x) w7VarF;
        xVar.f60610b = strV;
        xVar.f60611c = strV;
        com.tencent.mm.ui.nb.e();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 1;
        uIStatusChangedEvent.e();
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60610b = "";
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        com.tencent.mm.sdk.platformtools.f3.b("keep_chatting_silent".concat(this.f186947d.v()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0049, code lost:
    
        r0.f328103d.remove(r3);
        r0.h();
     */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y() {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.ud.y():void");
    }
}
