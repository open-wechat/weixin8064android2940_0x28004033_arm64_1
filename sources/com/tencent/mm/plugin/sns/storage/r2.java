package com.tencent.mm.plugin.sns.storage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class r2 {
    public static String a(String str) {
        String strJ;
        SnsMethodCalculate.markStartTimeMs("getActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        String string = "";
        try {
            strJ = rg0.j1.b().j();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", th6.toString(), null);
        }
        if (x8.N0(str, strJ)) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "HalfScreenSubscribe, snsId or uin is empty", null);
            SnsMethodCalculate.markEndTimeMs("getActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        if (x8.K0(str)) {
            str = "";
        }
        sb6.append(str);
        if (x8.K0(strJ)) {
            strJ = "";
        }
        sb6.append(strJ);
        if (sb6.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "HalfScreenSubscribe, key is empty", null);
            SnsMethodCalculate.markEndTimeMs("getActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return "";
        }
        string = a3.f181960a.getSharedPreferences("SnsAdVoteSubscribe", 0).getString(sb6.toString(), "");
        SnsMethodCalculate.markEndTimeMs("getActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return string;
    }

    public static int b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdVoteIndex", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        int iC = c(str, str2, rg0.j1.b().j());
        SnsMethodCalculate.markEndTimeMs("getSnsAdVoteIndex", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return iC;
    }

    public static int c(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdVoteIndex", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        String strD = d(str, str2, str3);
        int iO = 0;
        if (!x8.K0(strD)) {
            String[] strArrSplit = strD.split("&");
            int i16 = 0;
            while (true) {
                if (i16 < strArrSplit.length) {
                    String str4 = strArrSplit[i16];
                    if (str4 != null && str4.contains("voteResultIndex=")) {
                        iO = x8.O(strArrSplit[i16].substring(16), 0);
                        break;
                    }
                    i16++;
                } else {
                    break;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsAdVoteIndex", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return iO;
    }

    public static String d(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        StringBuilder sb6 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        String string = sb6.length() > 0 ? a3.f181960a.getSharedPreferences("SnsAdVote", 0).getString(sb6.toString(), "") : "";
        SnsMethodCalculate.markEndTimeMs("getSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return string;
    }

    public static boolean e(String str) {
        SnsMethodCalculate.markStartTimeMs("isAd", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        boolean z16 = str != null && str.startsWith("ad_table_");
        SnsMethodCalculate.markEndTimeMs("isAd", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return z16;
    }

    public static boolean f(String str) {
        SnsMethodCalculate.markStartTimeMs("isInValid", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        boolean z16 = !h(str);
        SnsMethodCalculate.markEndTimeMs("isInValid", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return z16;
    }

    public static boolean g(String str) {
        SnsMethodCalculate.markStartTimeMs("isSns", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        boolean z16 = str != null && str.startsWith("sns_table_");
        SnsMethodCalculate.markEndTimeMs("isSns", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return z16;
    }

    public static boolean h(String str) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        if (str.startsWith("ad_table_")) {
            z16 = x8.E1(str.substring(9)) != 0;
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return z16;
        }
        z16 = x8.E1(str.substring(10)) != 0;
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return z16;
    }

    public static String i(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("packLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        String str2 = str + j16;
        SnsMethodCalculate.markEndTimeMs("packLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return str2;
    }

    public static String j(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("packSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        String str2 = str + j16;
        SnsMethodCalculate.markEndTimeMs("packSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return str2;
    }

    public static void k(String str, String str2) {
        String strJ;
        SnsMethodCalculate.markStartTimeMs("saveActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        try {
            strJ = rg0.j1.b().j();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", th6.toString(), null);
        }
        if (x8.N0(str, strJ)) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "HalfScreenSubscribe, snsId or uin is empty", null);
            SnsMethodCalculate.markEndTimeMs("saveActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (x8.K0(str)) {
            str = "";
        }
        sb6.append(str);
        if (x8.K0(strJ)) {
            strJ = "";
        }
        sb6.append(strJ);
        if (sb6.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "HalfScreenSubscribe, key is empty", null);
            SnsMethodCalculate.markEndTimeMs("saveActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return;
        }
        String string = sb6.toString();
        SharedPreferences.Editor editorEdit = a3.f181960a.getSharedPreferences("SnsAdVoteSubscribe", 0).edit();
        editorEdit.putString(string, str2);
        editorEdit.commit();
        com.tencent.mm.sdk.platformtools.m2.j("StorageHelper", "HalfScreenSubscribe, key = " + string + ", isSubscribe=" + str2, null);
        SnsMethodCalculate.markEndTimeMs("saveActionBtnTextRet", "com.tencent.mm.plugin.sns.storage.StorageHelper");
    }

    public static void l(String str, String str2, String str3, int i16, int i17, String str4) {
        SnsMethodCalculate.markStartTimeMs("saveSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "saveSnsAdVoteInfo, url is empty", null);
            SnsMethodCalculate.markEndTimeMs("saveSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        if (sb6.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "saveSnsAdVoteInfo, key is empty", null);
            SnsMethodCalculate.markEndTimeMs("saveSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return;
        }
        String string = sb6.toString();
        SharedPreferences.Editor editorEdit = a3.f181960a.getSharedPreferences("SnsAdVote", 0).edit();
        editorEdit.putString(string, "voteResultIndex=" + i16 + "&isUpdate=" + i17);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        sb7.append("_voteRet");
        editorEdit.putString(sb7.toString(), str4);
        editorEdit.commit();
        com.tencent.mm.sdk.platformtools.m2.j("StorageHelper", "saveSnsAdVoteInfo, voteIdx=" + i16 + ", isUpdate=" + i17 + ", content=" + str4, null);
        SnsMethodCalculate.markEndTimeMs("saveSnsAdVoteInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
    }

    public static int m(String str) {
        SnsMethodCalculate.markStartTimeMs("unPackLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("unPackLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return 0;
        }
        if (str.startsWith("ad_table_")) {
            int iD1 = x8.D1(str.substring(9), 0);
            SnsMethodCalculate.markEndTimeMs("unPackLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return iD1;
        }
        int iD12 = x8.D1(str.substring(10), 0);
        SnsMethodCalculate.markEndTimeMs("unPackLocalId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return iD12;
    }

    public static long n(String str) {
        SnsMethodCalculate.markStartTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return 0L;
        }
        if (str.startsWith("ad_table_")) {
            long jE1 = x8.E1(str.substring(9));
            SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return jE1;
        }
        if (str.startsWith("sns_table_")) {
            long jE12 = x8.E1(str.substring(10));
            SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
            return jE12;
        }
        long jE13 = x8.E1(str);
        SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        return jE13;
    }
}
