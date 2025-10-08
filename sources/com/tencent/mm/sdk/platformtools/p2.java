package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import android.os.Process;
import java.util.Locale;

/* loaded from: classes11.dex */
public class p2 {

    /* renamed from: a, reason: collision with root package name */
    public long f182418a;

    public p2(int i16, int i17, String str, String str2, String str3, int i18, n2 n2Var) {
        this.f182418a = 0L;
        o2 o2Var = m2.f182329b;
        if (o2Var != null) {
            this.f182418a = o2Var.openLogInstance(i16, i17, str, str2, str3, i18);
        }
    }

    public void a(String str, String str2, Object... objArr) {
        if (m2.f182329b == null || b() > 4 || this.f182418a == 0) {
            return;
        }
        String str3 = (objArr == null || objArr.length == 0) ? str2 : String.format(Locale.CHINA, str2, objArr);
        if (str3 == null) {
            str3 = "";
        }
        m2.f182329b.logE(this.f182418a, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3);
    }

    public int b() {
        o2 o2Var = m2.f182329b;
        if (o2Var == null) {
            return 6;
        }
        long j16 = this.f182418a;
        if (j16 != 0) {
            return o2Var.getLogLevel(j16);
        }
        return 6;
    }

    public void c(String str, String str2, Object... objArr) {
        if (m2.f182329b == null || b() > 2 || this.f182418a == 0) {
            return;
        }
        String str3 = (objArr == null || objArr.length == 0) ? str2 : String.format(Locale.CHINA, str2, objArr);
        if (str3 == null) {
            str3 = "";
        }
        m2.f182329b.logI(this.f182418a, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3);
    }

    public void d(String str, String str2) {
        if (m2.f182329b == null || b() > 2) {
            return;
        }
        long j16 = this.f182418a;
        if (j16 != 0) {
            m2.f182329b.logI(j16, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str2 == null ? "" : str2);
        }
    }
}
