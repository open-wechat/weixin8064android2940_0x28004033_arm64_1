package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ReaderAppOperationEvent;
import com.tencent.mm.autogen.mmdata.rpt.LeftSlideOptionStruct;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.repairer.config.friend.RepairerConfigLongClickDeleteConvCanSearch;
import com.tencent.mm.repairer.config.profile.RepairerConfigOplogOpt;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.oj;
import dl.pp;
import wq4.nh5;
import wq4.oh5;
import wq4.uc4;

/* loaded from: classes7.dex */
public abstract class u1 {
    public static void a(Context context, boolean z16, String str) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("chat_from_scene", 4);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            return;
        }
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI != null) {
            launcherUI.startChatting(str, null, true);
        }
    }

    public static void b(Context context, String str, PBool pBool, ProgressDialog progressDialog, boolean z16) {
        f(str);
        if (z16) {
            g(context);
        }
        km.l0.e(str);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.a(str);
        ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).da(str);
        nt0.g9.h(str, new f1(pBool, progressDialog, str));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
    }

    public static void c(String str, Context context, com.tencent.mm.storage.p3 p3Var, boolean z16, Runnable runnable, Runnable runnable2, boolean z17, boolean z18) {
        PBool pBool = new PBool();
        if (com.tencent.mm.storage.d3.E4(str)) {
            com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str);
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.m(str, i8VarR7.P0()));
            pBool.value = false;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new g1(pBool));
            String strAa = (pBool.value || !z16) ? null : ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
                r3VarP.dismiss();
                tw4.e1.A(context, context.getString(qy1.d.g().c(new RepairerConfigLongClickDeleteConvCanSearch()) == 1 ? R.string.f47986nu0 : R.string.fcc), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new n1(context, str, pBool, r3VarP, runnable), new o1(runnable2), R.color.f35461ch);
            } else {
                r3VarP.dismiss();
                tw4.e1.K(context, false, context.getString(R.string.kju, strAa), null, context.getString(R.string.fs8), context.getString(R.string.f47004bo3), new l1(pBool, context, z18, str, z17, runnable2), new m1(r3VarP, pBool, context, str, z17, runnable), -1, R.color.f35461ch);
            }
        } else if (com.tencent.mm.storage.d3.n4(str)) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).n(str);
            ReaderAppOperationEvent readerAppOperationEvent = new ReaderAppOperationEvent();
            pp ppVar = readerAppOperationEvent.f51994g;
            ppVar.f213862a = 4;
            ppVar.f213866e = 20;
            readerAppOperationEvent.e();
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.L(str, 15);
        } else if (com.tencent.mm.storage.d3.P3(str)) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).n(str);
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.L(str, 15);
        } else if (com.tencent.mm.storage.d3.W3(str)) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(str);
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.L(str, 15);
        } else {
            ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
            boolean zI = bu0.z.i(str);
            int i16 = R.string.fca;
            int i17 = R.string.fc_;
            if (zI) {
                ((lv0.b0) nt0.n8.b().x()).f(new lv0.m(str, ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str).P0()));
                pBool.value = false;
                com.tencent.mm.ui.widget.dialog.r3 r3VarP2 = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new p1(pBool));
                String strM1 = bu0.x2.Ka().m1(str);
                q1 q1Var = new q1(context, str, p3Var, pBool, r3VarP2, runnable);
                r3VarP2.dismiss();
                if (com.tencent.mm.sdk.platformtools.x8.K0(strM1)) {
                    if (com.tencent.mm.storage.d3.b4(str)) {
                        i17 = R.string.fca;
                    }
                    tw4.e1.A(context, context.getString(i17), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new r1(q1Var), null, R.color.f35461ch);
                } else {
                    tw4.e1.A(context, context.getString(R.string.fc_), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new t1(q1Var, strM1, pBool, r3VarP2, str), null, R.color.f35461ch);
                }
            } else {
                ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                if (bu0.z.f(str)) {
                    pBool.value = false;
                    com.tencent.mm.ui.widget.dialog.r3 r3VarP3 = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new v0(pBool));
                    r3VarP3.dismiss();
                    tw4.e1.A(context, context.getString(R.string.fc_), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new x0(str, pBool, r3VarP3, str), null, R.color.f35461ch);
                } else {
                    if (!(qy1.d.g().c(new RepairerConfigOplogOpt()) == 1)) {
                        ((lv0.b0) nt0.n8.b().x()).f(new lv0.m(str, ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str).P0()));
                    }
                    pBool.value = false;
                    com.tencent.mm.ui.widget.dialog.r3 r3VarP4 = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new y0(pBool));
                    String strAa2 = (pBool.value || !z16) ? null : ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(str);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strAa2)) {
                        r3VarP4.dismiss();
                        if (qy1.d.g().c(new RepairerConfigLongClickDeleteConvCanSearch()) == 1) {
                            i17 = R.string.f47986nu0;
                        }
                        if (com.tencent.mm.storage.d3.b4(str) || com.tencent.mm.storage.d3.r4(str)) {
                            i17 = i16;
                            tw4.e1.A(context, context.getString(i17), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new c1(str, context, p3Var, pBool, r3VarP4, runnable), new d1(runnable2), R.color.f35461ch);
                        } else {
                            if (com.tencent.mm.storage.d3.H3(str)) {
                                i16 = R.string.fcb;
                                i17 = i16;
                            }
                            tw4.e1.A(context, context.getString(i17), "", context.getString(R.string.f46338t0), context.getString(R.string.f46319sg), new c1(str, context, p3Var, pBool, r3VarP4, runnable), new d1(runnable2), R.color.f35461ch);
                        }
                    } else {
                        r3VarP4.dismiss();
                        tw4.e1.K(context, false, context.getString(R.string.kju, strAa2), null, context.getString(R.string.fs8), context.getString(R.string.f47004bo3), new z0(pBool, context, z18, str, z17), new a1(r3VarP4, pBool, context, str, p3Var, runnable, z17), -1, R.color.f35461ch);
                    }
                }
            }
        }
        if (com.tencent.mm.storage.d3.l4(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "del all qmessage", null);
            nt0.g9.c();
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).n("@qqim");
        } else if (com.tencent.mm.storage.d3.Y3(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "del all tmessage", null);
            nt0.g9.d();
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).n("@t.qq.com");
        } else if (com.tencent.mm.storage.d3.a4(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "del all notify message", null);
            ((com.tencent.mm.feature.finder.live.f5) ((s00.y0) bv4.n0.c(s00.y0.class))).getClass();
            dd2.l lVarDd = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).dd();
            lVarDd.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "[delAll]", null);
            lVarDd.f210257e.j("delete from FinderLiveNotifyExposureInfo", null);
        }
    }

    public static void d(Context context, String str, com.tencent.mm.storage.p3 p3Var, PBool pBool, ProgressDialog progressDialog, boolean z16) {
        f(str);
        if (z16) {
            g(context);
        }
        nt0.g9.h(str, new e1(pBool, progressDialog));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.a(str);
        ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).da(str);
        com.tencent.mm.storage.d3 d3VarG0 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).g0(str);
        if (d3VarG0 != null && d3VarG0.o2() && !com.tencent.mm.sdk.platformtools.x8.D0(d3VarG0.y0(), d3VarG0.h1())) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(str);
            ((com.tencent.mm.storage.o3) nt0.n8.b().r()).k(str);
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        d3VarN.setType(d3VarN.getType() & (-3));
        d3VarN.setType(d3VarN.getType() & (-2049));
        if (d3VarN.o2() && bu0.z.l(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13773, 0, Integer.valueOf(p3Var.g1()), 1, p3Var.l1());
        }
        if (qy1.d.g().c(new RepairerConfigOplogOpt()) == 1) {
            String strH1 = d3VarN.h1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "oplog modContact user:%s", strH1);
            if (com.tencent.mm.storage.d3.d4(strH1)) {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.x(strH1, 2));
            } else {
                ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(2, nt0.b2.l(d3VarN)));
            }
        } else {
            uc4 uc4Var = new uc4();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "oplog modContact user:%s remark:%s type:%d ", d3VarN.h1(), d3VarN.F0(), Integer.valueOf(d3VarN.getType()));
            oh5 oh5Var = new oh5();
            String strH12 = d3VarN.h1();
            if (strH12 == null) {
                strH12 = "";
            }
            oh5Var.f406577d = strH12;
            oh5Var.f406578e = true;
            uc4Var.f411507d = oh5Var;
            oh5 oh5Var2 = new oh5();
            String strS0 = d3VarN.S0();
            if (strS0 == null) {
                strS0 = "";
            }
            oh5Var2.f406577d = strS0;
            oh5Var2.f406578e = true;
            uc4Var.f411508e = oh5Var2;
            oh5 oh5Var3 = new oh5();
            String strY0 = d3VarN.Y0();
            if (strY0 == null) {
                strY0 = "";
            }
            oh5Var3.f406577d = strY0;
            oh5Var3.f406578e = true;
            uc4Var.f411509f = oh5Var3;
            oh5 oh5Var4 = new oh5();
            String strZ0 = d3VarN.Z0();
            if (strZ0 == null) {
                strZ0 = "";
            }
            oh5Var4.f406577d = strZ0;
            oh5Var4.f406578e = true;
            uc4Var.f411510g = oh5Var4;
            uc4Var.f411511h = d3VarN.I;
            uc4Var.f411514m = -90206337;
            uc4Var.f411515n = d3VarN.getType();
            uc4Var.N1 = 145L;
            uc4Var.O1 = d3VarN.g1();
            oh5 oh5Var5 = new oh5();
            String strF0 = d3VarN.F0();
            if (strF0 == null) {
                strF0 = "";
            }
            oh5Var5.f406577d = strF0;
            oh5Var5.f406578e = true;
            uc4Var.f411517p = oh5Var5;
            oh5 oh5Var6 = new oh5();
            String strI0 = d3VarN.I0();
            if (strI0 == null) {
                strI0 = "";
            }
            oh5Var6.f406577d = strI0;
            oh5Var6.f406578e = true;
            uc4Var.f411520q = oh5Var6;
            oh5 oh5Var7 = new oh5();
            String strG0 = d3VarN.G0();
            if (strG0 == null) {
                strG0 = "";
            }
            oh5Var7.f406577d = strG0;
            oh5Var7.f406578e = true;
            uc4Var.f411522r = oh5Var7;
            uc4Var.f411524s = d3VarN.Q;
            oh5 oh5Var8 = new oh5();
            String strP0 = d3VarN.P0();
            if (strP0 == null) {
                strP0 = "";
            }
            oh5Var8.f406577d = strP0;
            oh5Var8.f406578e = true;
            uc4Var.f411530v = oh5Var8;
            uc4Var.f411532w = d3VarN.T;
            uc4Var.B = d3VarN.U;
            String str2 = d3VarN.V;
            if (str2 == null) {
                str2 = "";
            }
            uc4Var.A = str2;
            uc4Var.f411540z = d3VarN.v3();
            uc4Var.f411537y = d3VarN.x3();
            String str3 = d3VarN.f248422x0;
            uc4Var.H = str3 != null ? str3 : "";
            uc4Var.M = d3VarN.p1();
            uc4Var.f411516o = 0;
            uc4Var.f411512i = new nh5();
            uc4Var.S = d3VarN.w3();
            ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(2, uc4Var));
        }
        ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
        e(str);
        if (p3VarP != null) {
            if (p3VarP.g2(4194304) || (d3VarN.o2() && !d3VarN.u2() && p3VarP.F0() < bu0.x2.hb())) {
                nt0.n8.e().g(new com.tencent.mm.modelsimple.d0(str, null));
            }
        }
    }

    public static void e(String str) {
        boolean z16 = qy1.d.g().c(new RepairerConfigLongClickDeleteConvCanSearch()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "doDeleteConv() called talker:%s isLongClickDeleteConvCanSearch:%s", str, Boolean.valueOf(z16));
        if (z16) {
            nt0.e2.j(str);
        } else {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(str);
        }
    }

    public static void f(String str) {
        if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str) != null) {
            LeftSlideOptionStruct leftSlideOptionStruct = new LeftSlideOptionStruct();
            leftSlideOptionStruct.f55722d = 15L;
            leftSlideOptionStruct.f55723e = leftSlideOptionStruct.b("SessionName", str, true);
            leftSlideOptionStruct.f55725g = nt0.e2.b(str);
            leftSlideOptionStruct.f55724f = r0.g1();
            leftSlideOptionStruct.k();
        }
    }

    public static void g(Context context) {
        if (oj.y()) {
            if (oj.A() && context.getResources().getConfiguration().orientation == 1) {
                return;
            }
            oq4.l.u(context, ".ui.EmptyActivity", new Intent(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "start empty activity", null);
        }
    }
}
