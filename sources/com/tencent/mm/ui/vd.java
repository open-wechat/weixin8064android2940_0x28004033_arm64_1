package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import com.huawei.easygo.sdk.EasyGo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class vd {
    public static boolean a(Context context) {
        if (!eo.h.c(30)) {
            return false;
        }
        Rect bounds = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        return ((fHeight > fWidth ? 1 : (fHeight == fWidth ? 0 : -1)) > 0 ? fHeight / fWidth : fWidth / fHeight) <= 1.67f;
    }

    public static boolean b(int i16) {
        EasyGo easyGo = qk.f196400a;
        if (easyGo != null && qk.a(easyGo, i16) == 1) {
            return true;
        }
        com.miui.easygo.sdk.EasyGo easyGo2 = o9.f196274a;
        if (easyGo2 != null && o9.a(easyGo2, i16) == 1) {
            return true;
        }
        if (dk.f195415b != null && (oj.d0() || oj.c0()) && dk.a(i16) == 1) {
            return true;
        }
        return uf.f197710a != null && uf.a(i16) == 1;
    }

    public static void c(int i16) {
        if ((oj.T() || oj.S()) && qk.f196400a != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:landMode", i16);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setLandscapeMode ret " + qk.f196400a.invokeSync("magicwindow", "setLandScapeMode", jSONObject, null).code + " mode: " + i16, null);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
            }
        }
        if (oj.S() && m7.f195949a != null && m7.c()) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("@int:landMode", i16);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setLandscapeMode ret " + m7.f195949a.invokeSync("magicwindow", "setLandScapeMode", jSONObject2, null).code + " mode: " + i16, null);
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e17.getMessage(), null);
            }
        }
    }

    public static void d(int i16) {
        qk.f(i16);
        m7.d(i16);
        o9.d(i16);
        if ((oj.d0() || oj.c0()) && dk.f195415b != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:loginStatus", i16);
                dk.f195415b.invoke(dk.f195414a, "com.tencent.mm", "setLoginStatus", jSONObject.toString(), null);
            } catch (IllegalAccessException | InvocationTargetException | JSONException unused) {
            }
        }
        if (uf.f197710a != null) {
            if (eo.e0.e() || eo.e0.d()) {
                if ((oj.X() || oj.Y()) && uf.b()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("@int:loginStatus", i16);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPPOUtil", " setLoginStatus ret " + uf.f197710a.a("compactWindow", "setLoginStatus", jSONObject2, null).f260382a, null);
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", e16.getMessage(), null);
                    }
                }
            }
        }
    }

    public static void e(int i16, int i17) throws JSONException, IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if ((oj.T() || oj.R()) && qk.f196400a != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:nightMode", i16);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setNightMode ret " + qk.f196400a.invokeSync("magicwindow", "setNightMode", jSONObject, null).code + " mode: " + i16, null);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
            }
        }
        if (oj.S() && m7.f195949a != null && m7.c()) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("@int:nightMode", i16);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setNightMode ret " + m7.f195949a.invokeSync("magicwindow", "setNightMode", jSONObject2, null).code + " mode: " + i16, null);
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e17.getMessage(), null);
            }
        }
        if ((oj.X() || oj.Y()) && uf.f197710a != null && ((eo.e0.e() || eo.e0.d()) && uf.b())) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("@int:taskId", i17);
                jSONObject3.put("@int:customUIMode", i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPPOUtil", " setNightMode ret " + uf.f197710a.a("compactWindow", "setCustomUIMode", jSONObject3, null).f260382a + " mode: " + i16, null);
            } catch (JSONException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", e18.getMessage(), null);
            }
        }
        if (oj.c0() || oj.d0()) {
            try {
                if (dk.f195415b == null) {
                    return;
                }
                Class<?> cls = Class.forName("android.app.Application");
                Method method = cls.getMethod("getApplicationInstance", new Class[0]);
                Method method2 = cls.getMethod("setWechatDarkModeStatus", Integer.TYPE);
                method.setAccessible(true);
                method2.setAccessible(true);
                method2.invoke(method.invoke(null, new Object[0]), Integer.valueOf(i16));
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("@int:darkModeStatus", i16);
                dk.f195415b.invoke(dk.f195414a, "com.tencent.mm", "setWechatDarkModeStatus", jSONObject4.toString(), null);
            } catch (Exception e19) {
                e19.toString();
            }
        }
    }

    public static void f(int i16, ud udVar) {
        if (oj.z(i16)) {
            qk.g(qk.f196400a, i16, 0);
            m7.e(m7.f195949a, i16, 0);
            o9.e(o9.f196274a, i16, 0);
            dk.c(i16, 0);
            uf.e(i16, 0);
            if (udVar != null) {
                udVar.b();
                return;
            }
            return;
        }
        qk.g(qk.f196400a, i16, 2);
        m7.e(m7.f195949a, i16, 2);
        o9.e(o9.f196274a, i16, 2);
        dk.c(i16, 2);
        uf.e(i16, 2);
        if (udVar != null) {
            udVar.a();
        }
    }

    public static void g(int i16, int i17) {
        qk.g(qk.f196400a, i16, i17);
        m7.e(m7.f195949a, i16, i17);
        o9.e(o9.f196274a, i16, i17);
        dk.c(i16, i17);
        uf.e(i16, i17);
    }
}
