package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class a0 {

    /* renamed from: a */
    public static int f181946a;

    /* renamed from: b */
    public static int f181947b;

    /* renamed from: c */
    public static int f181948c;

    /* renamed from: d */
    public static int f181949d;

    /* renamed from: e */
    public static String f181950e = "" + Build.VERSION.SDK_INT;

    /* renamed from: f */
    public static int f181951f = 0;

    /* renamed from: g */
    public static String f181952g = "market://details?id=" + a3.f181961b;

    /* renamed from: h */
    public static boolean f181953h = false;

    /* renamed from: i */
    public static boolean f181954i = true;

    /* renamed from: j */
    public static boolean f181955j = false;

    /* renamed from: k */
    public static boolean f181956k = false;

    public static String a(Context context, int i16) {
        return b(context, i16, f181953h);
    }

    public static String b(Context context, int i16, boolean z16) {
        String str;
        if (!x8.K0(z.f182629n)) {
            return z.f182629n;
        }
        int i17 = (i16 >> 8) & 255;
        if (i17 == 0) {
            str = "" + ((i16 >> 24) & 15) + "." + ((i16 >> 16) & 255);
        } else {
            str = "" + ((i16 >> 24) & 15) + "." + ((i16 >> 16) & 255) + "." + i17;
        }
        int i18 = i16 & 268435455;
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
                if (packageInfo != null) {
                    i18 = packageInfo.versionCode;
                    str = packageInfo.versionName;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.SDK.ChannelUtil", e16, "", new Object[0]);
            }
        }
        if (z16) {
            return str + "_" + i18;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit == null || strArrSplit.length < 4) {
            return str;
        }
        String str2 = strArrSplit[0] + "." + strArrSplit[1];
        if (strArrSplit[2].trim().equals("0")) {
            return str2;
        }
        return str2 + "." + strArrSplit[2];
    }

    public static boolean c() {
        String str = d9.f182035a;
        if (!ga5.a.f236988a.a()) {
            return true;
        }
        int iIntValue = Integer.decode(z.f182622g).intValue() & 255;
        return iIntValue >= 64 && iIntValue <= 79;
    }

    public static int d(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e16) {
            m2.s("MicroMsg.SDK.ChannelUtil", e16.getMessage(), null);
            return 0;
        }
    }

    public static void e(Context context) throws NumberFormatException {
        try {
            int i16 = z.f182634s;
            if (i16 != -1) {
                f181947b = i16;
                m2.j("MicroMsg.SDK.ChannelUtil", "setup channel id from BuildConfig, id = " + f181947b, null);
                return;
            }
            int i17 = Integer.parseInt((String) ((HashMap) b2.a(x8.d(context.getAssets().open("channel.ini")))).get("CHANNEL"));
            f181947b = i17;
            if (i17 == 1) {
                f181946a = 1;
            }
            MMCrashReportContents.f50609m.e(String.valueOf(f181947b));
            MMBugReportContents.f50579h.f50730s.e(String.valueOf(f181947b));
        } catch (Exception e16) {
            m2.e("MicroMsg.SDK.ChannelUtil", "setup channel id from channel.ini failed", null);
            m2.n("MicroMsg.SDK.ChannelUtil", e16, "", new Object[0]);
        }
    }
}
