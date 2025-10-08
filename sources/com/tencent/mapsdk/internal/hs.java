package com.tencent.mapsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.tencent.map.tools.Util;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;

/* loaded from: classes11.dex */
public final class hs {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31279a = 400;

    /* renamed from: b, reason: collision with root package name */
    public static final String f31280b = "TencentMapSDK";

    /* renamed from: c, reason: collision with root package name */
    private static final int f31281c = 65537;

    /* renamed from: d, reason: collision with root package name */
    private static String f31282d = null;

    /* renamed from: e, reason: collision with root package name */
    private static String f31283e = null;

    /* renamed from: f, reason: collision with root package name */
    private static String f31284f = null;

    /* renamed from: g, reason: collision with root package name */
    private static String f31285g = "";

    /* renamed from: h, reason: collision with root package name */
    private static final String f31286h = "device_id";

    public static float a(Context context) {
        if (context == null) {
            return 1.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int c(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int[] d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return new int[]{point.x, point.y};
    }

    public static String e(Context context) throws PackageManager.NameNotFoundException {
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

    public static String f(Context context) {
        return Util.getMD5String(Util.getSuid(context));
    }

    public static String g(Context context) {
        return !TextUtils.isEmpty(f31285g) ? f31285g : Util.getMD5String(Util.getDuid(context));
    }

    public static String h(Context context) throws PackageManager.NameNotFoundException {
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
        try {
            return URLEncoder.encode((applicationInfo != null ? applicationInfo.loadLabel(packageManager) : "can't find app name").toString(), ProtocolPackage.ServerEncoding);
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String i(Context context) {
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

    private static int j(Context context) {
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo();
        return deviceConfigurationInfo != null ? deviceConfigurationInfo.reqGlEsVersion : f31281c;
    }

    public static String a(Context context, String str) {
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

    public static String b() {
        if (f31282d == null) {
            f31282d = "undefined";
        }
        return f31282d;
    }

    public static String c() {
        if (f31283e == null) {
            f31283e = Build.MODEL;
        }
        return f31283e;
    }

    public static String a() {
        if (f31284f == null) {
            f31284f = Util.getMD5String(Util.getUUID());
        }
        return f31284f;
    }

    public static void a(String str, String str2) {
        if ("device_id".equals(str)) {
            f31285g = str2;
        }
    }

    private static boolean a(View view, float f16, float f17) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        return f17 >= ((float) i17) && f17 <= ((float) (view.getMeasuredHeight() + i17)) && f16 >= ((float) i16) && f16 <= ((float) (view.getMeasuredWidth() + i16));
    }

    public static Rect a(View view) {
        if (view == null) {
            return new Rect();
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        return new Rect(i16, i17, view.getMeasuredWidth() + i16, view.getMeasuredHeight() + i17);
    }
}
