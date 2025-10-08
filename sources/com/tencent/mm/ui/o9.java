package com.tencent.mm.ui;

import android.content.Context;
import android.os.Bundle;
import com.miui.easygo.sdk.EasyGo;
import com.miui.easygo.sdk.module.EasyGoRet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class o9 {

    /* renamed from: a */
    public static EasyGo f196274a;

    /* renamed from: b */
    public static List f196275b;

    public static int a(EasyGo easyGo, int i16) throws JSONException {
        if (easyGo == null) {
            return -1;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:taskId", i16);
            try {
                EasyGoRet easyGoRetInvokeSync = easyGo.invokeSync("magicwindow", "getTaskPosition", jSONObject, (Bundle) null);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", easyGoRetInvokeSync.code + "", null);
                int i17 = easyGoRetInvokeSync.result.getInt("int");
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", "getTaskPosition" + i17, null);
                return i17;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", th6.getMessage(), null);
                return -1;
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
            return -1;
        }
    }

    public static void b(Context context) {
        if (oj.U() || oj.W()) {
            try {
                if (f196274a == null) {
                    f196274a = new EasyGo(com.tencent.mm.sdk.platformtools.a3.f181960a);
                }
                f196275b = f196274a.init(new String[]{"magicwindow"});
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("EasyGo", th6, null, new Object[0]);
            }
        }
    }

    public static boolean c(Context context) {
        return context.getResources().getConfiguration().toString().contains("miui-magic-windows");
    }

    public static void d(int i16) throws JSONException {
        if (f196274a == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:loginStatus", i16);
            try {
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setLoginStatus ret " + f196274a.invokeSync("magicwindow", "setLoginStatus", jSONObject, (Bundle) null).code, null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", th6.getMessage(), null);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
        }
    }

    public static void e(EasyGo easyGo, int i16, int i17) {
        if (easyGo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:taskId", i16);
            jSONObject.put("@int:targetPosition", i17);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("EasyGo", easyGo.invokeSync("magicwindow", "setTaskPosition", jSONObject, (Bundle) null).code + "", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", th6.getMessage(), null);
        }
    }
}
