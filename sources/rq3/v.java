package rq3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static int f348647a;

    /* renamed from: b, reason: collision with root package name */
    public static int f348648b;

    /* renamed from: c, reason: collision with root package name */
    public static int f348649c;

    /* renamed from: d, reason: collision with root package name */
    public static int f348650d;

    public static void a(Context context, String str) {
        String str2;
        String str3;
        SnsMethodCalculate.markStartTimeMs("handleCmd", "com.tencent.mm.plugin.sns.ad.SnsAdTestConfig");
        m2.j("SnsAdTestConfig", "handleCmd, msg=" + str, null);
        try {
            String[] strArrSplit = str.split(" ");
            str2 = "";
            if (strArrSplit != null) {
                String strTrim = strArrSplit.length >= 2 ? strArrSplit[1].trim() : "";
                str3 = strArrSplit.length >= 3 ? strArrSplit[2] : "";
                str2 = strTrim;
            } else {
                str3 = "";
            }
        } catch (Throwable th6) {
            m2.e("SnsAdTestConfig", "handleCmd, exp=" + th6.toString(), null);
        }
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("handleCmd", "com.tencent.mm.plugin.sns.ad.SnsAdTestConfig");
        } else {
            b(context, str2, str3);
            SnsMethodCalculate.markEndTimeMs("handleCmd", "com.tencent.mm.plugin.sns.ad.SnsAdTestConfig");
        }
    }

    public static void b(Context context, String str, String str2) {
        String[] strArrSplit;
        SnsMethodCalculate.markStartTimeMs("handleSubCmd", "com.tencent.mm.plugin.sns.ad.SnsAdTestConfig");
        m2.j("SnsAdTestConfig", "handleSubCmd, subCmd=" + str + ", value=" + str2, null);
        if ("fullcard_online".equals(str)) {
            int iD1 = x8.D1(str2, 0);
            if (iD1 == 0 || iD1 == 1 || iD1 == 2) {
                f348647a = iD1;
            }
            int i16 = f348647a;
            if (i16 == 0) {
                co.a.makeText(context, "default cfg", 1).show();
            } else if (i16 == 1) {
                co.a.makeText(context, "force offline", 1).show();
            } else if (i16 == 2) {
                co.a.makeText(context, "force online", 1).show();
            }
        } else if ("fullcard_new_item".equals(str)) {
            int iD12 = x8.D1(str2, 0);
            if (iD12 == 0 || iD12 == 1 || iD12 == 2) {
                f348648b = iD12;
            }
            int i17 = f348648b;
            if (i17 == 0) {
                co.a.makeText(context, "default cfg", 1).show();
            } else if (i17 == 1) {
                co.a.makeText(context, "force old item", 1).show();
            } else if (i17 == 2) {
                co.a.makeText(context, "force new item", 1).show();
            }
        } else if ("useTp".equals(str)) {
            int iD13 = x8.D1(str2, 0);
            if (iD13 == 0 || iD13 == 1 || iD13 == 2) {
                f348649c = iD13;
            }
            int i18 = f348649c;
            if (i18 == 0) {
                co.a.makeText(context, "default cfg", 1).show();
            } else if (i18 == 1) {
                co.a.makeText(context, "force not thumbPlayer", 1).show();
            } else if (i18 == 2) {
                co.a.makeText(context, "force thumbPlayer", 1).show();
            }
        } else if ("notCheckAtBtn".equals(str)) {
            int iD14 = x8.D1(str2, 0);
            if (iD14 == 0 || iD14 == 1) {
                f348650d = iD14;
            }
            int i19 = f348650d;
            if (i19 == 0) {
                co.a.makeText(context, "should check at btn", 1).show();
            } else if (i19 == 1) {
                co.a.makeText(context, "not check at btn", 1).show();
            }
        } else if ("cleanad".equals(str)) {
            nr3.h.a();
        } else if ("addtestad".equals(str)) {
            SnsMethodCalculate.markStartTimeMs("setShouldTestAddAd", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            SnsMethodCalculate.markEndTimeMs("setShouldTestAddAd", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            if (!x8.K0(str2) && (strArrSplit = str2.split(",")) != null && strArrSplit.length > 2) {
                int iD15 = x8.D1(strArrSplit[0], 0);
                SnsMethodCalculate.markStartTimeMs("setLIMIT_DAYS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                nr3.h.f313654b = iD15;
                SnsMethodCalculate.markEndTimeMs("setLIMIT_DAYS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                int iD16 = x8.D1(strArrSplit[1], 0);
                SnsMethodCalculate.markStartTimeMs("setLIMIT_AD_IN", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                nr3.h.f313655c = iD16;
                SnsMethodCalculate.markEndTimeMs("setLIMIT_AD_IN", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                x8.D1(strArrSplit[2], 0);
                SnsMethodCalculate.markStartTimeMs("setTEST_AD_ADD_COUNT", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                SnsMethodCalculate.markEndTimeMs("setTEST_AD_ADD_COUNT", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                SnsMethodCalculate.markStartTimeMs("getLIMIT_DAYS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                SnsMethodCalculate.markEndTimeMs("getLIMIT_DAYS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                SnsMethodCalculate.markStartTimeMs("setCHECK_TIME_BEFORE_SECONDS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
                SnsMethodCalculate.markEndTimeMs("setCHECK_TIME_BEFORE_SECONDS", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            }
        } else if ("localwspkg".equalsIgnoreCase(str)) {
            boolean zEqualsIgnoreCase = "c".equalsIgnoreCase(str2);
            Map map = it3.p.f272407a;
            SnsMethodCalculate.markStartTimeMs("debugFlagFile", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
            try {
                Map map2 = it3.p.f272407a;
                SnsMethodCalculate.markStartTimeMs("getDebuggable", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
                boolean zBooleanValue = ((Boolean) ((oh5.n) it3.p.f272409c).getValue()).booleanValue();
                SnsMethodCalculate.markEndTimeMs("getDebuggable", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
                if (zBooleanValue) {
                    if (zEqualsIgnoreCase) {
                        w6.e(vj0.b.I() + ".localwspkg");
                    } else {
                        w6.h(vj0.b.I() + ".localwspkg");
                    }
                }
            } catch (Exception unused) {
            }
            SnsMethodCalculate.markEndTimeMs("debugFlagFile", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
            if ("c".equalsIgnoreCase(str2)) {
                co.a.makeText(context, "\u7528\u672c\u5730\u7684wspkg", 1).show();
            } else {
                co.a.makeText(context, "\u7528boots\u7684wspkg", 1).show();
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleSubCmd", "com.tencent.mm.plugin.sns.ad.SnsAdTestConfig");
    }
}
