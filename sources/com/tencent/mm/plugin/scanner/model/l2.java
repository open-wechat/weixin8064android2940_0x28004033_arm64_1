package com.tencent.mm.plugin.scanner.model;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.qbar.WxQBarResult;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class l2 {

    /* renamed from: b */
    public static String f149651b = "";

    /* renamed from: c */
    public static String f149652c = "";

    /* renamed from: h */
    public static boolean f149657h;

    /* renamed from: i */
    public static boolean f149658i;

    /* renamed from: j */
    public static h2 f149659j;

    /* renamed from: k */
    public static long f149660k;

    /* renamed from: a */
    public static final l2 f149650a = new l2();

    /* renamed from: d */
    public static final HashMap f149653d = new HashMap();

    /* renamed from: e */
    public static final HashMap f149654e = new HashMap();

    /* renamed from: f */
    public static final HashMap f149655f = new HashMap();

    /* renamed from: g */
    public static final HashMap f149656g = new HashMap();

    public static final void A(int i16, int i17) {
        String str;
        String str2;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
            return;
        }
        if (i16 != 3) {
            str = "50167";
            str2 = "ScanPageScanTab";
        } else {
            str = "50168";
            str2 = "ScanPageTranslateTab";
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("page_out", ph5.c1.j(new oh5.l("page_id", str), new oh5.l("page_name", str2), new oh5.l("entrance_start_ms", f149652c), new oh5.l("tab_session_id", e(i16)), new oh5.l("entrance_id", f149651b), new oh5.l("scan_entrance", Integer.valueOf(i17))), 33924);
    }

    public static final void B(int i16) {
        if (j(i16)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 57 : 75);
        } else if (i16 == 12) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 105);
        }
    }

    public static final void C(int i16, int i17, int i18, BaseScanRequest baseScanRequest) {
        l2 l2Var;
        i2 i2VarG;
        if (i17 == 12 && (i2VarG = (l2Var = f149650a).g(i17)) != null) {
            i2VarG.f149603f = i18;
            long j16 = i2VarG.f149601d;
            long j17 = i2VarG.f149600c;
            if (j16 > j17) {
                i2VarG.f149602e = j16 - j17;
            }
            if (i2VarG.f149602e > 0) {
                oh5.l lVarC = l2Var.c(baseScanRequest);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportShowScanResultTime logId: %d, reportInfo: %s, scene: %d, bizId: %s, bizInfo: %s", 18560, i2VarG, Integer.valueOf(i16), lVarC.f319907d, lVarC.f319908e);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18560, i2VarG.f149598a, i2VarG.f149599b, Long.valueOf(i2VarG.f149600c), Long.valueOf(i2VarG.f149601d), Long.valueOf(i2VarG.f149602e), Integer.valueOf(i2VarG.f149603f), Integer.valueOf(i16), lVarC.f319907d, lVarC.f319908e, f149651b);
            }
            f149653d.put(Integer.valueOf(i17), "");
        }
    }

    public static final void D(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportStartRetry retryType: %d", Integer.valueOf(i16));
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1259, 20);
            g0Var.y(1259, 21);
        } else {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.y(1259, 20);
            g0Var2.y(1259, 22);
        }
    }

    public static final void E(int i16) {
        boolean zJ = j(i16);
        HashMap map = f149655f;
        if (zJ) {
            Integer num = (Integer) map.get(Integer.valueOf(i16));
            if (num != null && num.intValue() == 1) {
                return;
            }
            map.put(Integer.valueOf(i16), 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 50 : 70);
            return;
        }
        if (i16 == 12) {
            Integer num2 = (Integer) map.get(Integer.valueOf(i16));
            if (num2 != null && num2.intValue() == 1) {
                return;
            }
            map.put(Integer.valueOf(i16), 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 100);
        }
    }

    public static final void F(int i16) {
        boolean zJ = j(i16);
        HashMap map = f149655f;
        if (zJ) {
            Integer num = (Integer) map.get(Integer.valueOf(i16));
            if (num == null || num.intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanReporter", "reportStopScan tab not start or stopped, and ignore", null);
                return;
            } else {
                map.put(Integer.valueOf(i16), 2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 51 : 71);
                return;
            }
        }
        if (i16 == 12) {
            Integer num2 = (Integer) map.get(Integer.valueOf(i16));
            if (num2 == null || num2.intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanReporter", "reportStopScan tab not start or stopped, and ignore", null);
            } else {
                map.put(Integer.valueOf(i16), 2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 101);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(int r8) {
        /*
            r0 = 12
            if (r8 == r0) goto Lb
            boolean r0 = j(r8)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.util.HashMap r1 = com.tencent.mm.plugin.scanner.model.l2.f149653d
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.put(r0, r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r1.get(r0)
            java.util.HashMap r0 = com.tencent.mm.plugin.scanner.model.l2.f149654e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r1.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L4a
            int r3 = r0.length()
            if (r3 <= 0) goto L45
            r3 = r1
            goto L46
        L45:
            r3 = r2
        L46:
            if (r3 != r1) goto L4a
            r3 = r1
            goto L4b
        L4a:
            r3 = r2
        L4b:
            if (r3 == 0) goto Lb3
            if (r8 == 0) goto L5b
            int r3 = r8.length()
            if (r3 <= 0) goto L57
            r3 = r1
            goto L58
        L57:
            r3 = r2
        L58:
            if (r3 != r1) goto L5b
            goto L5c
        L5b:
            r1 = r2
        L5c:
            if (r1 == 0) goto Lb3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r3 = 44
            r1.append(r3)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            java.util.HashMap r3 = com.tencent.mm.plugin.scanner.model.l2.f149656g
            java.lang.Object r4 = r3.get(r1)
            com.tencent.mm.plugin.scanner.model.i2 r4 = (com.tencent.mm.plugin.scanner.model.i2) r4
            java.lang.String r5 = "<set-?>"
            if (r4 != 0) goto L91
            com.tencent.mm.plugin.scanner.model.i2 r2 = new com.tencent.mm.plugin.scanner.model.i2
            r2.<init>()
            kotlin.jvm.internal.o.g(r0, r5)
            r2.f149598a = r0
            kotlin.jvm.internal.o.g(r8, r5)
            r2.f149599b = r8
            r3.put(r1, r2)
            goto Lb3
        L91:
            java.lang.String r1 = ""
            r4.f149598a = r1
            r4.f149599b = r1
            r6 = 0
            r4.f149600c = r6
            r4.f149601d = r6
            r4.f149602e = r6
            r4.f149603f = r2
            r4.f149604g = r6
            r4.f149605h = r6
            r4.f149606i = r6
            r4.f149607j = r2
            kotlin.jvm.internal.o.g(r0, r5)
            r4.f149598a = r0
            kotlin.jvm.internal.o.g(r8, r5)
            r4.f149599b = r8
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.l2.a(int):void");
    }

    public static final void b(int i16, boolean z16, long j16, boolean z17) {
        l2 l2Var = f149650a;
        i2 i2VarG = l2Var.g(12);
        if (i2VarG == null) {
            return;
        }
        i2VarG.f149605h = j16;
        i2VarG.f149607j = l2Var.f(i16);
        long j17 = i2VarG.f149604g;
        if (j17 > 0) {
            long j18 = i2VarG.f149605h;
            if (j18 > 0) {
                i2VarG.f149606i = j18 - j17;
            }
        }
        if (i2VarG.f149606i > 0 || z17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18724, i2VarG.f149598a, i2VarG.f149599b, Integer.valueOf(i2VarG.f149607j), Integer.valueOf(z17 ? 3 : z16 ? 1 : 2), Long.valueOf(i2VarG.f149606i));
        }
    }

    public static final String d(int i16) {
        return (String) f149653d.get(Integer.valueOf(i16));
    }

    public static final String e(int i16) {
        return (String) f149654e.get(Integer.valueOf(i16));
    }

    public static final int h(BaseScanRequest baseScanRequest) {
        boolean z16 = baseScanRequest instanceof ScanGoodsRequest;
        if (z16 && ((ScanGoodsRequest) baseScanRequest).f149329m == 5) {
            return 1;
        }
        return (z16 && ((ScanGoodsRequest) baseScanRequest).f149330n == 2) ? 2 : 0;
    }

    public static final boolean j(int i16) {
        return i16 == 1 || i16 == 8 || i16 == 4;
    }

    public static final void k(int i16) {
        if (j(i16)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 56 : 74);
        } else if (i16 == 12) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 104);
        }
    }

    public static final void l(int i16, int i17, boolean z16) {
        Object objValueOf;
        h2 h2Var = f149659j;
        if (h2Var == null) {
            return;
        }
        kotlin.jvm.internal.o.d(h2Var);
        Integer numValueOf = Integer.valueOf(h2Var.f149585a.size());
        h2 h2Var2 = f149659j;
        kotlin.jvm.internal.o.d(h2Var2);
        Long lValueOf = Long.valueOf(h2Var2.f149587c);
        h2 h2Var3 = f149659j;
        kotlin.jvm.internal.o.d(h2Var3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportMultiCode result size: %d, tabSession: %d, scanSession: %d, chooseIndex: %d, resultOpType: %d", numValueOf, lValueOf, Long.valueOf(h2Var3.f149588d), Integer.valueOf(i17), Integer.valueOf(i16));
        h2 h2Var4 = f149659j;
        kotlin.jvm.internal.o.d(h2Var4);
        if (h2Var4.f149592h) {
            return;
        }
        kotlin.jvm.internal.o.d(f149659j);
        h2 h2Var5 = f149659j;
        kotlin.jvm.internal.o.d(h2Var5);
        h2Var5.f149592h = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        h2 h2Var6 = f149659j;
        kotlin.jvm.internal.o.d(h2Var6);
        Iterator it = h2Var6.f149585a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WxQBarResult wxQBarResult = (WxQBarResult) it.next();
            if (wxQBarResult != null) {
                String strEncode = URLEncoder.encode(wxQBarResult.f237465f, ProtocolPackage.ServerEncoding);
                kotlin.jvm.internal.o.f(strEncode, "encode(...)");
                arrayList.add(strEncode);
                arrayList2.add(Integer.valueOf(wxQBarResult.f237468i));
                String str = wxQBarResult.f237464e;
                arrayList3.add(str != null ? str : "");
            }
        }
        h2 h2Var7 = f149659j;
        kotlin.jvm.internal.o.d(h2Var7);
        if (h2Var7.f149590f > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            h2 h2Var8 = f149659j;
            kotlin.jvm.internal.o.d(h2Var8);
            objValueOf = String.valueOf(jCurrentTimeMillis - h2Var8.f149590f);
        } else {
            objValueOf = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[16];
        h2 h2Var9 = f149659j;
        kotlin.jvm.internal.o.d(h2Var9);
        objArr[0] = Long.valueOf(h2Var9.f149588d);
        h2 h2Var10 = f149659j;
        kotlin.jvm.internal.o.d(h2Var10);
        objArr[1] = Integer.valueOf(h2Var10.f149585a.size());
        String strE0 = ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportMultiCode result: ".concat(strE0), null);
        objArr[2] = strE0;
        objArr[3] = ph5.n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null);
        objArr[4] = Integer.valueOf(i16);
        Object obj = (String) ph5.n0.Y(arrayList, i17);
        if (obj == null) {
            obj = "";
        }
        objArr[5] = obj;
        Integer num = (Integer) ph5.n0.Y(arrayList2, i17);
        objArr[6] = Integer.valueOf(num != null ? num.intValue() : 0);
        h2 h2Var11 = f149659j;
        kotlin.jvm.internal.o.d(h2Var11);
        objArr[7] = Long.valueOf(h2Var11.f149586b);
        h2 h2Var12 = f149659j;
        kotlin.jvm.internal.o.d(h2Var12);
        objArr[8] = Long.valueOf(h2Var12.f149587c);
        objArr[9] = ph5.n0.e0(arrayList3, "#", null, null, 0, null, null, 62, null);
        objArr[10] = objValueOf;
        objArr[11] = 3;
        objArr[12] = Integer.valueOf(z16 ? 1 : 0);
        objArr[13] = 0;
        objArr[14] = 7;
        h2 h2Var13 = f149659j;
        kotlin.jvm.internal.o.d(h2Var13);
        objArr[15] = Long.valueOf(h2Var13.f149589e);
        g0Var.c(19332, objArr);
    }

    public static final void m(int i16, boolean z16, int i17, int i18) {
        String strValueOf;
        h2 h2Var = f149659j;
        if (h2Var == null) {
            return;
        }
        kotlin.jvm.internal.o.d(h2Var);
        Long lValueOf = Long.valueOf(h2Var.f149587c);
        h2 h2Var2 = f149659j;
        kotlin.jvm.internal.o.d(h2Var2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportMultiCodeOp tabSession:  %d, scanSession: %d, resultOpType: %d", lValueOf, Long.valueOf(h2Var2.f149588d), Integer.valueOf(i16));
        if (i16 == 4) {
            h2 h2Var3 = f149659j;
            kotlin.jvm.internal.o.d(h2Var3);
            h2Var3.f149591g = System.currentTimeMillis();
        }
        if (i16 == 5 || i16 == 6) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            h2 h2Var4 = f149659j;
            kotlin.jvm.internal.o.d(h2Var4);
            strValueOf = String.valueOf(jCurrentTimeMillis - h2Var4.f149591g);
        } else if (i16 != 7 || (strValueOf = e(i17)) == null) {
            strValueOf = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        h2 h2Var5 = f149659j;
        kotlin.jvm.internal.o.d(h2Var5);
        h2 h2Var6 = f149659j;
        kotlin.jvm.internal.o.d(h2Var6);
        h2 h2Var7 = f149659j;
        kotlin.jvm.internal.o.d(h2Var7);
        g0Var.c(19332, Long.valueOf(h2Var5.f149588d), 0, "", "", Integer.valueOf(i16), "", 0, 0, Long.valueOf(h2Var6.f149587c), "", strValueOf, 3, Integer.valueOf(z16 ? 1 : 0), Integer.valueOf(i18), 0, Long.valueOf(h2Var7.f149589e));
        if (i16 == 4) {
            g0Var.y(1259, 64);
        } else if (i16 == 5) {
            g0Var.y(1259, 66);
        } else {
            if (i16 != 6) {
                return;
            }
            g0Var.y(1259, 65);
        }
    }

    public static final void n(int i16) {
        if (j(i16)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 55 : 73);
        } else if (i16 == 12) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 103);
        }
    }

    public static final void o(int i16, int i17, int i18, int i19, int i26) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", ph5.c1.j(new oh5.l("view_id", "scan_code_jump_dot"), new oh5.l("code_type", Integer.valueOf(i17)), new oh5.l("code_sub_type", Integer.valueOf(i16)), new oh5.l("pic_from", Integer.valueOf(f149650a.f(i18))), new oh5.l("result_id", d(i19)), new oh5.l("entrance_start_ms", f149652c), new oh5.l("tab_session_id", e(i19)), new oh5.l("entrance_id", f149651b), new oh5.l("scan_entrance", Integer.valueOf(i26))), 33924);
    }

    public static final void p(int i16, int i17, int i18, int i19) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("scan_code_kv_identify", ph5.c1.j(new oh5.l("code_type", Integer.valueOf(i16)), new oh5.l("pic_from", Integer.valueOf(f149650a.f(i17))), new oh5.l("result_id", d(i18)), new oh5.l("entrance_start_ms", f149652c), new oh5.l("tab_session_id", e(i18)), new oh5.l("entrance_id", f149651b), new oh5.l("scan_entrance", Integer.valueOf(i19))), 33924);
    }

    public static final void q(int i16, boolean z16, int i17, int i18) {
        if (j(i16)) {
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 != 3) {
                        if (i17 != 4) {
                            return;
                        }
                    }
                }
                if (z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 58 : 76);
                    return;
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !f149658i ? 59 : 77);
                    return;
                }
            }
            if (z16) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(1259, !f149658i ? 52 : 72);
                if (i18 == 1) {
                    g0Var.y(1259, !f149658i ? 60 : 80);
                } else if (i18 > 1) {
                    g0Var.y(1259, !f149658i ? 61 : 81);
                }
            }
        }
    }

    public static final void r(int i16, int i17, int i18, int i19, int i26, long j16, long j17, int i27) {
        s(i16, i17, i18, i19, i26, j16, j17, i27 != 2 ? 1 : 2, 0, 0, "", 0, 0);
    }

    public static final void s(int i16, int i17, int i18, int i19, int i26, long j16, long j17, int i27, int i28, int i29, String cardTitle, int i36, int i37) {
        String string;
        kotlin.jvm.internal.o.g(cardTitle, "cardTitle");
        if (f149658i) {
            Object objE = e(i16);
            if (objE == null) {
                objE = Long.valueOf(System.currentTimeMillis());
            }
            Object objD = d(i16);
            if (objD == null) {
                objD = Long.valueOf(System.currentTimeMillis());
            }
            if (i19 > 0 || i26 > 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i26);
                sb6.append(';');
                sb6.append(i19);
                string = sb6.toString();
            } else {
                string = "";
            }
            String actionResult = string;
            String tabSession = objE.toString();
            String scanSession = objD.toString();
            String detectSession = String.valueOf(j17);
            String enterSession = f149651b;
            kotlin.jvm.internal.o.g(actionResult, "actionResult");
            kotlin.jvm.internal.o.g(tabSession, "tabSession");
            kotlin.jvm.internal.o.g(scanSession, "scanSession");
            kotlin.jvm.internal.o.g(detectSession, "detectSession");
            kotlin.jvm.internal.o.g(enterSession, "enterSession");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24121, Integer.valueOf(i17), Integer.valueOf(i18), actionResult, Long.valueOf(j16), tabSession, scanSession, detectSession, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(i29), cardTitle, Integer.valueOf(i36), enterSession, Integer.valueOf(i37));
        }
    }

    public static final void t(int i16, int i17, int i18, int i19, int i26, long j16, long j17, int i27, int i28, int i29, String cardTitle, int i36) {
        kotlin.jvm.internal.o.g(cardTitle, "cardTitle");
        s(i16, i17, i18, i19, i26, j16, j17, i27 == 2 ? 2 : 1, i28 + 1, i29, cardTitle, 0, i36);
    }

    public static final void u(int i16, int i17, int i18, long j16, long j17) {
        s(i16, i17, i18, 0, 0, j16, j17, 0, 0, 0, "", 0, 0);
    }

    public static final void v(int i16, int i17, int i18, int i19, int i26) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", ph5.c1.j(new oh5.l("view_id", "scan_goods_bubble"), new oh5.l("goods_type", Integer.valueOf(i19)), new oh5.l("pic_from", Integer.valueOf(f149650a.f(i16))), new oh5.l("result_id", d(i17)), new oh5.l("entrance_start_ms", f149652c), new oh5.l("tab_session_id", e(i17)), new oh5.l("entrance_id", f149651b), new oh5.l("scan_entrance", Integer.valueOf(i18)), new oh5.l("ret_code", Integer.valueOf(i26))), 33924);
    }

    public static final void w(boolean z16, int i16) {
        if (i16 == 1) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 102);
            }
        } else if (i16 == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, z16 ? 106 : 107);
        } else if (i16 == 4 && f149658i) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, z16 ? 78 : 79);
        }
    }

    public static final void x(int i16, int i17, int i18, BaseScanRequest baseScanRequest, int i19) {
        if (i17 != 12) {
            return;
        }
        String str = (String) f149654e.get(Integer.valueOf(i17));
        String str2 = (String) f149653d.get(Integer.valueOf(i17));
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        l2 l2Var = f149650a;
        int iF = l2Var.f(i18);
        oh5.l lVarC = l2Var.c(baseScanRequest);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18558, str, str2, Integer.valueOf(iF), Integer.valueOf(i19), Integer.valueOf(i16), lVarC.f319907d, lVarC.f319908e, f149651b);
    }

    public static final void y(int i16, int i17, int i18, int i19) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("scan_goods_svr_identify", ph5.c1.j(new oh5.l("pic_from", Integer.valueOf(f149650a.f(i16))), new oh5.l("result_id", d(i17)), new oh5.l("entrance_start_ms", f149652c), new oh5.l("tab_session_id", e(i17)), new oh5.l("entrance_id", f149651b), new oh5.l("scan_entrance", Integer.valueOf(i18)), new oh5.l("goods_type", Integer.valueOf(i19))), 33924);
    }

    public static final void z(int i16, int i17, boolean z16) {
        String str = (String) f149654e.get(Integer.valueOf(i16));
        if (str == null || str.length() == 0) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18561, str, Integer.valueOf(f149650a.i(i16, z16)), Integer.valueOf(i17), f149651b);
    }

    public final oh5.l c(BaseScanRequest baseScanRequest) {
        try {
            if ((baseScanRequest instanceof ScanGoodsRequest) && ((ScanGoodsRequest) baseScanRequest).f149329m == 5) {
                Bundle bundle = ((ScanGoodsRequest) baseScanRequest).f149328i;
                String string = bundle != null ? bundle.getString("key_sns_ad_ux_info", "") : "";
                kotlin.jvm.internal.o.d(string);
                String str = (String) ph5.n0.Y(wk5.n0.b0(string, new String[]{"|"}, false, 0, 6, null), 1);
                if (str == null) {
                    str = "";
                }
                return new oh5.l(str, string);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanReporter", e16, "getBizId exception", new Object[0]);
        }
        return new oh5.l("", "");
    }

    public final int f(int i16) {
        if (i16 != 1) {
            return i16 != 2 ? -1 : 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.scanner.model.i2 g(int r5) {
        /*
            r4 = this;
            java.util.HashMap r0 = com.tencent.mm.plugin.scanner.model.l2.f149654e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.util.HashMap r1 = com.tencent.mm.plugin.scanner.model.l2.f149653d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L29
            int r3 = r0.length()
            if (r3 <= 0) goto L24
            r3 = r1
            goto L25
        L24:
            r3 = r2
        L25:
            if (r3 != r1) goto L29
            r3 = r1
            goto L2a
        L29:
            r3 = r2
        L2a:
            if (r3 == 0) goto L5a
            if (r5 == 0) goto L3a
            int r3 = r5.length()
            if (r3 <= 0) goto L36
            r3 = r1
            goto L37
        L36:
            r3 = r2
        L37:
            if (r3 != r1) goto L3a
            goto L3b
        L3a:
            r1 = r2
        L3b:
            if (r1 == 0) goto L5a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r0 = 44
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.util.HashMap r0 = com.tencent.mm.plugin.scanner.model.l2.f149656g
            java.lang.Object r5 = r0.get(r5)
            com.tencent.mm.plugin.scanner.model.i2 r5 = (com.tencent.mm.plugin.scanner.model.i2) r5
            return r5
        L5a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.l2.g(int):com.tencent.mm.plugin.scanner.model.i2");
    }

    public final int i(int i16, boolean z16) {
        if (i16 != 1 && i16 != 8) {
            if (i16 == 12) {
                return 2;
            }
            if (i16 == 3) {
                return 3;
            }
            if (i16 != 4) {
                return 0;
            }
        }
        return z16 ? 4 : 1;
    }
}
