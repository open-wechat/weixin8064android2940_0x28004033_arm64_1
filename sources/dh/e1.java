package dh;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;

/* loaded from: classes8.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f211339a;

    /* renamed from: b, reason: collision with root package name */
    public static d1 f211340b;

    /* renamed from: c, reason: collision with root package name */
    public static final e1 f211341c = new e1();

    public static final String a(Context context) {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        d1 d1VarB = f211341c.b(context);
        return (d1VarB == null || (str = d1VarB.f211333b) == null) ? "android.os.action.POWER_SAVE_MODE_CHANGED" : str;
    }

    public static final boolean c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        d1 d1VarB = f211341c.b(context);
        if (d1VarB != null) {
            return Settings.System.getInt(context.getContentResolver(), d1VarB.f211334c, Integer.MIN_VALUE) == d1VarB.f211335d;
        }
        Object systemService = context.getSystemService("power");
        if (!(systemService instanceof PowerManager)) {
            systemService = null;
        }
        PowerManager powerManager = (PowerManager) systemService;
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dh.d1 b(android.content.Context r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = dh.e1.f211339a     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L68
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = "manufacture"
            kotlin.jvm.internal.o.f(r0, r1)     // Catch: java.lang.Throwable -> L6c
            java.util.Locale r1 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = "Locale.getDefault()"
            kotlin.jvm.internal.o.f(r1, r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = r0.toUpperCase(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = "(this as java.lang.String).toUpperCase(locale)"
            kotlin.jvm.internal.o.f(r1, r2)     // Catch: java.lang.Throwable -> L6c
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L6c
            r3 = -1706170181(0xffffffff9a4de8bb, float:-4.2581005E-23)
            r4 = 1
            if (r2 == r3) goto L41
            r3 = 2141820391(0x7fa995e7, float:NaN)
            if (r2 == r3) goto L2e
            goto L53
        L2e:
            java.lang.String r2 = "HUAWEI"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L53
            dh.d1 r1 = new dh.d1     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = "huawei.intent.action.POWER_MODE_CHANGED_ACTION"
            java.lang.String r3 = "SmartModeStatus"
            r5 = 4
            r1.<init>(r0, r2, r3, r5)     // Catch: java.lang.Throwable -> L6c
            goto L54
        L41:
            java.lang.String r2 = "XIAOMI"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L53
            dh.d1 r1 = new dh.d1     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = "miui.intent.action.POWER_SAVE_MODE_CHANGED"
            java.lang.String r3 = "POWER_SAVE_MODE_OPEN"
            r1.<init>(r0, r2, r3, r4)     // Catch: java.lang.Throwable -> L6c
            goto L54
        L53:
            r1 = 0
        L54:
            if (r1 == 0) goto L66
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = r1.f211334c     // Catch: java.lang.Throwable -> L6c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.provider.Settings.System.getInt(r7, r0, r2)     // Catch: java.lang.Throwable -> L6c
            if (r7 == r2) goto L66
            dh.e1.f211340b = r1     // Catch: java.lang.Throwable -> L6c
        L66:
            dh.e1.f211339a = r4     // Catch: java.lang.Throwable -> L6c
        L68:
            monitor-exit(r6)
            dh.d1 r7 = dh.e1.f211340b
            return r7
        L6c:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.e1.b(android.content.Context):dh.d1");
    }
}
