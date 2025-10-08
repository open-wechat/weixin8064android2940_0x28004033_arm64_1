package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final /* synthetic */ class na$$a implements bw.k1 {

    /* renamed from: a */
    public final /* synthetic */ na f189785a;

    /* renamed from: b */
    public final /* synthetic */ xp4.l3 f189786b;

    public /* synthetic */ na$$a(na naVar, xp4.l3 l3Var) {
        this.f189785a = naVar;
        this.f189786b = l3Var;
    }

    public final void a(Uri uri, final bw.h1 h1Var) {
        final na naVar = this.f189785a;
        final xp4.l3 l3Var = this.f189786b;
        naVar.getClass();
        bw.h1 h1Var2 = bw.h1.UNKNOWN_URL;
        if (h1Var != h1Var2 && "/SetRedEnvelopeCover".equals(uri.getPath())) {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.ui.chatting.na$$b
                @Override // java.lang.Runnable
                public final void run() {
                    na naVar2 = naVar;
                    naVar2.getClass();
                    lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                    HashMap map = new HashMap(16);
                    f4.d[] dVarArr = new f4.d[4];
                    nx4.c cVar = naVar2.f189784a;
                    dVarArr[0] = new f4.d("chat_name", cVar.v());
                    dVarArr[1] = new f4.d("enter_sessionid", cVar.f315269q);
                    dVarArr[2] = new f4.d("enter_type", Integer.valueOf(bw.f0.a(cVar.k())));
                    com.tencent.mm.storage.i8 i8Var = l3Var.f426050o;
                    dVarArr[3] = new f4.d("msgid", Long.valueOf(i8Var != null ? i8Var.P0() : 0L));
                    ((kq1.a) vVar).yc("yuanbao_text_link", "view_clk", v55.z.a(map, dVarArr), 34004);
                }
            }, "yb_txt_link_clk_rpt");
        }
        if (h1Var != h1Var2 && "/SendYuanbaoRemindMsg".equals(uri.getPath())) {
            long jF1 = com.tencent.mm.sdk.platformtools.x8.F1(uri.getQueryParameter("msgid"), 0L);
            String strV = naVar.f189784a.v();
            Long lValueOf = Long.valueOf(jF1);
            final com.tencent.mm.storage.i8 i8VarH2 = lValueOf.longValue() != 0 ? ((com.tencent.mm.plugin.messenger.foundation.u1) bv4.n0.c(com.tencent.mm.plugin.messenger.foundation.u1.class)).Ka().H2(strV, lValueOf.longValue()) : null;
            if (i8VarH2 != null) {
                com.tencent.mm.storage.r2 r2VarQ = nt0.n8.b().q();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_POSITION_REMIND_MSG_TIP_IN_BOOLEAN;
                if (((Boolean) r2VarQ.m(y2Var, Boolean.TRUE)).booleanValue()) {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.na$$c
                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            final na naVar2 = naVar;
                            nx4.c cVar = naVar2.f189784a;
                            Activity activityG = cVar.g();
                            String string = cVar.q().getString(R.string.hy8);
                            String string2 = cVar.q().getString(R.string.hy9);
                            final com.tencent.mm.storage.i8 i8Var = i8VarH2;
                            tw4.e1.s(activityG, string, string2, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.chatting.na$$f
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i16) {
                                    final na naVar3 = naVar2;
                                    final com.tencent.mm.storage.i8 i8Var2 = i8Var;
                                    naVar3.getClass();
                                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.na$$g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            naVar3.e(i8Var2);
                                        }
                                    });
                                }
                            });
                        }
                    });
                    nt0.n8.b().q().x(y2Var, Boolean.FALSE);
                } else {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.na$$d
                        @Override // java.lang.Runnable
                        public final void run() {
                            naVar.e(i8VarH2);
                        }
                    });
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).D(new Runnable() { // from class: com.tencent.mm.ui.chatting.na$$e
            @Override // java.lang.Runnable
            public final void run() {
                bw.h1 h1Var3 = bw.h1.OK;
                bw.h1 h1Var4 = h1Var;
                na naVar2 = naVar;
                if (h1Var4 != h1Var3) {
                    naVar2.getClass();
                    return;
                }
                nx4.c cVar = naVar2.f189784a;
                if (cVar.l() != null) {
                    cVar.f315264l.getIntent().putExtra("deeplink_handled", true);
                    cVar.d();
                }
            }
        });
    }
}
