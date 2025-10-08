package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

/* loaded from: classes13.dex */
public abstract class h {
    public static void a(BallInfo ballInfo, List list) {
        int i16;
        int i17 = ballInfo.M.f87678n;
        int size = list.size();
        int i18 = 0;
        int i19 = 1;
        int i26 = 1;
        for (int i27 = 0; i27 < size; i27++) {
            BallInfo ballInfo2 = (BallInfo) list.get(i27);
            boolean z16 = ballInfo2.I;
            if (z16) {
                i18++;
            }
            if (z16 == ballInfo.I && (i16 = ballInfo2.M.f87681q) >= i19) {
                i19 = i16 + 1;
                i26 = i16;
            }
        }
        String str = String.format("%s_%d", rg0.j1.b().j(), Long.valueOf(ballInfo.C));
        BallReportInfo ballReportInfo = ballInfo.M;
        ballReportInfo.f87679o = str;
        ballReportInfo.f87680p = size <= 1 ? String.format("Aggre_%s", str) : ((BallInfo) list.get(0)).M.f87680p;
        ballReportInfo.f87681q = i19;
        if (ballReportInfo.f87671d == 6) {
            ballReportInfo.f87681q = i26;
        }
        try {
            Object[] objArr = new Object[15];
            objArr[0] = Long.valueOf(ballInfo.B);
            objArr[1] = Integer.valueOf(ballReportInfo.f87671d);
            objArr[2] = Integer.valueOf(ballReportInfo.f87672e);
            objArr[3] = ballReportInfo.f87679o;
            int i28 = 4;
            objArr[4] = ballReportInfo.f87680p;
            objArr[5] = Integer.valueOf(ballReportInfo.f87681q);
            objArr[6] = Integer.valueOf(size - i18);
            objArr[7] = Integer.valueOf(i18);
            objArr[8] = Integer.valueOf(ballInfo.I ? 1 : 2);
            objArr[9] = Integer.valueOf(ballReportInfo.f87673f);
            String str2 = ballReportInfo.f87674g;
            boolean z17 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            objArr[10] = eo.r0.a(str2);
            String str4 = ballReportInfo.f87675h;
            if (str4 == null) {
                str4 = "";
            }
            objArr[11] = eo.r0.a(str4);
            String str5 = ballReportInfo.f87676i;
            if (str5 != null) {
                str3 = str5;
            }
            objArr[12] = eo.r0.a(str3);
            int i29 = ballInfo.H;
            if (i29 != 8 && i29 != 4) {
                i28 = i29;
            }
            objArr[13] = Integer.valueOf(i28);
            objArr[14] = Integer.valueOf(i17);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(17602, String.format("%d,%d,%d,%s,%s,%d,%d,%d,%d,%d,%s,%s,%s,%d,%d", objArr));
        } catch (Exception unused) {
        }
        boolean zQ = ji1.w.q(ballInfo);
        boolean z18 = ballInfo.f87636f == 2;
        if (zQ || z18) {
            HashMap map = new HashMap();
            map.put("float_win_type", Integer.valueOf(zQ ? 1 : 2));
            map.put("view_id", "float_win");
            map.put("float_win_id", ballInfo.f87634d + '_' + ballInfo.f87637g);
            if (zQ) {
                map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.f(list)).size()));
            } else {
                map.put("float_win_cnt", Integer.valueOf(((Vector) ji1.w.g(list)).size()));
            }
            map.put("state_type", Integer.valueOf(BallReportInfo.b(ballInfo.H)));
            String strA = BallReportInfo.a(ballInfo.f87634d);
            kotlin.jvm.internal.o.f(strA, "getKV33488ReportBizName(...)");
            map.put("bizname", strA);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("float_win_add_succ", map, 33488);
        }
    }

    public static void b(BallInfo ballInfo, int i16) {
        long jCurrentTimeMillis;
        if (i16 != 18 || ballInfo.E <= 0) {
            jCurrentTimeMillis = 0;
        } else {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - ballInfo.E;
        }
        c(ballInfo, i16, 0L, 0L, 0L, 0L, jCurrentTimeMillis);
    }

    public static void c(BallInfo ballInfo, int i16, long j16, long j17, long j18, long j19, long j26) {
        BallReportInfo ballReportInfo = ballInfo.M;
        Object[] objArr = new Object[10];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = ballReportInfo.f87679o;
        objArr[2] = ballReportInfo.f87680p;
        objArr[3] = Long.valueOf(j16);
        objArr[4] = Long.valueOf(j17);
        objArr[5] = Long.valueOf(j18);
        objArr[6] = Integer.valueOf(ballInfo.I ? 1 : 2);
        objArr[7] = Integer.valueOf(ballReportInfo.f87681q);
        objArr[8] = Long.valueOf(j19);
        objArr[9] = Long.valueOf(j26);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(17604, String.format("%d,%s,%s,%d,%d,%d,%d,%d,%d,%d", objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(com.tencent.mm.plugin.ball.model.BallInfo r16, boolean r17) {
        /*
            r0 = r16
            com.tencent.mm.plugin.ball.model.BallReportInfo r1 = r0.M
            int r1 = r1.f87677m
            r2 = 10
            if (r1 == r2) goto L25
            r3 = 9
            if (r1 == r3) goto L25
            r3 = 8
            if (r1 == r3) goto L25
            r3 = 11
            if (r1 == r3) goto L25
            r3 = 14
            if (r1 == r3) goto L25
            r3 = 15
            if (r1 == r3) goto L25
            r3 = 16
            if (r1 != r3) goto L23
            goto L25
        L23:
            r3 = 0
            goto L26
        L25:
            r3 = 1
        L26:
            if (r3 != 0) goto L39
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.FloatBallReportLogic"
            java.lang.String r2 = "removeBallReport unexpected opType:%d"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r2, r0)
            return
        L39:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r0.B
            long r8 = r3 - r5
            long r5 = r0.C
            long r6 = r3 - r5
            r10 = 0
            com.tencent.mm.plugin.ball.model.BallReportInfo r1 = r0.M
            if (r17 == 0) goto L6c
            java.lang.String r5 = r1.f87680p
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L6c
            java.lang.String r5 = r1.f87680p
            java.lang.String r12 = "_"
            r13 = -1
            java.lang.String[] r5 = r5.split(r12, r13)
            int r12 = r5.length
            r13 = 3
            if (r12 != r13) goto L6c
            r12 = 2
            r5 = r5[r12]     // Catch: java.lang.Exception -> L6c
            long r12 = com.tencent.mm.sdk.platformtools.x8.E1(r5)     // Catch: java.lang.Exception -> L6c
            long r12 = r3 - r12
            goto L6d
        L6c:
            r12 = r10
        L6d:
            int r1 = r1.f87677m
            if (r1 != r2) goto L79
            long r14 = r0.E
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 <= 0) goto L79
            long r3 = r3 - r14
            r10 = r3
        L79:
            r2 = 0
            r0 = r16
            r4 = r12
            c(r0, r1, r2, r4, r6, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.service.h.d(com.tencent.mm.plugin.ball.model.BallInfo, boolean):void");
    }
}
