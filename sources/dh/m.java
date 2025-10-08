package dh;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m {

    /* renamed from: a */
    public static Integer f211403a;

    /* renamed from: b */
    public static final oh5.g f211404b = oh5.h.b(oh5.i.f319903d, l.f211397d);

    public static final boolean A(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService("power");
            if (systemService != null) {
                return ((PowerManager) systemService).isInteractive();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
        } catch (Exception unused) {
            return false;
        }
    }

    public static final Map B(Map map, Comparator comparator) {
        kotlin.jvm.internal.o.g(map, "map");
        ArrayList<Map.Entry> arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, comparator);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : arrayList) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    public static final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                String line = randomAccessFile.readLine();
                ai5.b.a(randomAccessFile, null);
                return line;
            } finally {
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.Utils", th6, "cat file fail", new Object[0]);
            return null;
        }
    }

    public static final g b(Context context, String from) {
        Boolean boolValueOf;
        int intExtra;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(from, "from");
        Intent intentK = k(context);
        boolean z16 = intentK != null && ((intExtra = intentK.getIntExtra("status", -1)) == 2 || intExtra == 5);
        boolean zX = x(context);
        Boolean boolValueOf2 = Boolean.valueOf(y(context));
        Intent intentK2 = k(context);
        int intExtra2 = intentK2 != null ? intentK2.getIntExtra("status", -1) : -1;
        int intExtra3 = intentK2 != null ? intentK2.getIntExtra("plugged", -1) : -1;
        if (intentK2 != null) {
            boolValueOf = Boolean.valueOf(intExtra3 == 0 && intExtra2 != 1);
        } else {
            boolValueOf = null;
        }
        Boolean bool = boolValueOf;
        vi.j.f("Matrix.battery.Utils", "#dumpDeviceChargeStates: " + from + ", deviceChargingV1=" + z16 + ", deviceChargingV2=" + zX + ", deviceChargingV3=" + boolValueOf2 + ", status=" + intExtra2 + ", plugged=" + intExtra3 + ", onBattery=" + bool, new Object[0]);
        return new g(Boolean.valueOf(z16), Boolean.valueOf(zX), boolValueOf2, intExtra2, intExtra3, bool);
    }

    public static String c(long j16, String pattern, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            pattern = TimeUtil.YYYY2MM2DD_HH1MM1SS;
        }
        kotlin.jvm.internal.o.g(pattern, "pattern");
        if (j16 > 0) {
            String str = new SimpleDateFormat(pattern, Locale.getDefault()).format(new Date(j16));
            kotlin.jvm.internal.o.f(str, "SimpleDateFormat(pattern\u2026.format(Date(timeStamps))");
            return str;
        }
        return j16 + "ms";
    }

    public static final int d(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        k kVar = (k) t();
        kVar.getClass();
        if (z16) {
            return 1;
        }
        h hVar = kVar.f211391c;
        if (hVar == null || hVar.a()) {
            Integer numValueOf = Integer.valueOf(e(context, false));
            kVar.f211391c = new h(numValueOf, 5000);
            return numValueOf.intValue();
        }
        h hVar2 = kVar.f211391c;
        kotlin.jvm.internal.o.d(hVar2);
        return ((Number) hVar2.f211366b).intValue();
    }

    public static final int e(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (z16) {
            return 1;
        }
        if (v(context)) {
            return 3;
        }
        return OverlayWindowLifecycleOwner.INSTANCE.hasOverlayWindow() ? 4 : 2;
    }

    public static final int f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        k kVar = (k) t();
        kVar.getClass();
        h hVar = kVar.f211394f;
        if (hVar == null || hVar.a()) {
            Integer numValueOf = Integer.valueOf(g(context));
            kVar.f211394f = new h(numValueOf, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            return numValueOf.intValue();
        }
        h hVar2 = kVar.f211394f;
        kotlin.jvm.internal.o.d(hVar2);
        return ((Number) hVar2.f211366b).intValue();
    }

    public static final int g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            if (kotlin.jvm.internal.o.b(n1.f211414f, HostConstants.FRAMEWORK_APPID) || kotlin.jvm.internal.o.b(n1.f211414f, "custom")) {
                n1 n1VarJ = n1.j(context);
                kotlin.jvm.internal.o.f(n1VarJ, "PowerProfile.init(context)");
                return (int) n1VarJ.a("battery.capacity");
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls = Class.forName("com.android.internal.os.PowerProfile");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(context);
            try {
                Method method = cls.getMethod("getAveragePower", String.class);
                kotlin.jvm.internal.o.f(method, "profileClass.getMethod(\"\u2026wer\", String::class.java)");
                Object objInvoke = method.invoke(objNewInstance, "battery.capacity");
                if (objInvoke != null) {
                    return (int) ((Double) objInvoke).doubleValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
            } catch (Throwable th6) {
                vi.j.f("Matrix.battery.Utils", "get PowerProfile failed: " + th6.getMessage(), new Object[0]);
                Method method2 = cls.getMethod("getBatteryCapacity", new Class[0]);
                kotlin.jvm.internal.o.f(method2, "profileClass.getMethod(\"getBatteryCapacity\")");
                Object objInvoke2 = method2.invoke(objNewInstance, new Object[0]);
                if (objInvoke2 != null) {
                    return ((Integer) objInvoke2).intValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } catch (Throwable unused2) {
            Object systemService = context.getSystemService("batterymanager");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
            }
            BatteryManager batteryManager = (BatteryManager) systemService;
            int intProperty = batteryManager.getIntProperty(1);
            int intProperty2 = batteryManager.getIntProperty(4);
            if (intProperty <= 0 || intProperty2 <= 0) {
                return -1;
            }
            return (int) (((intProperty / intProperty2) * 100) / 1000);
        }
    }

    public static final long h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("batterymanager");
        if (systemService != null) {
            return ((BatteryManager) systemService).getLongProperty(2);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
    }

    public static final int i(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        k kVar = (k) t();
        kVar.getClass();
        h hVar = kVar.f211393e;
        if (hVar == null || hVar.a()) {
            Integer numValueOf = Integer.valueOf(j(context));
            kVar.f211393e = new h(numValueOf, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            return numValueOf.intValue();
        }
        h hVar2 = kVar.f211393e;
        kotlin.jvm.internal.o.d(hVar2);
        return ((Number) hVar2.f211366b).intValue();
    }

    public static final int j(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intentK = k(context);
        if (intentK != null) {
            int intExtra = intentK.getIntExtra(oa.b.LEVEL, -1);
            int intExtra2 = intentK.getIntExtra("scale", -1);
            if (intExtra2 > 0) {
                return (intExtra * 100) / intExtra2;
            }
        }
        return -1;
    }

    public static final Intent k(Context context) {
        Intent intentRegisterReceiver;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = null;
        try {
            if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver != null) {
                    intent = intentRegisterReceiver;
                }
            } else {
                intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
                if (intentRegisterReceiver != null) {
                    intent = intentRegisterReceiver;
                }
            }
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.Utils", "get ACTION_BATTERY_CHANGED failed: " + e16.getMessage(), new Object[0]);
        }
        return intent;
    }

    public static final int l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        k kVar = (k) t();
        kVar.getClass();
        h hVar = kVar.f211390b;
        if (hVar == null || hVar.a()) {
            Integer numValueOf = Integer.valueOf(m(context));
            kVar.f211390b = new h(numValueOf, 5000);
            return numValueOf.intValue();
        }
        h hVar2 = kVar.f211390b;
        kotlin.jvm.internal.o.d(hVar2);
        return ((Number) hVar2.f211366b).intValue();
    }

    public static final int m(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Intent intentK = k(context);
            if (intentK != null) {
                return intentK.getIntExtra("temperature", 0);
            }
            return 0;
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.Utils", "get EXTRA_TEMPERATURE failed: " + e16.getMessage(), new Object[0]);
            return 0;
        }
    }

    public static final int n(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intentK = k(context);
        if (intentK != null) {
            int intExtra = intentK.getIntExtra("max_charging_current", -1);
            int intExtra2 = intentK.getIntExtra("max_charging_voltage", -1);
            if (intExtra > 0 && intExtra2 > 0) {
                return ((intExtra / 1000) * (intExtra2 / 1000)) / 1000000;
            }
        }
        return -1;
    }

    public static final int o() {
        int iAvailableProcessors;
        k kVar = (k) t();
        h hVar = kVar.f211395g;
        if (hVar != null && !hVar.a()) {
            h hVar2 = kVar.f211395g;
            kotlin.jvm.internal.o.d(hVar2);
            return ((Number) hVar2.f211366b).intValue();
        }
        try {
            iAvailableProcessors = new File("/sys/devices/system/cpu/").listFiles(j.f211378a).length;
        } catch (Exception unused) {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        }
        if (iAvailableProcessors <= 1) {
            return iAvailableProcessors;
        }
        Integer numValueOf = Integer.valueOf(iAvailableProcessors);
        kVar.f211395g = new h(numValueOf, 3600000);
        return numValueOf.intValue();
    }

    public static final int[] p() {
        int iO = o();
        int[] iArr = new int[iO];
        for (int i16 = 0; i16 < iO; i16++) {
            iArr[i16] = 0;
            String strA = a("/sys/devices/system/cpu/cpu" + i16 + "/cpufreq/scaling_cur_freq");
            if (!TextUtils.isEmpty(strA)) {
                try {
                    kotlin.jvm.internal.o.d(strA);
                    iArr[i16] = Integer.parseInt(strA) / 1000;
                } catch (Exception unused) {
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List q() {
        /*
            int r0 = o()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r0) goto L9b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r5 = "/cpufreq/scaling_available_frequencies"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = a(r4)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L97
            kotlin.jvm.internal.o.d(r4)
            wk5.t r5 = new wk5.t
            java.lang.String r6 = " "
            r5.<init>(r6)
            java.util.List r4 = r5.e(r4, r2)
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L68
            int r5 = r4.size()
            java.util.ListIterator r5 = r4.listIterator(r5)
        L46:
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L68
            java.lang.Object r6 = r5.previous()
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            r7 = 1
            if (r6 != 0) goto L5b
            r6 = r7
            goto L5c
        L5b:
            r6 = r2
        L5c:
            if (r6 != 0) goto L46
            int r5 = r5.nextIndex()
            int r5 = r5 + r7
            java.util.List r4 = ph5.n0.I0(r4, r5)
            goto L6a
        L68:
            ph5.p0 r4 = ph5.p0.f327427d
        L6a:
            java.lang.String[] r5 = new java.lang.String[r2]
            java.lang.Object[] r4 = r4.toArray(r5)
            if (r4 == 0) goto L8f
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r5 = r4.length
            int[] r5 = new int[r5]
            int r6 = r4.length
            r7 = r2
        L79:
            if (r7 >= r6) goto L8b
            r8 = r4[r7]     // Catch: java.lang.Exception -> L86
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Exception -> L86
            int r8 = r8 / 1000
            r5[r7] = r8     // Catch: java.lang.Exception -> L86
            goto L88
        L86:
            r5[r7] = r2
        L88:
            int r7 = r7 + 1
            goto L79
        L8b:
            r1.add(r5)
            goto L97
        L8f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<T>"
            r0.<init>(r1)
            throw r0
        L97:
            int r3 = r3 + 1
            goto Lb
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.m.q():java.util.List");
    }

    public static final int r(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        k kVar = (k) t();
        kVar.getClass();
        h hVar = kVar.f211392d;
        if (hVar == null || hVar.a()) {
            Integer numValueOf = Integer.valueOf(kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper()) ? y(context) : w(context) ? 1 : !A(context) ? 3 : e1.c(context) ? 4 : 2);
            kVar.f211392d = new h(numValueOf, 5000);
            return numValueOf.intValue();
        }
        h hVar2 = kVar.f211392d;
        kotlin.jvm.internal.o.d(hVar2);
        return ((Number) hVar2.f211366b).intValue();
    }

    public static final String s() {
        k kVar = (k) t();
        if (!TextUtils.isEmpty(kVar.f211389a)) {
            return kVar.f211389a;
        }
        String strB = vi.m.b(vi.m.a());
        kVar.f211389a = strB;
        return strB;
    }

    public static final i t() {
        return (i) f211404b.getValue();
    }

    public static final int u(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (Build.VERSION.SDK_INT < 29) {
            return -1;
        }
        try {
            Object systemService = context.getSystemService("power");
            if (systemService != null) {
                return ((PowerManager) systemService).getCurrentThermalStatus();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.Utils", "getCurrentThermalStatus failed: " + e16.getMessage(), new Object[0]);
            return -1;
        }
    }

    public static final boolean v(Context context) {
        Object systemService;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        } catch (Throwable unused) {
        }
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE);
        if (runningServices != null) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                if (!TextUtils.isEmpty(runningServiceInfo.process)) {
                    String str = runningServiceInfo.process;
                    kotlin.jvm.internal.o.f(str, "runningServiceInfo.process");
                    String packageName = context.getPackageName();
                    kotlin.jvm.internal.o.f(packageName, "context.packageName");
                    if (wk5.i0.w(str, packageName, false) && runningServiceInfo.foreground) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean w(Context context) {
        int intExtra;
        kotlin.jvm.internal.o.g(context, "context");
        Integer num = f211403a;
        if (num == null || num.intValue() != 1) {
            return (num != null && num.intValue() == 2) ? x(context) : y(context);
        }
        Intent intentK = k(context);
        return intentK != null && ((intExtra = intentK.getIntExtra("status", -1)) == 2 || intExtra == 5);
    }

    public static final boolean x(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = false;
        try {
            Intent intentK = k(context);
            if (intentK == null) {
                return false;
            }
            int intExtra = intentK.getIntExtra("status", -1);
            if (intentK.getIntExtra("plugged", -1) == 0 && intExtra != 1) {
                z16 = true;
            }
            return !z16;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final boolean y(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("batterymanager");
        if (systemService != null) {
            return ((BatteryManager) systemService).isCharging();
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
    }

    public static final boolean z(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService("power");
            if (systemService != null) {
                return ((PowerManager) systemService).isDeviceIdleMode();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
        } catch (Exception unused) {
            return false;
        }
    }
}
