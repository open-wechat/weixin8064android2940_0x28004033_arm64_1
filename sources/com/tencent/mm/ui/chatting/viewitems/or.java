package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.database.Cursor;
import android.view.ViewConfiguration;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExtVoiceTransformTextClickEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceBackPlay;
import dl.v00;

/* loaded from: classes7.dex */
public abstract class or {

    /* renamed from: a */
    public static final com.tencent.mm.sdk.platformtools.r4 f192018a;

    /* renamed from: b */
    public static final boolean f192019b;

    static {
        ViewConfiguration.getDoubleTapTimeout();
        f192018a = com.tencent.mm.sdk.platformtools.r4.M("voice_continue_play_info");
        f192019b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigVoiceBackPlay()) == 1;
    }

    public static void a(com.tencent.mm.storage.i8 i8Var) {
        ExtVoiceTransformTextClickEvent extVoiceTransformTextClickEvent = new ExtVoiceTransformTextClickEvent();
        dl.d9 d9Var = extVoiceTransformTextClickEvent.f51567g;
        d9Var.f212583b = 3;
        d9Var.f212584c = 1;
        d9Var.f212582a = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
        extVoiceTransformTextClickEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.view.View r25, com.tencent.mm.ui.chatting.viewitems.nr r26, nx4.c r27, com.tencent.mm.storage.i8 r28) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.or.b(android.view.View, com.tencent.mm.ui.chatting.viewitems.nr, nx4.c, com.tencent.mm.storage.i8):void");
    }

    public static boolean c(int i16, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, hx4.y1 y1Var, boolean z16) {
        if (!j(cVar, i8Var, R.string.az5) && !i(cVar, i8Var, R.string.az3)) {
            com.tencent.mm.ui.chatting.component.bj.f187135q = i8Var.getMsgId();
            ot4.d.b(new rq(cVar, i8Var), "voice_transform_text_report");
            y1Var.getClass();
            if (z16) {
                dw0.x0.q(i8Var);
            }
            ((com.tencent.mm.ui.chatting.component.bj) y1Var).l0(i8Var, true, i16, 0);
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
            com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
            if (hVar.b()) {
                hVar.c(i8Var, com.tencent.mm.modelstat.g.voiceToText, 0);
            }
        }
        return true;
    }

    public static void d(int i16, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "reportTransformTextLongClick type: %d, msgId: %d", Integer.valueOf(i16), Long.valueOf(i8Var.getMsgId()));
        ExtVoiceTransformTextClickEvent extVoiceTransformTextClickEvent = new ExtVoiceTransformTextClickEvent();
        dl.d9 d9Var = extVoiceTransformTextClickEvent.f51567g;
        d9Var.f212583b = 2;
        d9Var.f212584c = i16;
        d9Var.f212582a = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
        extVoiceTransformTextClickEvent.e();
    }

    public static void e(int i16, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null || !f(cVar, i8Var, null)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemVoice", "voiceBackPlay: can back play", null);
            return;
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            n(i16, cVar, i8Var);
            return;
        }
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        Activity activityG = cVar.g();
        String string = cVar.g().getString(R.string.n5o);
        uq uqVar = new uq(i16, cVar, i8Var);
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.J6(activityG, string, new pp4.f0(uqVar), true, strA);
    }

    public static boolean f(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, MsgQuoteItem msgQuoteItem) {
        Activity activityG = cVar.g();
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (v00Var.f214313c) {
            String strG = gp.b.G(activityG, v00Var.f214311a);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
            b4Var.f198353c = strG;
            b4Var.c();
        }
        if (!v00Var.f214313c && !gp.b.q(cVar.g(), true)) {
            gp.b.u(cVar.g(), true);
            if (!gp.b.m(cVar.g(), true, null) && !gp.b.n(cVar.g(), true) && !gp.b.v(cVar.g()) && !gp.b.e(cVar.g())) {
                if (!nt0.n8.b().F()) {
                    tw4.u7.k(cVar.g(), cVar.f315264l.getContentView());
                    return false;
                }
                dw0.u0 u0Var = new dw0.u0(i8Var.j());
                if (!yy0.t1.b(i8Var.j()) && u0Var.f216729b != 0) {
                    return true;
                }
                co.a.makeText(cVar.g(), R.string.b5a, 0).show();
                if (msgQuoteItem != null) {
                    ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).ma(lw.k0.f301133i, msgQuoteItem, 0, cVar.v());
                }
            }
        }
        return false;
    }

    public static void g(nx4.c cVar, gt gtVar, MsgQuoteItem msgQuoteItem) {
        com.tencent.mm.storage.i8 i8Var;
        if (cVar != null) {
            cVar.w();
        }
        if (gtVar == null || (i8Var = gtVar.f180291a) == null || !f(cVar, i8Var, msgQuoteItem)) {
            return;
        }
        dw0.u0 u0Var = new dw0.u0(gtVar.f180291a.j());
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        com.tencent.mm.ui.chatting.w0 w0VarL0 = ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) iVar.a(hx4.e2.class))).l0();
        long jH = h(gtVar.f180291a.getMsgId(), u0Var.f216729b, true, cVar.v());
        if (jH > 0) {
            com.tencent.mm.ui.report.f0.a(cVar.D(), !cVar.B(), 3L, gtVar.f180291a.getMsgId() + "", u0Var.f216729b, 0L, jH);
        }
        if (iVar.a(hx4.w.class) != null) {
            o(cVar, gtVar.f180291a);
            if (!w0VarL0.n()) {
                ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).getClass();
            }
            w0VarL0.h(gtVar.c(), gtVar.f180291a);
        }
    }

    public static long h(long j16, long j17, boolean z16, String str) {
        long j18;
        long jCurrentTimeMillis;
        int i16;
        com.tencent.mm.sdk.platformtools.r4 r4Var = f192018a;
        String string = r4Var.getString(j16 + "", "0,0");
        if (r4Var.getLong("current_interrupt_msg_id-" + str, 0L) != j16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "[voice interrupt] %d current voice isn't the latest interrupt one %s", Long.valueOf(j16), str);
            return 0L;
        }
        if (string == null) {
            return -1L;
        }
        String[] strArrSplit = string.split(",");
        if (strArrSplit.length != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "[voice interrupt] interrupt info format error", null);
            return -1L;
        }
        try {
            j18 = Long.parseLong(strArrSplit[1]);
            jCurrentTimeMillis = System.currentTimeMillis() - j18;
            i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Chat_VoiceContinuePlayTimeout_Int, -1);
        } catch (NumberFormatException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemVoice", "[voice interrupt] parse data error str: ".concat(string), null);
        }
        if (jCurrentTimeMillis <= ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_chatting_voice_continue_play_timeout, 86400L) * 1000 && (i16 <= -1 || jCurrentTimeMillis <= i16 * 60 * 1000)) {
            long j19 = Long.parseLong(strArrSplit[0]);
            if (2500 >= j19 || 2500 + j19 >= j17) {
                r4Var.remove(j16 + "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "[voice interrupt] pts out of limit", null);
                return -1L;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "[voice interrupt] get interrupt time " + j19, null);
            if (z16) {
                r4Var.remove(j16 + "");
                StringBuilder sb6 = new StringBuilder("[voice interrupt] return pts and remove info ");
                sb6.append(j19);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", sb6.toString(), null);
            }
            boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_chatting_voice_continue_play, -1) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "[voice interrupt] disable flag", null);
            if (z17) {
                return -1L;
            }
            return j19;
        }
        r4Var.remove(j16 + "");
        StringBuilder sb7 = new StringBuilder("[voice interrupt] interrupt info expired, record timestamp: ");
        sb7.append(j18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", sb7.toString(), null);
        return -1L;
    }

    public static boolean i(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        if (i8Var == null || !i8Var.e3() || i8Var.J0() == 1 || i8Var.S0() != 5) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "handleDownloadFailVoiceMsg show alert!", null);
        tw4.e1.x(cVar.g(), cVar.g().getString(i16), "", cVar.g().getString(R.string.l_e), new tq());
        return true;
    }

    public static boolean j(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        boolean z16 = false;
        if (i8Var == null || m(i8Var)) {
            return false;
        }
        if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).m0(i8Var.getMsgId())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onCreateContextMenu: voice msg is downloading.(1)", null);
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "handleNoFinishDownloadVoiceMsg show alert!", null);
            tw4.e1.x(cVar.g(), cVar.g().getString(i16), "", cVar.g().getString(R.string.l_e), new sq());
        }
        return z16;
    }

    public static void k(nx4.c cVar, nr nrVar, com.tencent.mm.storage.i8 i8Var, q0 q0Var, r55.r rVar) {
        Activity activityG = cVar.g();
        r55.t tVar = nrVar.f191923k;
        if (tVar != null) {
            tVar.b();
        }
        nrVar.f191920h.getContentView().setTag(R.id.nwp, Boolean.TRUE);
        o55.r rVar2 = new o55.r(activityG, nrVar.f191920h.getContentView());
        nrVar.f191922j = rVar2;
        rVar2.L = new vq(cVar, nrVar);
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        o55.r rVar3 = nrVar.f191922j;
        rVar3.C = true;
        rVar3.Q = false;
        rVar3.f316751y = new wq(nrVar, cVar, i8Var, activityG, zIsTeenMode);
        rVar3.f316750x = new xq(nrVar, i8Var, cVar, activityG);
        r55.m mVar = new r55.m(nrVar.f191920h.getContentView(), nrVar.f191922j, rVar, null, new com.tencent.mm.pluginsdk.ui.span.w(nrVar.f191920h.getContentView(), new com.tencent.mm.pluginsdk.ui.span.w0(activityG)));
        mVar.f342633g = R.color.a3y;
        mVar.f342634h = 18;
        mVar.f342632f = R.color.j6;
        r55.t tVar2 = new r55.t(mVar);
        nrVar.f191923k = tVar2;
        tVar2.f342662d = new yq(nrVar);
        q0Var.f192130i = new lq(nrVar);
        tVar2.R = new lr(tVar2);
    }

    public static void l(nx4.c cVar, nr nrVar, com.tencent.mm.storage.i8 i8Var, q0 q0Var, r55.r rVar) {
        Activity activityG = cVar.g();
        r55.t tVar = nrVar.f191925m;
        if (tVar != null) {
            tVar.b();
        }
        nrVar.f191921i.getContentView().setTag(R.id.nwp, Boolean.TRUE);
        o55.r rVar2 = new o55.r(activityG, nrVar.f191921i.getContentView());
        nrVar.f191924l = rVar2;
        rVar2.L = new mq(cVar, nrVar);
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        o55.r rVar3 = nrVar.f191924l;
        rVar3.C = true;
        rVar3.Q = false;
        rVar3.f316751y = new nq(nrVar, cVar, i8Var, activityG, zIsTeenMode);
        rVar3.f316750x = new oq(nrVar, i8Var, cVar, activityG);
        r55.m mVar = new r55.m(nrVar.f191921i.getContentView(), nrVar.f191924l, rVar, null, new com.tencent.mm.pluginsdk.ui.span.w(nrVar.f191921i.getContentView(), new com.tencent.mm.pluginsdk.ui.span.w0(activityG)));
        mVar.f342633g = R.color.a3y;
        mVar.f342634h = 18;
        mVar.f342632f = R.color.j6;
        r55.t tVar2 = new r55.t(mVar);
        nrVar.f191925m = tVar2;
        tVar2.f342662d = new pq(nrVar);
        q0Var.f192131m = new qq(nrVar);
        tVar2.R = new lr(tVar2);
    }

    public static boolean m(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.storage.i8 i8VarS1;
        dw0.w0 w0Var;
        if (i8Var == null || (i8VarS1 = sn0.g0.S1(i8Var.V0(), i8Var.getMsgId())) == null) {
            return false;
        }
        if ((i8VarS1.F & 8192) > 0) {
            dw0.g1 g1VarGa = dw0.r0.ga();
            String strV0 = i8VarS1.V0();
            long jP0 = i8VarS1.P0();
            g1VarGa.getClass();
            boolean zA = sn0.p.T0.a("voiceinfo");
            xu4.a0 a0Var = g1VarGa.f216632d;
            if (zA) {
                Cursor cursorA = a0Var.a(("SELECT Status FROM voiceinfo WHERE MsgId=" + jP0) + " AND MsgTalker=" + strV0, null, 2);
                if (cursorA.moveToFirst()) {
                    w0Var = new dw0.w0();
                    w0Var.f216741i = cursorA.getInt(0);
                } else {
                    w0Var = null;
                }
                cursorA.close();
            } else {
                Cursor cursorA2 = a0Var.a("SELECT Status FROM voiceinfo WHERE MsgId=" + jP0, null, 2);
                if (cursorA2.moveToFirst()) {
                    w0Var = new dw0.w0();
                    w0Var.f216741i = cursorA2.getInt(0);
                } else {
                    w0Var = null;
                }
                cursorA2.close();
            }
            if (w0Var == null) {
                w0Var = dw0.r0.ga().x0(i8VarS1.getMsgId());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "getInfoStatusByMsgId() voiceInfo = null, getInfoByMsgId() voiceInfo = " + w0Var, null);
            }
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf((i8VarS1.F & 8192) > 0);
            objArr[1] = w0Var == null ? null : Integer.valueOf(w0Var.f216741i);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "unfinished download! temp:%s, voiceInfo: %d", objArr);
            if (w0Var == null || w0Var.f216741i < 97) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "isVoicesFinishDownload: false", null);
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "isVoicesFinishDownload(): true", null);
        return true;
    }

    public static void n(int i16, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.ui.chatting.w0 w0VarL0 = ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).l0();
        if (i8Var != null && f(cVar, i8Var, null)) {
            dw0.u0 u0Var = new dw0.u0(i8Var.j());
            if (!w0VarL0.n() || w0VarL0.f193241i != i8Var.getMsgId()) {
                long jH = h(i8Var.getMsgId(), u0Var.f216729b, true, cVar.v());
                if (jH > 0) {
                    com.tencent.mm.ui.report.f0.a(cVar.D(), !cVar.B(), 3L, i8Var.getMsgId() + "", u0Var.f216729b, 0L, jH);
                }
                if (cVar.f315255c.a(hx4.w.class) != null) {
                    o(cVar, i8Var);
                }
            }
        }
        w0VarL0.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "startBackPlay() called", null);
        if (w0VarL0.f193238f == null || w0VarL0.f193241i != i8Var.getMsgId()) {
            w0VarL0.h(i16, i8Var);
        }
        if (w0VarL0.f193238f != null) {
            BallInfo ballInfo = new BallInfo(41, "voice_back_play_" + w0VarL0.f193241i, null);
            ballInfo.f87633J = false;
            ballInfo.I = true;
            w0VarL0.C(ballInfo);
            w0VarL0.v(i8Var);
            w0VarL0.E(w0VarL0.f193241i);
            w0VarL0.o();
        }
    }

    public static void o(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int i16;
        if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).o0(i8Var.getMsgId())) {
            return;
        }
        hx4.y1 y1Var = (hx4.y1) cVar.f315255c.a(hx4.y1.class);
        if (i8Var.d2()) {
            i16 = 7;
        } else {
            i16 = ((com.tencent.mm.ui.chatting.component.bj) y1Var).m0(i8Var.getMsgId()) ? 6 : 0;
        }
        if (i16 != 0) {
            ExtVoiceTransformTextClickEvent extVoiceTransformTextClickEvent = new ExtVoiceTransformTextClickEvent();
            dl.d9 d9Var = extVoiceTransformTextClickEvent.f51567g;
            d9Var.f212583b = 1;
            d9Var.f212584c = i16;
            d9Var.f212582a = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
            extVoiceTransformTextClickEvent.e();
        }
    }
}
