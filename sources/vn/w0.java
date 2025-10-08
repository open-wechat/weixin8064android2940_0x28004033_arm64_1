package vn;

import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.app.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class w0 {

    /* renamed from: a */
    public static boolean f384951a;

    /* renamed from: b */
    public static final r0 f384952b = new h0(new g0("a", 5));

    /* renamed from: c */
    public static final r0 f384953c = new i0(new u0("c", 5));

    /* renamed from: d */
    public static final r0 f384954d = new j0(new u0("d", 5));

    /* renamed from: e */
    public static final r0 f384955e = new k0(new u0("e", 5));

    /* renamed from: f */
    public static final r0 f384956f = new m0(new l0("f", 5));

    /* renamed from: g */
    public static final r0 f384957g = new n0(new u0("g", 5));

    /* renamed from: h */
    public static final r0 f384958h = new o0(new u0("h", 5));

    /* renamed from: i */
    public static final r0 f384959i = new x(new u0("i", 5));

    /* renamed from: j */
    public static final r0 f384960j = new z(new y("j", 5));

    /* renamed from: k */
    public static final r0 f384961k = new b0(new a0("k", 5));

    /* renamed from: l */
    public static final r0 f384962l = new c0(new u0("MODEL", 5));

    /* renamed from: m */
    public static final r0 f384963m = new e0(new d0("DEVICE_ID", 5));

    /* renamed from: n */
    public static final r0 f384964n = new f0(new u0("FIRST_INSTALL_TIMEl", 5));

    /* renamed from: o */
    public static final File f384965o;

    /* renamed from: p */
    public static final Boolean[] f384966p;

    /* renamed from: q */
    public static boolean f384967q;

    /* renamed from: r */
    public static String f384968r;

    /* renamed from: s */
    public static String f384969s;

    /* renamed from: t */
    public static String f384970t;

    /* renamed from: u */
    public static String f384971u;

    /* renamed from: v */
    public static final v0 f384972v;

    /* renamed from: w */
    public static volatile boolean f384973w;

    /* renamed from: x */
    public static volatile boolean f384974x;

    /* renamed from: y */
    public static final Boolean[] f384975y;

    static {
        new File(vj0.b.e(), new StringBuilder("midcdnu.").reverse().toString());
        f384965o = new File(vj0.b.e(), new StringBuilder("midcdnd.").reverse().toString());
        f384966p = new Boolean[]{null};
        f384967q = false;
        f384968r = null;
        f384969s = null;
        f384970t = null;
        f384971u = null;
        f384972v = new v0("ddc_spin_" + Process.myUid());
        f384973w = false;
        f384974x = false;
        f384975y = new Boolean[]{null};
    }

    public static boolean a() {
        return Settings.Global.getInt(a3.f181960a.getContentResolver(), "adb_enabled", 0) == 1;
    }

    public static boolean b() {
        return Settings.Secure.getInt(a3.f181960a.getContentResolver(), "development_settings_enabled", 0) == 1;
    }

    public static String c() {
        boolean z16 = f384951a;
        r0 r0Var = f384957g;
        if (!z16) {
            v0 v0Var = r0Var.f384907b;
            try {
                v0Var.a();
                if (!(!TextUtils.isEmpty(r0Var.f384906a.a(null)))) {
                    return "";
                }
            } finally {
                v0Var.c();
            }
        }
        String strA = r0Var.a();
        boolean z17 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static String d() {
        try {
            return Long.toString(a3.f181960a.getPackageManager().getPackageInfo(a3.f181961b, 0).firstInstallTime);
        } catch (Exception unused) {
            return Platform.UNKNOWN;
        }
    }

    public static Map e() {
        BufferedReader bufferedReader;
        Throwable th6;
        HashMap map = new HashMap();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/cpuinfo"), rv.f32703b));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!line.trim().isEmpty()) {
                        String[] strArrSplit = line.split(":");
                        if (strArrSplit.length > 1) {
                            map.put(strArrSplit[0].trim().toLowerCase(), strArrSplit[1].trim());
                        }
                    }
                } catch (Throwable th7) {
                    th6 = th7;
                    try {
                        m2.n("MicroMsg.DeviceInfo", th6, "getCPUInfoMap() failed.", new Object[0]);
                        map.clear();
                        return map;
                    } finally {
                        x8.v1(bufferedReader);
                    }
                }
            }
        } catch (Throwable th8) {
            bufferedReader = null;
            th6 = th8;
        }
        return map;
    }

    public static String[] f() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/cpuinfo"), rv.f32703b));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            StringBuilder sb6 = new StringBuilder();
            String[] strArrSplit = bufferedReader.readLine().split("\\s+");
            for (int i16 = 2; i16 < strArrSplit.length; i16++) {
                sb6.append(strArrSplit[i16]);
                sb6.append(' ');
            }
            String[] strArr = {sb6.toString(), bufferedReader.readLine().split("\\s+")[2]};
            x8.v1(bufferedReader);
            return strArr;
        } catch (Throwable th7) {
            th = th7;
            bufferedReader2 = bufferedReader;
            try {
                m2.n("MicroMsg.DeviceInfo", th, "getFirstCPUCoreDescs() failed.", new Object[0]);
                return new String[]{"", "0"};
            } finally {
                x8.v1(bufferedReader2);
            }
        }
    }

    public static String g(boolean z16) {
        String strA = f384952b.a();
        return !x8.K0(strA) ? strA : z16 ? "1234567890ABCDEF" : "";
    }

    public static String h() {
        TelephonyManager telephonyManager = (TelephonyManager) a3.f181960a.getSystemService("phone");
        try {
            boolean z16 = x8.f182599a;
            String str = (String) ie0.a.j(telephonyManager, "com/tencent/mm/compatible/deviceinfo/DeviceInfo", "getIMSI", "()Ljava/lang/String;", "android/telephony/TelephonyManager", "getSubscriberId", "()Ljava/lang/String;");
            return str == null ? "" : str;
        } catch (Throwable th6) {
            m2.n("MicroMsg.DeviceInfo", th6, "getIMSI", new Object[0]);
            return "";
        }
    }

    public static String i() {
        String strA = f384954d.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static String j() {
        return k();
    }

    public static String k() {
        String strA = f384958h.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static String l() {
        return "android-" + m() + "-" + Build.VERSION.SDK_INT;
    }

    public static String m() {
        String strA = f384962l.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static String n() {
        String strA = f384961k.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static String o() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a3.f181960a.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String simCountryIso = telephonyManager.getSimCountryIso();
            boolean z16 = x8.f182599a;
            return simCountryIso == null ? "" : simCountryIso;
        } catch (Throwable th6) {
            m2.n("MicroMsg.DeviceInfo", th6, "getSimCountryIso", new Object[0]);
            return "";
        }
    }

    public static String p() {
        String strA = f384960j.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public static boolean q() {
        boolean zBooleanValue;
        Boolean[] boolArr = f384975y;
        Boolean bool = boolArr[0];
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (boolArr) {
            Boolean boolValueOf = boolArr[0];
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Process.is64Bit());
                boolArr[0] = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    public static void r(t0 t0Var) {
        if (!u()) {
            b5.e("MicroMsg.DeviceInfo", "[+] new impl of device change detection is not enabled.", new Object[0]);
            return;
        }
        if (!f384973w) {
            v0 v0Var = f384972v;
            synchronized (v0Var) {
                if (!f384973w) {
                    try {
                        v0Var.a();
                        t(t0Var);
                        f384973w = true;
                        v0Var.c();
                        return;
                    } catch (Throwable th6) {
                        f384972v.c();
                        throw th6;
                    }
                }
            }
        }
        b5.f("MicroMsg.DeviceInfo", "[!] refreshWhenDeviceChanged called, skip this time.", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.w0.s():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void t(vn.t0 r15) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.w0.t(vn.t0):void");
    }

    public static boolean u() {
        Boolean[] boolArr = f384966p;
        synchronized (boolArr) {
            Boolean bool = boolArr[0];
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean zExists = true;
            try {
                zExists = true ^ f384965o.exists();
            } catch (Throwable unused) {
            }
            Boolean[] boolArr2 = f384966p;
            Boolean boolValueOf = Boolean.valueOf(zExists);
            boolArr2[0] = boolValueOf;
            return boolValueOf.booleanValue();
        }
    }
}
