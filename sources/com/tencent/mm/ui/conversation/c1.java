package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import com.tencent.mm.pointers.PBool;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f194697d;

    /* renamed from: e */
    public final /* synthetic */ Context f194698e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.p3 f194699f;

    /* renamed from: g */
    public final /* synthetic */ PBool f194700g;

    /* renamed from: h */
    public final /* synthetic */ ProgressDialog f194701h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f194702i;

    public c1(String str, Context context, com.tencent.mm.storage.p3 p3Var, PBool pBool, ProgressDialog progressDialog, Runnable runnable) {
        this.f194697d = str;
        this.f194698e = context;
        this.f194699f = p3Var;
        this.f194700g = pBool;
        this.f194701h = progressDialog;
        this.f194702i = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.wechat.aff.brand_service.u uVarB;
        com.tencent.wechat.mm.biz.c0 c0VarC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "deleteConv onClick() called %s", this.f194697d);
        if (com.tencent.mm.storage.d3.B3(this.f194697d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "delAppBrandServiceConversationAndMsg", null);
            Cursor cursorS = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(4, null, "appbrandcustomerservicemsg", -1);
            try {
                try {
                    if (cursorS.moveToFirst()) {
                        do {
                            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                            p3Var.convertFrom(cursorS);
                            String strL1 = p3Var.l1();
                            if (com.tencent.mm.sdk.platformtools.x8.K0(strL1)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConvDelLogic", "Delete Conversation and messages fail because username is null or nil.", null);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "delAppBrandServiceConversationAndMsg talker:%s", strL1);
                                com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(strL1);
                                m80 m80Var = new m80();
                                oh5 oh5Var = new oh5();
                                oh5Var.f406577d = strL1 == null ? "" : strL1;
                                oh5Var.f406578e = true;
                                m80Var.f404751d = oh5Var;
                                m80Var.f404753f = i8VarR7.P0();
                                ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(8, m80Var));
                                nt0.g9.h(strL1, new j1());
                                ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                                com.tencent.mm.modelsimple.h1.L(strL1, 15);
                                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(strL1);
                            }
                        } while (cursorS.moveToNext());
                    }
                    ((rd5.t0) rd5.t0.f344539d).g(new k1());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConvDelLogic", e16, "delAppBrandServiceConversationAndMsg", new Object[0]);
                }
            } finally {
                cursorS.close();
            }
        }
        u1.d(this.f194698e, this.f194697d, this.f194699f, this.f194700g, this.f194701h, true);
        Runnable runnable = this.f194702i;
        if (runnable != null) {
            runnable.run();
        }
        if (bu0.z.l(this.f194697d)) {
            bu0.a1 a1VarCa = bu0.x2.Ca();
            a1VarCa.b(this.f194697d, 14, 0, 0.0f, 0.0f, 0, null, 0, a1VarCa.f17793i, null);
        }
        if (com.tencent.mm.storage.d3.b4(this.f194697d)) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_delete_office_account_msg, 1) == 1;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(1378L, 1L, 1L, false);
            g0Var.c(23601, com.tencent.mm.sdk.platformtools.ba.a(com.tencent.mm.storage.j0.f183497f), Integer.valueOf(com.tencent.mm.storage.j0.f183514w), Integer.valueOf(com.tencent.mm.storage.j0.f183513v));
            com.tencent.mm.sdk.platformtools.r4.M("brandService").y("last_time_delete_official_accounts_helper", jCurrentTimeMillis);
            if (z16) {
                com.tencent.mm.storage.h1 h1VarRa = bu0.x2.Ra();
                h1VarRa.getClass();
                ((rd5.t0) rd5.t0.f344539d).k(new com.tencent.mm.storage.c1(h1VarRa), 10L, "BizTimeLineInfoStorageDeleteThread");
                com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
                n1VarSa.getClass();
                ((rd5.t0) rd5.t0.f344539d).k(new com.tencent.mm.storage.p1(n1VarSa), 10L, "BizTimeLineInfoStorageDeleteThread");
                av.a2 a2Var = (av.a2) ((yt.h3) bv4.n0.c(yt.h3.class));
                if (a2Var.sa() && (c0VarC = cv.a3.f206169a.c()) != null) {
                    c0VarC.v(cv.w0.f206343a.i().n("hide_box_when_delete", 0) == 1, av.f1.f9413a);
                }
                kotlinx.coroutines.l.d(a2Var.f9373e, null, null, new av.i1(a2Var, null), 3, null);
            }
            if (com.tencent.mm.storage.m1.f183617a.b()) {
                ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.storage.d0(jCurrentTimeMillis), "MicroMsg.BizMainCellExposeHelper");
            }
        }
        if (com.tencent.mm.storage.d3.r4(this.f194697d)) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_delete_office_account_msg, 1) == 1) {
                gu.g2 g2Var = (gu.g2) ((iu.j) bv4.n0.c(iu.j.class));
                if (g2Var.sa() && (uVarB = cv.n2.f206282a.b()) != null) {
                    uVarB.q(gu.q1.f256007a);
                }
                kotlinx.coroutines.l.d(g2Var.f255919e, null, null, new gu.s1(g2Var, null), 3, null);
                com.tencent.wechat.aff.brand_service.a.f202667b.c(com.tencent.wechat.mm.brand_service.l1.EcsBrandTimelineDeleteBox, 1);
            }
        }
        if (com.tencent.mm.storage.d3.H3(this.f194697d)) {
            ((rd5.t0) rd5.t0.f344539d).g(new b1(this));
        }
    }
}
