package ky2;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a */
    public final String f294564a;

    /* renamed from: b */
    public final String f294565b;

    public i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("baseClientVersion is empty.");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("patchClientVersion is empty.");
        }
        this.f294564a = str;
        this.f294565b = str2;
    }

    public final String a(int i16) {
        return "mmkv_key_" + e(this.f294564a) + "_" + e(this.f294565b) + "_" + i16;
    }

    public final SharedPreferences b() {
        try {
            return r4.L("tinker_deploy_stats_ts");
        } catch (Throwable th6) {
            m2.n("MicroMsg.TinkerDeployStatistic", th6, "[-] Fail to init mmkv storage, fallback to system sp.", new Object[0]);
            return a3.f181960a.getSharedPreferences("tinker_deploy_stats_ts", 4);
        }
    }

    public final void c(int i16, long j16) {
        g0.INSTANCE.e(17676, String.valueOf(i16) + ',' + e(this.f294564a) + ',' + e(this.f294565b) + ',' + j16, true, true);
    }

    public void d(long j16) {
        SharedPreferences sharedPreferencesB = b();
        String strA = a(4);
        if (sharedPreferencesB.contains(strA)) {
            return;
        }
        c(4, j16);
        sharedPreferencesB.edit().putLong(strA, j16).commit();
    }

    public final int e(String str) {
        try {
            if (str.startsWith("0x")) {
                str = str.substring(2);
            } else if (str.endsWith("h") || str.endsWith("H")) {
                str = str.substring(0, str.length() - 1);
            }
            return Integer.parseInt(str, 16);
        } catch (Throwable unused) {
            m2.e("MicroMsg.TinkerDeployStatistic", "[-] Fail to parse hex string: %s", str);
            return 0;
        }
    }

    public final void f(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB.contains(str)) {
            return;
        }
        sharedPreferencesB.edit().putLong(str, System.currentTimeMillis()).commit();
    }
}
