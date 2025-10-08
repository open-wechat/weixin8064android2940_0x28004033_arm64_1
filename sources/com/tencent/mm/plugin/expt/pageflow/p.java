package com.tencent.mm.plugin.expt.pageflow;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.PageFlowDetailStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;

/* loaded from: classes6.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public static p f94281a;

    public final void a(d0 d0Var, PageFlowDetailStruct pageFlowDetailStruct) {
        r4 r4VarH;
        if (a3.q()) {
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            int iO = x8.O(sy1.c.b().c(d0Var, "", false), 0);
            if (iO <= 0) {
                return;
            }
            int i16 = rg0.m.i();
            if (i16 == 0) {
                r4VarH = null;
            } else {
                r4VarH = r4.H(i16 + "_WxPageFlowMerge");
            }
            if (r4VarH == null) {
                return;
            }
            String str = r4VarH.getString(d0Var.name(), "") + "|" + pageFlowDetailStruct.p(";");
            long j16 = r4VarH.getLong(d0Var.name() + "_rpttime", 0L);
            if ((str.length() >= iO || x8.H1(j16) > 3600) && pageFlowDetailStruct.f56908h % 2 == 0) {
                r4VarH.putLong(d0Var.name() + "_rpttime", x8.i1());
                r4VarH.putString(d0Var.name(), "");
                g0.INSTANCE.kvStat(16562, str);
                if (d0Var == d0.clicfg_weixin_mm_hell_hound) {
                    ot4.d.b(new n(this, str), "report_weixin_app_time");
                }
            } else {
                r4VarH.putString(d0Var.name(), str);
            }
            SystemClock.elapsedRealtime();
        }
    }

    public void b(PageFlowDetailStruct pageFlowDetailStruct) {
        if (pageFlowDetailStruct == null) {
            return;
        }
        int i16 = (int) pageFlowDetailStruct.f56908h;
        if (i16 == 1 || i16 == 2) {
            a(d0.clicfg_weixin_mm_app_mgr, pageFlowDetailStruct);
            if (x8.O(sy1.c.b().c(d0.clicfg_weixin_rpt_mm_app_mgr, "", false), 0) > 0) {
                pageFlowDetailStruct.k();
            }
        }
        if (i16 == 3 || i16 == 4) {
            a(d0.clicfg_weixin_mm_life_call, pageFlowDetailStruct);
            if (x8.O(sy1.c.b().c(d0.clicfg_weixin_rpt_mm_life_call, "", false), 0) > 0) {
                pageFlowDetailStruct.k();
            }
        }
        if ((i16 == 7 || i16 == 8) && ex1.a.d() && ex1.a.c()) {
            a(d0.clicfg_weixin_mm_hell_hound, pageFlowDetailStruct);
            if (x8.O(sy1.c.b().c(d0.clicfg_weixin_rpt_mm_hell_hound, "", false), 0) > 0) {
                pageFlowDetailStruct.k();
            }
        }
    }
}
