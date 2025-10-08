package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

@ym.c(exportInterface = hx4.j.class)
/* loaded from: classes7.dex */
public class m0 extends a implements hx4.j, s53.z {

    /* renamed from: e */
    public final com.tencent.mm.sdk.platformtools.q3 f187753e = new n0(this);

    /* renamed from: f */
    public long f187754f = 0;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this, Looper.getMainLooper());
    }

    @Override // ym.d
    public void L() {
        if (com.tencent.mm.storage.d3.G3(this.f186947d.v())) {
            HashMap map = new HashMap();
            map.put("chat_name", this.f186947d.v());
            map.put("enter_sessionid", this.f186947d.f315269q);
            map.put("enter_type", Integer.valueOf(this.f186947d.k()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbao_chat_close", "view_clk", map, 34004);
        }
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) throws Resources.NotFoundException {
        ArrayList arrayList;
        int i16;
        if (this.f186947d.s() == null || !com.tencent.mm.storage.d3.G3(this.f186947d.s().h1()) || e0Var == null || d0Var == null || d0Var.f351944a == null || (arrayList = d0Var.f351946c) == null || arrayList.isEmpty()) {
            return;
        }
        String str = d0Var.f351945b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatBotComponent", "notifyInfo.func = %s", str);
        int i17 = 2;
        int i18 = 1;
        if ("insert".equals(str) || "update".equals(str)) {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                int iJ0 = i8Var.J0();
                if (iJ0 != 0) {
                    if (iJ0 == i18 && i8Var.S0() == i17 && i8Var.Y0() != null && com.tencent.mm.storage.d3.G3(i8Var.Y0()) && i8Var.Y0().equals(this.f186947d.v())) {
                        i16++;
                        int iK = this.f186947d.k();
                        String str2 = this.f186947d.f315269q;
                        rn0.q qVarU = rn0.q.u(i8Var.j());
                        int i19 = qVarU == null ? 0 : qVarU.f347435i;
                        HashMap map = new HashMap();
                        map.put("chat_name", this.f186947d.v());
                        map.put("enter_type", Integer.valueOf(bw.f0.a(iK)));
                        map.put("enter_sessionid", str2);
                        map.put("msgid", Long.valueOf(i8Var.P0()));
                        map.put("msgtype", Integer.valueOf(i8Var.getType()));
                        map.put("submsgtype", Integer.valueOf(i19));
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("send_msg", map, 34003);
                    }
                } else if (com.tencent.mm.storage.d3.G3(i8Var.G0())) {
                    i16--;
                    int iK2 = this.f186947d.k();
                    String str3 = this.f186947d.f315269q;
                    rn0.q qVarU2 = rn0.q.u(i8Var.j());
                    int i26 = qVarU2 == null ? 0 : qVarU2.f347435i;
                    HashMap map2 = new HashMap();
                    map2.put("chat_name", this.f186947d.v());
                    map2.put("enter_type", Integer.valueOf(bw.f0.a(iK2)));
                    map2.put("enter_sessionid", str3);
                    map2.put("msgid", Long.valueOf(i8Var.P0()));
                    map2.put("msgtype", Integer.valueOf(i8Var.getType()));
                    map2.put("submsgtype", Integer.valueOf(i26));
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("receive_msg", map2, 34003);
                }
                i17 = 2;
                i18 = 1;
            }
        } else {
            i16 = 0;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f187753e;
        q3Var.removeMessages(1);
        if (i16 <= 0) {
            q3Var.removeMessages(2);
            q3Var.removeMessages(1);
            i0(false);
            return;
        }
        ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).getClass();
        int iB = 30;
        try {
            iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("TypingDurationSecond", 30);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatBotConfigService", th6, "[-] Fail to get dynamic config.", new Object[0]);
        }
        q3Var.sendEmptyMessageDelayed(1, iB * 1000);
        q3Var.sendEmptyMessageDelayed(2, 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (com.tencent.mm.storage.d3.G3(this.f186947d.v())) {
            final Activity context = this.f186947d.g();
            final int intExtra = this.f186947d.f315264l.getIntent().getIntExtra("chat_from_scene", 0);
            final bw.m1 m1Var = (bw.m1) bv4.n0.c(bw.m1.class);
            switch (intExtra) {
                case 12:
                case 14:
                case 15:
                case 16:
                    String strV = this.f186947d.v();
                    o0 o0Var = new o0(this);
                    ((bw.d0) m1Var).getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    if (!com.tencent.mm.app.o5.MATCH_MM.matches(context)) {
                        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, c4.f.a(new oh5.l("chatbotUsername", strV)), bw.a0.class, null);
                        break;
                    } else {
                        bw.d0.Na(o0Var, strV);
                        break;
                    }
            }
            if ((this.f186947d.l() != null) == true) {
                ((bw.d0) m1Var).ya(context, intExtra, this.f186947d.v());
            } else {
                int iK = this.f186947d.k();
                nx4.c cVar = this.f186947d;
                ((bw.d0) m1Var).Fa(context, cVar.v(), bw.f0.a(iK), cVar.f315269q, new bw.i1() { // from class: com.tencent.mm.ui.chatting.component.m0$$a
                    @Override // bw.i1
                    public final void onResult(Object obj) {
                        m0 m0Var = this.f187755a;
                        m0Var.getClass();
                        if (!((Boolean) obj).booleanValue()) {
                            m0Var.f186947d.d();
                        } else {
                            ((bw.d0) m1Var).ya(context, intExtra, m0Var.f186947d.v());
                        }
                    }
                });
            }
            int iK2 = this.f186947d.k();
            String str = this.f186947d.f315269q;
            HashMap map = new HashMap();
            qq1.c cVar2 = qq1.c.MainUI;
            map.put("page_id", 50175);
            map.put("page_name", "chatting_yuanbao_single");
            map.put("chat_name", this.f186947d.v());
            map.put("enter_sessionid", str);
            map.put("enter_type", Integer.valueOf(bw.f0.a(iK2)));
            map.put("if_friend", Integer.valueOf(this.f186947d.s().u2() ? 1 : 0));
            map.put("screen_mode", Integer.valueOf((this.f186947d.l() != null ? 1 : 0) ^ 1));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("session_in", map, 34004);
        }
    }

    @Override // ym.d
    public boolean a0(int i16, KeyEvent keyEvent) {
        nx4.c cVar;
        if (i16 == 4 && (cVar = this.f186947d) != null && "wxid_wi_1d142z0zdj03".equals(cVar.v())) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbao_chat_left_slide_close", "view_clk", v55.z.a(new HashMap(16), new f4.d("chat_name", cVar.v()), new f4.d("enter_sessionid", cVar.f315269q), new f4.d("enter_type", Integer.valueOf(bw.f0.a(cVar.k())))), 34004);
        }
        return false;
    }

    public final void i0(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatBotComponent", "resetChattingTitle, isOverTime = %s, tick = %s", Boolean.valueOf(z16), Long.valueOf(this.f187754f));
        ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).B();
        if (Looper.getMainLooper() != Looper.myLooper()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatBotComponent", "Unexpected thread, report may be wrong!", null);
        }
        if (this.f187754f == 0) {
            return;
        }
        this.f187754f = 0L;
        int iK = this.f186947d.k();
        String str = this.f186947d.f315269q;
        HashMap map = new HashMap();
        map.put("chat_name", this.f186947d.v());
        map.put("enter_type", Integer.valueOf(bw.f0.a(iK)));
        map.put("enter_sessionid", str);
        map.put("view_id", "yuanbao_chat");
        map.put("end_reason", Integer.valueOf(z16 ? 1 : 0));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("input_cancel", map, 34004);
    }
}
