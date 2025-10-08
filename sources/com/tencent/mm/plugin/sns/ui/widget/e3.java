package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class e3 {

    /* renamed from: a */
    public static final e3 f161263a = new e3();

    /* renamed from: b */
    public static final HashMap f161264b = new HashMap();

    /* renamed from: c */
    public static final HashMap f161265c = new HashMap();

    /* renamed from: d */
    public static int f161266d;

    public final void a(String str, String str2, g1 g1Var, HashMap map) {
        SnsMethodCalculate.markStartTimeMs("checkIdInMap", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            kotlin.jvm.internal.o.d(obj);
            ((Map) obj).put(str2, g1Var);
        } else {
            HashMap map2 = new HashMap();
            map2.put(str2, g1Var);
            map.put(str, map2);
        }
        SnsMethodCalculate.markEndTimeMs("checkIdInMap", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
    }

    public final g1 b(String str, String str2, int i16, String str3) {
        g1 g1Var;
        SnsMethodCalculate.markStartTimeMs("getReportItemWrapper", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        if (f161266d == 1) {
            HashMap map = f161265c;
            HashMap map2 = (HashMap) map.get(str);
            g1Var = map2 != null ? (g1) map2.get(str2) : null;
            if (g1Var != null) {
                SnsMethodCalculate.markEndTimeMs("getReportItemWrapper", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
                return g1Var;
            }
            g1 g1Var2 = new g1(str2, str3 != null ? str3.length() : 0, 0, 0, i16, 0, 0, 108, null);
            a(str, str2, g1Var2, map);
            SnsMethodCalculate.markEndTimeMs("getReportItemWrapper", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
            return g1Var2;
        }
        HashMap map3 = f161264b;
        HashMap map4 = (HashMap) map3.get(str);
        g1Var = map4 != null ? (g1) map4.get(str2) : null;
        if (g1Var != null) {
            SnsMethodCalculate.markEndTimeMs("getReportItemWrapper", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
            return g1Var;
        }
        g1 g1Var3 = new g1(str2, str3 != null ? str3.length() : 0, 0, 0, i16, 0, 0, 108, null);
        a(str, str2, g1Var3, map3);
        SnsMethodCalculate.markEndTimeMs("getReportItemWrapper", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        return g1Var3;
    }

    public final void c(String feedId, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("markCommentClk", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        if (mv5Var != null) {
            vc5.g.c("MicroMsg.SnsSessionCmtReportManager", "markCommentClk: " + feedId + ", " + mv5Var.f405210m);
            g1 g1VarB = f161263a.b(feedId, String.valueOf(mv5Var.f405210m), mv5Var.f405222y, mv5Var.f405208h);
            SnsMethodCalculate.markStartTimeMs("getClkCnt", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            int i16 = g1VarB.f161279d;
            SnsMethodCalculate.markEndTimeMs("getClkCnt", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            SnsMethodCalculate.markStartTimeMs("setClkCnt", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            g1VarB.f161279d = i16 + 1;
            SnsMethodCalculate.markEndTimeMs("setClkCnt", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        }
        SnsMethodCalculate.markEndTimeMs("markCommentClk", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0038 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r17, java.lang.String r18, java.util.HashMap r19) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.e3.d(int, java.lang.String, java.util.HashMap):void");
    }

    public final void e(int i16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("reportSessionCustomEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("sns_session_cmt_exp", ph5.c1.j(new oh5.l("sns_scene", Integer.valueOf(i16)), new oh5.l("sessionid_sns", str), new oh5.l("cmtlist", str2)), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSessionCustomEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
    }

    public final void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCurrentScene", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        vc5.g.c("MicroMsg.SnsSessionCmtReportManager", "currentScene: " + i16);
        f161266d = i16;
        SnsMethodCalculate.markEndTimeMs("setCurrentScene", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
    }
}
