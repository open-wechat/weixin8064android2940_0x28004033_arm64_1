package com.tencent.map.tools;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.tencent.mapsdk.internal.tb;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes11.dex */
public class Util {
    private static final boolean DEBUG = false;
    private static final int DEFAUlT_GlEsVersion = 65537;
    private static final String DUID_FILE_NAME = "txlbs_duid";
    private static final String DUID_KEY = "txlbs_key_duid";
    public static final String META_NAME_API_KEY = "TencentMapSDK";
    public static final int SMALL_SCREEN_THRESHOLD = 400;
    private static final String SUID_FILE_NAME = "txlbs_suid";
    private static final String SUID_KEY = "txlbs_key_suid";
    private static final String TAG = "Util";

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String filterBuilder(String... strArr) {
        if (strArr == null) {
            return "";
        }
        String str = "category=";
        for (int i16 = 0; i16 < strArr.length; i16++) {
            str = i16 == 0 ? str + strArr[i16] : str + "," + strArr[i16];
        }
        return str;
    }

    public static Class findClass(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Field findField(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            if (cls.getSuperclass() != Object.class) {
                return findField(cls.getSuperclass(), str);
            }
            return null;
        }
    }

    public static Method findMethod(Class cls, String str, Class[] clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            if (cls.getSuperclass() != Object.class) {
                return findMethod(cls.getSuperclass(), str, clsArr);
            }
            return null;
        }
    }

    public static <T> void foreach(Iterable<T> iterable, Callback<T> callback) {
        if (iterable == null || callback == null) {
            return;
        }
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            callback.callback(it.next());
        }
    }

    public static String getAppName(Context context) throws PackageManager.NameNotFoundException {
        String rawAppName = getRawAppName(context);
        try {
            return URLEncoder.encode(rawAppName, ProtocolPackage.ServerEncoding);
        } catch (Exception unused) {
            return rawAppName;
        }
    }

    public static String getAppVersion(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName + packageInfo.versionCode;
        } catch (Exception unused) {
            return "";
        }
    }

    public static float getDensity(Context context) {
        if (context == null) {
            return 1.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static String getDuid(Context context) {
        return context == null ? "" : getDuidFromSharePrerences(context);
    }

    private static String getDuidFromSharePrerences(Context context) {
        String sharePreference = getSharePreference(context, DUID_FILE_NAME, DUID_KEY);
        if (!TextUtils.isEmpty(sharePreference)) {
            return sharePreference;
        }
        String strA = tb.a(context);
        saveSharePreference(context, DUID_FILE_NAME, DUID_KEY, strA);
        return strA;
    }

    public static Object getField(Object obj, String str) throws SecurityException {
        if (obj == null) {
            return null;
        }
        try {
            Class<?> cls = obj.getClass();
            if (obj instanceof Class) {
                cls = (Class) obj;
            }
            Field fieldFindField = findField(cls, str);
            if (fieldFindField != null) {
                fieldFindField.setAccessible(true);
                return fieldFindField.get(obj);
            }
        } catch (IllegalAccessException unused) {
        }
        return null;
    }

    public static String getMD5String(String str) {
        return TextUtils.isEmpty(str) ? "" : getMD5String(str.getBytes());
    }

    public static String getMetaKey(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (context == null) {
            return "";
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? "" : bundle.getString(str);
    }

    public static int getOpenglesVersion(Context context) {
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo();
        return deviceConfigurationInfo != null ? deviceConfigurationInfo.reqGlEsVersion : DEFAUlT_GlEsVersion;
    }

    public static String getProcessName(int i16) throws IOException {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i16 + "/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
    }

    public static String getRawAppName(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (applicationInfo != null ? applicationInfo.loadLabel(packageManager) : "can't find app name").toString();
    }

    public static String getResolution(Context context) {
        if (context == null) {
            return "";
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getSharePreference(Context context, String str, String str2) {
        return context == null ? "" : context.getSharedPreferences(str, 0).getString(str2, "");
    }

    public static String getSuid(Context context) {
        return context == null ? "" : getSuidFromSharePrerences(context);
    }

    private static String getSuidFromSharePrerences(Context context) {
        String sharePreference = getSharePreference(context, SUID_FILE_NAME, SUID_KEY);
        if (!TextUtils.isEmpty(sharePreference)) {
            return sharePreference;
        }
        String uuid = getUUID();
        saveSharePreference(context, SUID_FILE_NAME, SUID_KEY, uuid);
        return uuid;
    }

    public static String getUUID() {
        try {
            return UUID.randomUUID().toString();
        } catch (Exception unused) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.currentTimeMillis());
            return sb6.toString();
        }
    }

    public static int getWindowHeight(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getWindowWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int hash(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static Object invokeMethod(Object obj, String str, Object... objArr) throws SecurityException {
        if (obj == null) {
            return null;
        }
        int length = objArr.length;
        Class[] clsArr = new Class[length];
        for (int i16 = 0; i16 < length; i16++) {
            clsArr[i16] = objArr[i16].getClass();
        }
        try {
            Method methodFindMethod = findMethod(obj.getClass(), str, clsArr);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                return methodFindMethod.invoke(obj, objArr);
            }
        } catch (IllegalAccessException unused) {
        } catch (InvocationTargetException e16) {
            throw new RuntimeException(e16.getTargetException());
        }
        return null;
    }

    public static Object invokeStaticMethod(Class cls, String str, Class[] clsArr, Object[] objArr) throws SecurityException {
        if (cls == null) {
            return null;
        }
        try {
            Method methodFindMethod = findMethod(cls, str, clsArr);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                return methodFindMethod.invoke(cls, objArr);
            }
        } catch (IllegalAccessException unused) {
        } catch (InvocationTargetException e16) {
            throw new RuntimeException(e16.getTargetException());
        }
        return null;
    }

    private static boolean isMatchClassTypes(Class<?>[] clsArr, Object[] objArr) {
        if (clsArr.length != objArr.length) {
            return false;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < clsArr.length; i17++) {
            if (clsArr[i17] == objArr[i17].getClass() || clsArr[i17].isAssignableFrom(objArr[i17].getClass())) {
                i16++;
            }
        }
        return i16 == clsArr.length;
    }

    public static <T> List<T> listWhere(Iterable<T> iterable, Condition<T> condition) {
        List<T> listEmptyList = Collections.emptyList();
        if (iterable != null && condition != null) {
            for (T t16 : iterable) {
                if (condition.callback((Condition<T>) t16).booleanValue()) {
                    listEmptyList.add(t16);
                }
            }
        }
        return listEmptyList;
    }

    public static <T> T newInstance(Class<T> cls, Object... objArr) throws SecurityException {
        if (cls != null && !cls.isEnum() && !cls.isInterface() && !cls.isAnnotation() && !cls.isArray()) {
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            for (int i16 = 0; i16 < declaredConstructors.length; i16++) {
                if (isMatchClassTypes(declaredConstructors[i16].getParameterTypes(), objArr)) {
                    try {
                        declaredConstructors[i16].setAccessible(true);
                        return (T) declaredConstructors[i16].newInstance(objArr);
                    } catch (IllegalAccessException | InstantiationException unused) {
                        continue;
                    } catch (InvocationTargetException e16) {
                        throw new RuntimeException(e16.getTargetException());
                    }
                }
            }
            try {
                return cls.newInstance();
            } catch (IllegalAccessException unused2) {
            } catch (InstantiationException e17) {
                throw new RuntimeException(e17);
            }
        }
        return null;
    }

    public static void saveSharePreference(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }

    public static void setField(Object obj, String str, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        try {
            Field fieldFindField = findField(obj.getClass(), str);
            if (fieldFindField != null) {
                fieldFindField.setAccessible(true);
                fieldFindField.set(obj, obj2);
            }
        } catch (IllegalAccessException unused) {
        }
    }

    public static <T> T singleWhere(Iterable<T> iterable, Condition<T> condition) {
        if (iterable != null && condition != null) {
            for (T t16 : iterable) {
                if (condition.callback((Condition<T>) t16).booleanValue()) {
                    return t16;
                }
            }
        }
        return null;
    }

    public static <T> boolean where(Iterable<T> iterable, ReturnCallback<Boolean, T> returnCallback) {
        if (iterable != null && returnCallback != null) {
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                if (returnCallback.callback(it.next()).booleanValue()) {
                    return true;
                }
            }
            returnCallback.callback(null);
        }
        return false;
    }

    public static <T> Class<? extends T> findClass(String str, Class<T> cls, ClassLoader classLoader) {
        try {
            Class<? extends T> cls2 = (Class<? extends T>) Class.forName(str, false, classLoader);
            if (cls.isAssignableFrom(cls2)) {
                return cls2;
            }
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static <T> void foreach(T[] tArr, Callback<T> callback) {
        if (tArr == null || callback == null) {
            return;
        }
        for (T t16 : tArr) {
            callback.callback(t16);
        }
    }

    public static String getMD5String(byte[] bArr) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[32];
            int i16 = 0;
            for (int i17 = 0; i17 < 16; i17++) {
                byte b16 = bArrDigest[i17];
                int i18 = i16 + 1;
                cArr2[i16] = cArr[(b16 >>> 4) & 15];
                i16 = i18 + 1;
                cArr2[i18] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> boolean where(T[] tArr, ReturnCallback<Boolean, T> returnCallback) {
        if (tArr != null && returnCallback != null) {
            for (T t16 : tArr) {
                if (returnCallback.callback(t16).booleanValue()) {
                    return true;
                }
            }
            returnCallback.callback(null);
        }
        return false;
    }

    public static Object invokeMethod(Object obj, String str, Class[] clsArr, Object[] objArr) throws SecurityException {
        if (obj == null) {
            return null;
        }
        try {
            Method methodFindMethod = findMethod(obj.getClass(), str, clsArr);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                return methodFindMethod.invoke(obj, objArr);
            }
        } catch (IllegalAccessException unused) {
        } catch (InvocationTargetException e16) {
            throw new RuntimeException(e16.getTargetException());
        }
        return null;
    }
}
