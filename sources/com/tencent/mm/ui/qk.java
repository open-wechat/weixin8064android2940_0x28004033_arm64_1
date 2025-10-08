package com.tencent.mm.ui;

import android.content.Context;
import android.os.Build;
import com.huawei.easygo.sdk.EasyGo;
import com.huawei.easygo.sdk.module.EasyGoRet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class qk {

    /* renamed from: a */
    public static EasyGo f196400a;

    /* renamed from: b */
    public static List f196401b;

    /* renamed from: c */
    public static boolean f196402c;

    /* renamed from: d */
    public static int[] f196403d = new int[0];

    public static int a(EasyGo easyGo, int i16) throws JSONException {
        if (easyGo != null && c()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:taskId", i16);
                EasyGoRet easyGoRetInvokeSync = easyGo.invokeSync("magicwindow", "getTaskPosition", jSONObject, null);
                com.tencent.mm.sdk.platformtools.m2.j("EasyGo", easyGoRetInvokeSync.code + "", null);
                int i17 = easyGoRetInvokeSync.result.getInt("int");
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", "getTaskPosition" + i17, null);
                return i17;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
            }
        }
        return -1;
    }

    public static void b(Context context) {
        if (!oj.Q() && !oj.A()) {
            ((rd5.t0) rd5.t0.f344539d).h(new pk(), "initEasyGoManager");
        } else {
            if (f196400a == null) {
                f196400a = new EasyGo(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            f196401b = f196400a.init(new String[]{"magicwindow"});
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.huaweiUtil", "initEasyGoManager large device!!", null);
        }
    }

    public static boolean c() {
        List list = f196401b;
        boolean z16 = false;
        if (list != null && list.size() > 0) {
            f196401b.get(0);
            if (((Integer) f196401b.get(0)).intValue() == 0) {
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.huaweiUtil", "initSucceed:%s, retList:%s", Boolean.valueOf(z16), f196401b);
        return z16;
    }

    public static boolean d(Context context) {
        String string = context.getResources().getConfiguration().toString();
        return string.contains("hwMultiwindow-magic") || string.contains("hw-magic-windows");
    }

    public static boolean e() {
        StringBuilder sb6 = new StringBuilder("isHGSPhone Build.MODEL:");
        String str = Build.MODEL;
        sb6.append(str);
        sb6.append(", ");
        sb6.append(eo.e0.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.huaweiUtil", sb6.toString(), null);
        return eo.e0.c() && ("HGS-AL10".equalsIgnoreCase(str) || "HGS-AL10D".equalsIgnoreCase(str) || "GRL-AL10".equalsIgnoreCase(str) || "GRL-AL10D".equalsIgnoreCase(str));
    }

    public static void f(int i16) throws JSONException {
        if (f196400a == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.huaweiUtil", "setLoginStatus easyGoManager is null!!", null);
            return;
        }
        f196402c = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:loginStatus", i16);
            com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setLoginStatus ret " + f196400a.invokeSync("magicwindow", "setLoginStatus", jSONObject, null).code, null);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
        }
    }

    public static void g(EasyGo easyGo, int i16, int i17) {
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
        com.tencent.mm.sdk.platformtools.m2.j("EasyGo", easyGo.invokeSync("magicwindow", "setTaskPosition", jSONObject, null).code + "", null);
    }
}
