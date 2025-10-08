package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* loaded from: classes13.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static long f87742a;

    /* renamed from: b, reason: collision with root package name */
    public static long f87743b;

    public static final void a(int i16, int i17, int i18) {
        if (i17 == 1) {
            f87743b = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (i17 == 2 || i17 == 3) ? (int) (System.currentTimeMillis() - f87743b) : 0;
        List list = s.E0().f87802a;
        kotlin.jvm.internal.o.f(list, "getBallInfoListSync(...)");
        b(list, i16, i17, 1, i18, iCurrentTimeMillis);
    }

    public static final void b(List ballList, int i16, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(ballList, "ballList");
        HashMap map = new HashMap();
        if (i17 == 2 || i17 == 3) {
            map.put("float_list_time_ms", Integer.valueOf(i26));
        }
        map.put("float_win_type", Integer.valueOf(i18));
        if (i18 == 1) {
            map.put("action_direction", Integer.valueOf(i19));
            map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.f(ballList)).size()));
            map.put("float_list_act", Integer.valueOf(i16));
        } else {
            map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.g(ballList)).size()));
        }
        map.put("view_id", "float_win_list");
        Iterator it = ballList.iterator();
        String strConcat = "";
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (!ballInfo.f87633J) {
                if (!ji1.w.q(ballInfo) || i18 != 1) {
                    if (!(ballInfo.f87636f == 2) || i18 != 2) {
                    }
                }
                if (strConcat.length() > 0) {
                    strConcat = strConcat.concat("#");
                }
                strConcat = strConcat + BallReportInfo.a(ballInfo.f87634d) + '_' + BallReportInfo.b(ballInfo.H);
            }
        }
        map.put("bizname_statetype_list", strConcat);
        map.put("float_list_act_result", Integer.valueOf(i17));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("float_win_list_action", map, 33488);
    }

    public static final void c(BallInfo target, List ballList, int i16) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(ballList, "ballList");
        boolean zQ = ji1.w.q(target);
        boolean z16 = target.f87636f == 2;
        if (zQ || z16) {
            HashMap map = new HashMap();
            map.put("float_win_type", Integer.valueOf(zQ ? 1 : 2));
            map.put("view_id", "float_win");
            map.put("float_win_id", target.f87634d + '_' + target.f87637g);
            if (zQ) {
                map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.f(ballList)).size()));
            } else {
                map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.g(ballList)).size()));
            }
            map.put("state_type", Integer.valueOf(BallReportInfo.b(target.H)));
            String strA = BallReportInfo.a(target.f87634d);
            kotlin.jvm.internal.o.f(strA, "getKV33488ReportBizName(...)");
            map.put("bizname", strA);
            map.put("float_win_action", Integer.valueOf(i16));
            map.put("float_win_add_ms", Long.valueOf(target.C));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("float_win_action", map, 33488);
        }
    }

    public static final void d(int i16) {
        if (i16 == 1) {
            f87742a = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = i16 == 2 ? (int) (System.currentTimeMillis() - f87742a) : 0;
        List list = s.E0().f87802a;
        kotlin.jvm.internal.o.f(list, "getBallInfoListSync(...)");
        b(list, 0, i16, 2, 0, iCurrentTimeMillis);
    }
}
