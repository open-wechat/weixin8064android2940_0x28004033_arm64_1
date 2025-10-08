package com.tencent.mm.ui;

import android.content.Context;
import com.hihonor.easygo.sdk.EasyGo;
import com.hihonor.easygo.sdk.module.EasyGoRet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class m7 {

    /* renamed from: a, reason: collision with root package name */
    public static EasyGo f195949a;

    /* renamed from: b, reason: collision with root package name */
    public static List f195950b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f195951c;

    public static int a(EasyGo easyGo, int i16) throws JSONException {
        if (easyGo == null || !c()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HonorUtil", "getTaskPos return -1!", null);
            return -1;
        }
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
            return -1;
        }
    }

    public static void b(Context context) {
        if (eo.e0.b()) {
            if (!oj.Q() && !oj.A()) {
                ((rd5.t0) rd5.t0.f344539d).h(new l7(), "initEasyGoManager");
            } else {
                if (f195949a == null) {
                    f195949a = new EasyGo(com.tencent.mm.sdk.platformtools.a3.f181960a);
                }
                f195950b = f195949a.init(new String[]{"magicwindow"});
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HonorUtil", "initEasyGoManager large device!!", null);
            }
        }
    }

    public static boolean c() {
        List list = f195950b;
        boolean z16 = false;
        if (list != null && list.size() > 0) {
            f195950b.get(0);
            if (((Integer) f195950b.get(0)).intValue() == 0) {
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HonorUtil", "initSucceed:%s, retList:%s", Boolean.valueOf(z16), f195950b);
        return z16;
    }

    public static void d(int i16) {
        if (f195949a == null || !c()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HonorUtil", "setLoginStatus easyGoManager is null!!", null);
            return;
        }
        f195951c = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("@int:loginStatus", i16);
            com.tencent.mm.sdk.platformtools.m2.j("EasyGo", " setLoginStatus ret " + f195949a.invokeSync("magicwindow", "setLoginStatus", jSONObject, null).code, null);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("EasyGo", e16.getMessage(), null);
        }
    }

    public static void e(EasyGo easyGo, int i16, int i17) {
        if (easyGo == null || !c()) {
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
