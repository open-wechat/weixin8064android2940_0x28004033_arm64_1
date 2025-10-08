package com.tencent.mm.game.report;

import android.content.Context;
import android.content.pm.PackageInfo;
import bv4.n0;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import ds.i0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import rg0.j1;

/* loaded from: classes6.dex */
public class c extends td0.a {
    public static void f(GameWebPerformanceInfo gameWebPerformanceInfo) throws UnsupportedEncodingException {
        long j16;
        long j17;
        long j18;
        long j19;
        long j26;
        String str;
        int i16;
        long j27;
        String strEncode;
        m2.j("MicroMsg.GameReportImpl", "reportWebPerformanceInMM, %s", gameWebPerformanceInfo.toString());
        long j28 = gameWebPerformanceInfo.f64188s;
        long j29 = gameWebPerformanceInfo.f64187r;
        long j36 = j28 - j29 > 0 ? j28 - j29 : 0L;
        long j37 = gameWebPerformanceInfo.f64189t - j29;
        long j38 = gameWebPerformanceInfo.f64190u;
        int i17 = j38 > 0 ? 1 : 0;
        if (i17 == 1) {
            j17 = j38 - j29;
            j16 = gameWebPerformanceInfo.f64191v - j29;
        } else {
            j16 = 0;
            j17 = 0;
        }
        int i18 = gameWebPerformanceInfo.f64180h;
        if (i18 == 1) {
            j18 = gameWebPerformanceInfo.f64192w - j29;
            j19 = gameWebPerformanceInfo.f64193x - j29;
        } else {
            j18 = 0;
            j19 = 0;
        }
        long j39 = gameWebPerformanceInfo.f64194y - j29;
        long j46 = gameWebPerformanceInfo.f64195z - j29;
        long j47 = gameWebPerformanceInfo.A - j29;
        long j48 = gameWebPerformanceInfo.B - j29;
        long j49 = gameWebPerformanceInfo.C;
        if (j49 != 0) {
            long j56 = j49 - j29;
            j26 = (i18 != 0 || j56 >= 0) ? j56 : -1L;
        } else {
            j26 = 0;
        }
        long j57 = gameWebPerformanceInfo.D - j29;
        long j58 = gameWebPerformanceInfo.E - j29;
        long j59 = 0;
        if (i18 == 0 && j58 <= 0) {
            j58 = -1;
        }
        long j66 = j58;
        long j67 = gameWebPerformanceInfo.F;
        if (j67 > 0) {
            str = "MicroMsg.GameReportImpl";
            i16 = 1;
        } else {
            str = "MicroMsg.GameReportImpl";
            i16 = 0;
        }
        long j68 = j67 - j29;
        if (i16 == 0 || (i18 == 0 && j68 <= 0)) {
            j68 = -1;
        }
        int i19 = gameWebPerformanceInfo.f64182m;
        long j69 = j68;
        if (i19 == 0) {
            long j76 = gameWebPerformanceInfo.G - j29;
            long j77 = j76 <= 0 ? -1L : j76;
            long j78 = gameWebPerformanceInfo.H - j29;
            if (j78 <= 0) {
                j78 = -1;
            }
            j59 = j77;
            j27 = j78;
        } else {
            j27 = 0;
        }
        long j79 = gameWebPerformanceInfo.f64175J - j29;
        m2.j(str, "url : %s, pkgId: %s, isLuggage : %d, isWePkg: %d, isPreloadWePkg: %d, isPreloadWebCore: %d, hasLoadFinished: %d, gameCenterUICreate: %d, startWebUI: %d,preloadWePkgBgn: %d, preloadWePkgEnd: %d, preloadWebCoreBgn: %d, preloadWebCoreEnd: %d,webUICreate: %d, webUIOnshowBgn: %d, createViewBgn: %d, createViewEnd: %d, jsbridgeInject: %d, loadUrlBgn: %d, onPageStarted: %d, onPageFinished: %d, getA8keyBgn: %d, getA8keyEnd: %d, webUIInfront: %d,webUIDestroy: %d", gameWebPerformanceInfo.f64176d, gameWebPerformanceInfo.f64186q, Integer.valueOf(gameWebPerformanceInfo.f64178f), Integer.valueOf(gameWebPerformanceInfo.f64179g), Integer.valueOf(i17), Integer.valueOf(gameWebPerformanceInfo.f64180h), Integer.valueOf(i16), Long.valueOf(j36), Long.valueOf(j37), Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j39), Long.valueOf(j46), Long.valueOf(j47), Long.valueOf(j48), Long.valueOf(j26), Long.valueOf(j57), Long.valueOf(j66), Long.valueOf(j69), Long.valueOf(j59), Long.valueOf(j27), Long.valueOf(gameWebPerformanceInfo.I), Long.valueOf(j79));
        try {
            strEncode = URLEncoder.encode(gameWebPerformanceInfo.f64176d, ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused) {
            strEncode = "";
        }
        String str2 = strEncode;
        g0 g0Var = g0.INSTANCE;
        g0Var.c(16141, str2, Integer.valueOf(gameWebPerformanceInfo.f64178f), Integer.valueOf(gameWebPerformanceInfo.f64179g), Integer.valueOf(i17), Integer.valueOf(gameWebPerformanceInfo.f64180h), Long.valueOf(j36), Long.valueOf(j37), Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j39), Long.valueOf(j46), Long.valueOf(j47), Long.valueOf(j48), Long.valueOf(j26), Long.valueOf(j57), Long.valueOf(j66), Long.valueOf(j69), Long.valueOf(j59), Long.valueOf(j27), Long.valueOf(gameWebPerformanceInfo.I), Long.valueOf(j79), Integer.valueOf(i16), gameWebPerformanceInfo.f64186q, Integer.valueOf(gameWebPerformanceInfo.f64181i), gameWebPerformanceInfo.f64177e, w4.c(a3.f181960a), Integer.valueOf(gameWebPerformanceInfo.f64184o), Integer.valueOf(i19), Integer.valueOf(gameWebPerformanceInfo.f64185p), gameWebPerformanceInfo.M, gameWebPerformanceInfo.N, gameWebPerformanceInfo.P);
        if (i16 != 1) {
            if (gameWebPerformanceInfo.f64179g == 1) {
                g0Var.B(949L, 5L, 1L);
                return;
            } else {
                g0Var.B(949L, 6L, 1L);
                return;
            }
        }
        if (gameWebPerformanceInfo.f64184o == 0) {
            g0Var.B(949L, 4L, 1L);
        }
        if (gameWebPerformanceInfo.H == -1) {
            g0Var.B(949L, 7L, 1L);
        }
    }

    @Override // td0.a
    public void b(int i16, String str, String str2, long j16) {
        g0.INSTANCE.c(16171, 0, Integer.valueOf(i16), str, str2, Long.valueOf(j16));
    }

    @Override // td0.a
    public void c(String str, int i16, int i17, String str2, String str3) {
        if (a.f64174d == null) {
            synchronized (a.class) {
                if (a.f64174d == null) {
                    a.f64174d = new a();
                }
            }
        }
        a.f64174d.getClass();
        m2.j("MicroMsg.GameMsgReportService", "appId = %s, opType = %d, opStatus = %d, extInfo = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str3);
        j1.d().g(new h(str, i16, i17, str2, str3));
    }

    @Override // td0.a
    public void d(Context context, String str, String str2, String str3, int i16, int i17, int i18, String str4, long j16, String str5, String str6, int i19) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.GameReportImpl", "reportMsgClick fail, appId is null", null);
            return;
        }
        Context context2 = context == null ? a3.f181960a : context;
        ((cs.c) ((i0) n0.c(i0.class))).getClass();
        m mVarI = w.i(str, false, false);
        if (mVarI == null) {
            m2.e("MicroMsg.GameReportImpl", "reportMsgClick fail, appinfo is null", null);
            return;
        }
        Object[] objArr = new Object[19];
        objArr[0] = str;
        PackageInfo packageInfoA = zc1.b.a(context2, str2);
        objArr[1] = Integer.valueOf(packageInfoA != null ? packageInfoA.versionCode : 0);
        objArr[2] = xd0.a.b();
        objArr[3] = str3;
        objArr[4] = Integer.valueOf(i16);
        objArr[5] = str4;
        objArr[6] = Integer.valueOf(i17);
        objArr[7] = Integer.valueOf(i18);
        objArr[8] = Integer.valueOf(xd0.a.a(context2));
        String str7 = mVarI.field_packageName;
        if (str7 == null) {
            str7 = "";
        }
        objArr[9] = str7;
        String str8 = mVarI.field_signature;
        if (str8 == null) {
            str8 = "";
        }
        objArr[10] = str8;
        objArr[11] = Long.toString(j16);
        objArr[12] = "";
        objArr[13] = str5;
        objArr[14] = "";
        objArr[15] = Integer.valueOf(mVarI.k() ? 1 : 0);
        objArr[16] = str6;
        objArr[17] = "";
        objArr[18] = Integer.valueOf(i19);
        td0.b bVarA = td0.b.a(10531, objArr);
        m2.j("MicroMsg.reportMsgClick", bVarA.f363624b, null);
        k.a(bVarA);
    }

    @Override // td0.a
    public void e(GameWebPerformanceInfo gameWebPerformanceInfo) throws UnsupportedEncodingException {
        if (gameWebPerformanceInfo == null || x8.K0(gameWebPerformanceInfo.f64176d)) {
            m2.e("MicroMsg.GameReportImpl", "info is null", null);
        } else if (a3.q()) {
            f(gameWebPerformanceInfo);
        } else {
            d0.d(z9.f182649a, gameWebPerformanceInfo, b.class, null);
        }
    }
}
