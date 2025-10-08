package xq1;

import com.tencent.mm.autogen.mmdata.rpt.SdkCgiReportErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z2;
import iw1.c0;
import iw1.e0;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import wk5.n0;
import wq4.at;
import wq4.fe5;
import wq4.he5;
import wq4.y14;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f426907a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f426908b = new AtomicBoolean(true);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f426909c = new Object();

    public static final void m(int i16, String reportKey) {
        long jCurrentTimeMillis;
        kotlin.jvm.internal.o.g(reportKey, "reportKey");
        g gVar = f426907a;
        try {
            oh5.l lVar = null;
            r4 r4VarG = gVar.g("SDKCgiReportUtilsMap", null);
            if (r4VarG != null) {
                String strS = r4VarG.s(reportKey);
                int i17 = 0;
                if (strS != null) {
                    List listB0 = n0.b0(strS, new String[]{"$"}, false, 0, 6, null);
                    if (listB0.size() >= 2) {
                        try {
                            lVar = new oh5.l(Integer.valueOf(Integer.parseInt((String) listB0.get(0))), Long.valueOf(Long.parseLong((String) listB0.get(1))));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                if (lVar == null) {
                    jCurrentTimeMillis = 0;
                } else if (gVar.a(((Number) lVar.f319908e).longValue())) {
                    kotlin.jvm.internal.o.d(strS);
                    gVar.l(10, strS);
                    jCurrentTimeMillis = 0;
                } else {
                    int iIntValue = ((Number) lVar.f319907d).intValue();
                    jCurrentTimeMillis = ((Number) lVar.f319908e).longValue();
                    i17 = iIntValue;
                }
                if (jCurrentTimeMillis == 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                r4VarG.A(reportKey, (i16 + i17) + '$' + jCurrentTimeMillis + '$' + reportKey);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if ((r0 >= 0 && r0 < 12) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(long r9) {
        /*
            r8 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r0 - r9
            r4 = 3600000(0x36ee80, float:5.044674E-39)
            long r4 = (long) r4
            long r2 = r2 / r4
            r4 = 12
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 1
            if (r2 < 0) goto L13
            return r3
        L13:
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r2.setTimeInMillis(r9)
            r6 = 11
            int r2 = r2.get(r6)
            java.util.Calendar r7 = java.util.Calendar.getInstance()
            r7.setTimeInMillis(r0)
            int r0 = r7.get(r6)
            r6 = 0
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            r6 = 0
            if (r1 > 0) goto L38
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = r6
        L39:
            r7 = 12
            if (r1 == 0) goto L48
            if (r7 > r0) goto L45
            r1 = 24
            if (r0 >= r1) goto L45
            r1 = r3
            goto L46
        L45:
            r1 = r6
        L46:
            if (r1 != 0) goto L60
        L48:
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 > 0) goto L54
            r4 = 24
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L54
            r1 = r3
            goto L55
        L54:
            r1 = r6
        L55:
            if (r1 == 0) goto L91
            if (r0 < 0) goto L5d
            if (r0 >= r7) goto L5d
            r1 = r3
            goto L5e
        L5d:
            r1 = r6
        L5e:
            if (r1 == 0) goto L91
        L60:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "lastTime = "
            r1.<init>(r4)
            r1.append(r9)
            java.lang.String r9 = " timeSection = "
            r1.append(r9)
            r1.append(r2)
            java.lang.String r9 = "  curTime = "
            r1.append(r9)
            long r9 = java.lang.System.currentTimeMillis()
            r1.append(r9)
            java.lang.String r9 = ", curTimeSection = "
            r1.append(r9)
            r1.append(r0)
            java.lang.String r9 = r1.toString()
            r10 = 0
            java.lang.String r0 = "MicroMsg.MMKvUtils"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r10)
            return r3
        L91:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.g.a(long):boolean");
    }

    public final String b(int i16, String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        String strC = c(i16, str, str2);
        if (strC == null) {
            return null;
        }
        return strC + '_' + str3;
    }

    public final String c(int i16, String str, String str2) {
        if (i16 <= 0) {
            return null;
        }
        if (str == null) {
            m2.s("MicroMsg.MMKvUtils", "itemId is null", null);
            str = "";
        }
        if (str2 == null) {
            m2.s("MicroMsg.MMKvUtils", "eventId is null", null);
            str2 = "";
        }
        return i16 + '_' + str + '_' + str2;
    }

    public final String d(int i16, y14 dataInfo) {
        fe5 fe5Var;
        kotlin.jvm.internal.o.g(dataInfo, "dataInfo");
        he5 he5Var = dataInfo.f414829e;
        return c(i16, (he5Var == null || (fe5Var = he5Var.f400750d) == null) ? null : fe5Var.f399009e, he5Var != null ? he5Var.f400751e : null);
    }

    public final at e(int i16) {
        try {
            r4 r4VarG = g("SDKCgiReportUtilsMap", Integer.valueOf(i16));
            if (r4VarG == null) {
                return null;
            }
            synchronized (f426909c) {
                byte[] bArrJ = r4VarG.j(String.valueOf(i16));
                if (bArrJ == null) {
                    return null;
                }
                at atVar = new at();
                atVar.parseFrom(bArrJ);
                return atVar;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final String f(String reportKey, long j16) {
        kotlin.jvm.internal.o.g(reportKey, "reportKey");
        String strA = z2.a("reportKey: " + reportKey + " reportId: " + j16);
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        return strA;
    }

    public final r4 g(String key, Integer num) {
        kotlin.jvm.internal.o.g(key, "key");
        int iM = qy1.d.g().m();
        if (iM == 0) {
            return null;
        }
        String str = iM + '_' + key;
        if (num != null) {
            str = str + '_' + num;
        }
        return r4.H(str);
    }

    public final long h(String mmkvKey, int i16) {
        kotlin.jvm.internal.o.g(mmkvKey, "mmkvKey");
        try {
            r4 r4VarG = g(mmkvKey, Integer.valueOf(i16));
            if (r4VarG != null) {
                return r4VarG.g();
            }
            return -1L;
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:7|(4:77|9|(11:11|(1:16)(1:15)|(1:18)(2:19|20)|21|59|85|60|(2:63|61)|87|65|96)|22)(3:23|24|(5:26|27|(4:74|29|(4:31|32|(1:37)(1:36)|(2:(4:76|40|(2:42|(2:91|44)(2:45|93))(1:90)|46)(2:89|47)|48)(6:50|51|52|79|53|94))(2:54|92)|55)|88|57)(1:22))|58|59|85|60|(1:61)|87|65|96) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014b A[Catch: Exception -> 0x0155, LOOP:0: B:61:0x0145->B:63:0x014b, LOOP_END, TRY_LEAVE, TryCatch #6 {Exception -> 0x0155, blocks: (B:60:0x0141, B:61:0x0145, B:63:0x014b), top: B:85:0x0141 }] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.tencent.mm.protobuf.f, wq4.y14] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.tencent.mm.protobuf.f, wq4.y14] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l i(java.lang.String r24, int r25, java.lang.String r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.g.i(java.lang.String, int, java.lang.String, boolean):oh5.l");
    }

    public final long j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            r4 r4VarG = g("SDKCgiReportItemIdMap", null);
            if (r4VarG != null) {
                long jO = r4VarG.o("key_cgi_report_id");
                if (jO > 0 && jCurrentTimeMillis <= jO) {
                    jCurrentTimeMillis = 1 + jO;
                }
                r4VarG.y("key_cgi_report_id", jCurrentTimeMillis);
            }
        } catch (Exception unused) {
        }
        return jCurrentTimeMillis;
    }

    public final long k(int i16) {
        if (i16 == 0) {
            return 0L;
        }
        vq1.a aVar = vq1.a.f385429a;
        if (vq1.a.f385435g == null) {
            vq1.a.f385435g = Long.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Ba(c0.clicfg_data_report_sdk_cgi_send_fail_retry_delay, 10000L));
        }
        Long l16 = vq1.a.f385435g;
        double dLongValue = l16 != null ? l16.longValue() : 10000L;
        if (vq1.a.f385434f == null) {
            vq1.a.f385434f = Integer.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(c0.clicfg_data_report_sdk_cgi_send_fail_retry_factor, 2));
        }
        return (long) (dLongValue * Math.pow((vq1.a.f385434f != null ? r0.intValue() : 2) * 1.0d, i16 - 1));
    }

    public final void l(int i16, String errorSource) {
        kotlin.jvm.internal.o.g(errorSource, "errorSource");
        SdkCgiReportErrorReportStruct sdkCgiReportErrorReportStruct = new SdkCgiReportErrorReportStruct();
        sdkCgiReportErrorReportStruct.f57235d = i16;
        sdkCgiReportErrorReportStruct.f57236e = sdkCgiReportErrorReportStruct.b("ErrorSource", errorSource, true);
        sdkCgiReportErrorReportStruct.k();
    }

    public final void n(int i16, at config) {
        kotlin.jvm.internal.o.g(config, "config");
        try {
            r4 r4VarG = g("SDKCgiReportUtilsMap", Integer.valueOf(i16));
            if (r4VarG != null) {
                synchronized (f426909c) {
                    r4VarG.D(String.valueOf(i16), config.toByteArray());
                }
            }
        } catch (Exception unused) {
        }
    }
}
