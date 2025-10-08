package com.tencent.mm.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.WindowManager;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class dk {

    /* renamed from: a, reason: collision with root package name */
    public static Object f195414a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f195415b;

    public static int a(int i16) throws JSONException {
        if ((!oj.d0() && !oj.c0()) || f195415b == null) {
            return -1;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:taskId", i16);
            return ((Bundle) f195415b.invoke(f195414a, "com.tencent.mm", "getTaskPosition", jSONObject.toString(), null)).getInt("int");
        } catch (IllegalAccessException | InvocationTargetException | JSONException unused) {
            return -1;
        }
    }

    public static boolean b(Context context) {
        if (!oj.d0() && !oj.c0()) {
            return false;
        }
        try {
            f195414a = (WindowManager) context.getSystemService("window");
            Method method = WindowManager.class.getMethod("invokeSync", String.class, String.class, String.class, Bundle.class);
            f195415b = method;
            if (method != null) {
                return ((Bundle) method.invoke(f195414a, "com.tencent.mm", "isMultiLandsEnable", null, null)).getBoolean(DownloadSetting.TYPE_BOOLEAN);
            }
            return false;
        } catch (Exception e16) {
            e16.toString();
            try {
                f195414a = Class.forName("android.view.IWindowManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "window"));
                Method method2 = Class.forName("android.view.IWindowManager$Stub$Proxy").getMethod("invokeSync", String.class, String.class, String.class, Bundle.class);
                f195415b = method2;
                if (method2 != null) {
                    return ((Bundle) method2.invoke(f195414a, "com.tencent.mm", "isMultiLandsEnable", null, null)).getBoolean(DownloadSetting.TYPE_BOOLEAN);
                }
                return false;
            } catch (Exception e17) {
                e17.toString();
                return false;
            }
        }
    }

    public static void c(int i16, int i17) {
        Method method;
        if ((!oj.d0() && !oj.c0()) || (method = f195415b) == null || method == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:taskId", i16);
            jSONObject.put("@int:targetPosition", i17);
        } catch (JSONException e16) {
            e16.getMessage();
        }
        try {
            f195415b.invoke(f195414a, "com.tencent.mm", "setTaskPosition", jSONObject.toString(), null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
