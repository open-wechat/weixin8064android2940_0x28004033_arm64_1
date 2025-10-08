package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class WorkSourceUtil {
    public static final String TAG = "WorkSourceUtil";
    private static final int zzaam = Process.myUid();
    private static final Method zzaan = zzdf();
    private static final Method zzaao = zzdg();
    private static final Method zzaap = zzdh();
    private static final Method zzaaq = zzdi();
    private static final Method zzaar = zzdj();
    private static final Method zzaas = zzdk();
    private static final Method zzaat = zzdl();

    private WorkSourceUtil() {
    }

    public static void add(WorkSource workSource, int i16, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = zzaao;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i16), str);
                return;
            } catch (Exception e16) {
                Log.wtf(TAG, "Unable to assign blame through WorkSource", e16);
                return;
            }
        }
        Method method2 = zzaan;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i16));
            } catch (Exception e17) {
                Log.wtf(TAG, "Unable to assign blame through WorkSource", e17);
            }
        }
    }

    public static WorkSource fromPackage(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfo = Wrappers.packageManager(context).getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    return fromUidAndPackage(applicationInfo.uid, str);
                }
                if (str.length() != 0) {
                    "Could not get applicationInfo from package: ".concat(str);
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                if (str.length() != 0) {
                    "Could not find package: ".concat(str);
                }
            }
        }
        return null;
    }

    public static WorkSource fromPackageAndModuleExperimentalPi(Context context, String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        WorkSource workSource = null;
        if (context != null && context.getPackageManager() != null && str2 != null && str != null) {
            int iZzc = zzc(context, str);
            if (iZzc < 0) {
                return null;
            }
            workSource = new WorkSource();
            Method method2 = zzaas;
            if (method2 == null || (method = zzaat) == null) {
                add(workSource, iZzc, str);
            } else {
                try {
                    Object objInvoke = method2.invoke(workSource, new Object[0]);
                    int i16 = zzaam;
                    if (iZzc != i16) {
                        method.invoke(objInvoke, Integer.valueOf(iZzc), str);
                    }
                    method.invoke(objInvoke, Integer.valueOf(i16), str2);
                } catch (Exception unused) {
                }
            }
        }
        return workSource;
    }

    public static WorkSource fromUidAndPackage(int i16, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WorkSource workSource = new WorkSource();
        add(workSource, i16, str);
        return workSource;
    }

    public static int get(WorkSource workSource, int i16) {
        Method method = zzaaq;
        if (method != null) {
            try {
                return ((Integer) method.invoke(workSource, Integer.valueOf(i16))).intValue();
            } catch (Exception e16) {
                Log.wtf(TAG, "Unable to assign blame through WorkSource", e16);
            }
        }
        return 0;
    }

    public static String getName(WorkSource workSource, int i16) {
        Method method = zzaar;
        if (method == null) {
            return null;
        }
        try {
            return (String) method.invoke(workSource, Integer.valueOf(i16));
        } catch (Exception e16) {
            Log.wtf(TAG, "Unable to assign blame through WorkSource", e16);
            return null;
        }
    }

    public static List<String> getNames(WorkSource workSource) {
        int size = workSource == null ? 0 : size(workSource);
        if (size == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < size; i16++) {
            String name = getName(workSource, i16);
            if (!Strings.isEmptyOrWhitespace(name)) {
                arrayList.add(name);
            }
        }
        return arrayList;
    }

    public static boolean hasWorkSourcePermission(Context context) {
        return (context == null || context.getPackageManager() == null || Wrappers.packageManager(context).checkPermission("android.permission.UPDATE_DEVICE_STATS", context.getPackageName()) != 0) ? false : true;
    }

    public static int size(WorkSource workSource) {
        Method method = zzaap;
        if (method != null) {
            try {
                return ((Integer) method.invoke(workSource, new Object[0])).intValue();
            } catch (Exception e16) {
                Log.wtf(TAG, "Unable to assign blame through WorkSource", e16);
            }
        }
        return 0;
    }

    private static int zzc(Context context, String str) {
        try {
            ApplicationInfo applicationInfo = Wrappers.packageManager(context).getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return applicationInfo.uid;
            }
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Could not get applicationInfo from package: ".concat(strValueOf);
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            String strValueOf2 = String.valueOf(str);
            if (strValueOf2.length() != 0) {
                "Could not find package: ".concat(strValueOf2);
            }
            return -1;
        }
    }

    private static Method zzdf() {
        try {
            return WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Method zzdg() {
        if (PlatformVersion.isAtLeastJellyBeanMR2()) {
            try {
                return WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static Method zzdh() {
        try {
            return WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Method zzdi() {
        try {
            return WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Method zzdj() {
        if (PlatformVersion.isAtLeastJellyBeanMR2()) {
            try {
                return WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static final Method zzdk() {
        if (PlatformVersion.isAtLeastP()) {
            try {
                return WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static final Method zzdl() {
        if (PlatformVersion.isAtLeastP()) {
            try {
                return Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
