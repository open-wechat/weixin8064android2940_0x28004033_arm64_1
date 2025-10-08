package go3;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public abstract class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f255066a;

    /* renamed from: b, reason: collision with root package name */
    public static String f255067b;

    /* renamed from: c, reason: collision with root package name */
    public static r4 f255068c;

    static {
        try {
            boolean zA = rg0.j1.a();
            if (zA && f255068c == null) {
                r4 r4VarH = r4.H(nt0.w1.s() + "_scan_camera_error_mmkv");
                f255068c = r4VarH;
                f255066a = (r4VarH != null ? r4VarH.getLong("open_camera_error_time", 0L) : 0L) > 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraErrorHelper", "checkInitMMKV %s, mmkv: %s", Boolean.valueOf(zA), f255068c);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanCameraErrorHelper", e16, "checkInitMMKV exception", new Object[0]);
        }
    }

    public static final void a(u0 u0Var, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraErrorHelper", "reportCameraErrorAction action: " + u0Var + ", actionTimestamp: " + j16, null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        String str = f255067b;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(u0Var.f255051d);
        objArr[2] = Long.valueOf(j16);
        objArr[3] = Integer.valueOf(Build.VERSION.SDK_INT);
        objArr[4] = Integer.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion);
        g0Var.c(30467, objArr);
    }
}
