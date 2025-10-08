package com.tencent.mm.ui;

import android.content.Context;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class uf {

    /* renamed from: a */
    public static gb.a f197710a;

    public static int a(int i16) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f197710a != null && ((eo.e0.e() || eo.e0.d()) && b())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:taskId", i16);
                hb.a aVarA = f197710a.a("compactWindow", "getTaskPosition", jSONObject, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPPOUtil", " getTaskPos ret " + aVarA.f260382a, null);
                int i17 = aVarA.f260383b.getInt("int");
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", "getTaskPosition" + i17, null);
                return i17;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", e16.getMessage(), null);
            }
        }
        return -1;
    }

    public static boolean b() {
        gb.b bVar;
        gb.a aVar = f197710a;
        return (aVar == null || (bVar = aVar.f236992b) == null || !bVar.f236996d) ? false : true;
    }

    public static void c(Context context) {
        if ((((eo.e0.e() || eo.e0.d()) && oj.X()) || oj.Y()) && f197710a == null) {
            f197710a = new gb.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
    }

    public static boolean d(int i16) {
        if (f197710a != null && ((eo.e0.e() || eo.e0.d()) && b())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@int:taskId", i16);
                hb.a aVarA = f197710a.a("compactWindow", "isInCompactWindowMode", jSONObject, null);
                boolean z16 = aVarA.f260383b.getBoolean(DownloadSetting.TYPE_BOOLEAN);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPPOUtil", " isMagicWindow ret " + aVarA.f260382a + "isMagicWindow " + z16, null);
                return z16;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", e16.getMessage(), null);
            }
        }
        return false;
    }

    public static void e(int i16, int i17) {
        if (f197710a != null) {
            if ((eo.e0.e() || eo.e0.d()) && b()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("@int:taskId", i16);
                    jSONObject.put("@int:targetPosition", i17);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPPOUtil", e16.getMessage(), null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPPOUtil", " setTaskPos ret " + f197710a.a("compactWindow", "setTaskPosition", jSONObject, null).f260382a, null);
            }
        }
    }
}
