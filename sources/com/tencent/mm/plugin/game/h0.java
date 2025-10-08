package com.tencent.mm.plugin.game;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppLiteUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigInteger;

@cv4.b
/* loaded from: classes7.dex */
public class h0 extends bv4.w implements vt2.b1 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f131044d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f131045e = false;

    public boolean Ba(Context context) {
        try {
            return com.tencent.mm.plugin.game.commlib.i.o();
        } catch (Exception unused) {
            return true;
        }
    }

    public void aa(Context context) {
        if (context != null) {
            context.getSharedPreferences("game_center_pref", 0).edit().putString("notified_game_for_yyb_download_key", "").commit();
            context.getSharedPreferences("game_center_pref", 0).edit().putInt("total_notify_times_for_yyb_download_key", 0).commit();
            context.getSharedPreferences("game_center_pref", 0).edit().putBoolean("delete_message_by_time_key", false).commit();
        }
    }

    public String da(Context context) {
        if (context instanceof LiteAppGameTabUI) {
            return ((LiteAppGameTabUI) context).f132565s;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        return context instanceof WxaLiteAppLiteUI ? aw2.f.f10095d : "";
    }

    public void fa(String str, String str2, int i16, String str3) {
        ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
        if (x8.K0(str) || x8.K0(str2)) {
            m2.e("MicroMsg.GameReportImpl", "null open or null username", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10738, str, str2, str, str3);
        }
    }

    public void ga(Context context, String str, int i16, int i17, int i18) {
        ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.GameReportImpl", "reportGameDetail fail, appId is null", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10700, str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        }
    }

    public void ma(Context context, String str, String str2, int i16, int i17, String str3, long j16, String str4, int i18) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG != null) {
            td0.a aVarA = td0.a.a();
            boolean zK = mVarG.k();
            ((com.tencent.mm.game.report.c) aVarA).getClass();
            if (x8.K0(str)) {
                m2.e("MicroMsg.GameReportImpl", "reportReadMsg fail, appId is null", null);
                return;
            }
            String string = new BigInteger("00FFFFFFFFFFFFFFFF", 16).and(BigInteger.valueOf(j16)).toString();
            m2.j("MicroMsg.reportReadMsg", "%s,%s,%s,%s,%s,%s,%s,%s,%d", str, string, str2, Integer.valueOf(i16), str3, Integer.valueOf(i17), Integer.valueOf(zK ? 1 : 0), str4, Integer.valueOf(i18));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10532, str, string, str2, Integer.valueOf(i16), str3, Integer.valueOf(i17), Integer.valueOf(zK ? 1 : 0), str4, Integer.valueOf(i18));
        }
    }

    public void sa(Context context, String str, String str2) {
        ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.GameReportImpl", "reportRegToWx fail, appId is null", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        PackageInfo packageInfoA = zc1.b.a(context, str2);
        g0Var.c(10534, str, Integer.valueOf(packageInfoA == null ? 0 : packageInfoA.versionCode), xd0.a.b(), Long.valueOf(System.currentTimeMillis() / 1000));
    }

    public void ya(Context context, String str, String str2, int i16, int i17, String str3, int i18) {
        ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
        if (x8.K0(str2)) {
            m2.e("MicroMsg.GameReportImpl", "rejectGameMsg fail, appId is null", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10546, str, str2, Integer.valueOf(i16), xd0.a.b(), Integer.valueOf(i17), str3, Integer.valueOf(i18));
        }
    }
}
