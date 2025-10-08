package com.tencent.mm.booter;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public abstract class p2 {

    /* renamed from: a, reason: collision with root package name */
    public static long f60641a;

    public static void a(String str) {
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(str, 0);
        r4 r4VarM = r4.M(str);
        r4.U(sharedPreferences, r4VarM);
        String[] strArrSplit = r4VarM.getString("startup_info", "").split("=");
        if (strArrSplit == null || strArrSplit.length <= 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessReport", "nothing to reprot", null);
            return;
        }
        for (int i16 = 0; i16 < strArrSplit.length - 1; i16++) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessReport", "reprot %s: %s", str, strArrSplit[i16]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10667, strArrSplit[i16]);
        }
        r4VarM.putString("startup_info", strArrSplit[strArrSplit.length - 1]);
    }

    public static String b(String[] strArr) {
        String str = "";
        boolean z16 = true;
        for (String str2 : strArr) {
            if (z16) {
                z16 = false;
            } else {
                str = str + "=";
            }
            str = str + str2;
        }
        return str;
    }

    public static void c() {
        d("mm_proc_startup");
        d("push_proc_startup");
    }

    public static void d(String str) {
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(str, 0);
        r4 r4VarM = r4.M(str);
        r4.U(sharedPreferences, r4VarM);
        String[] strArrSplit = r4VarM.getString("startup_info", "").split("=");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return;
        }
        o2 o2Var = new o2();
        if (o2Var.a(strArrSplit[strArrSplit.length - 1])) {
            o2Var.f60632b = 2;
            strArrSplit[strArrSplit.length - 1] = o2Var.toString();
        }
        r4VarM.putString("startup_info", b(strArrSplit)).commit();
    }
}
