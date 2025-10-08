package com.tencent.mm.plugin.sport.model;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;

/* loaded from: classes14.dex */
public abstract class t {

    /* renamed from: a */
    public static long f161924a;

    /* renamed from: b */
    public static final u0 f161925b = new q();

    /* renamed from: c */
    public static JSONObject f161926c;

    /* renamed from: d */
    public static s f161927d;

    public static void a(JSONObject jSONObject) throws JSONException {
        try {
            if (a3.q()) {
                int i16 = 1;
                if (jSONObject.optInt("checkWeSportInstall", 0) != (c0.e() ? 1 : 0)) {
                    if (!c0.e()) {
                        i16 = 0;
                    }
                    jSONObject.put("checkWeSportInstall", i16);
                    z.f161938a.e("KEY_LAST_REQUEST_CONFIG_STRING", jSONObject.toString());
                    ql3.f.INSTANCE.idkeyStat(323L, 5L, 1L, false);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void b(boolean z16) throws JSONException, IOException {
        JSONObject jSONObjectC = c();
        try {
            jSONObjectC.put("checkWeSportInstall", z16 ? 1 : 0);
        } catch (JSONException unused) {
        }
        String string = jSONObjectC.toString();
        z.f161938a.e("KEY_LAST_REQUEST_CONFIG_STRING", string);
        ((l14.r) n0.c(l14.r.class)).aa().c(string);
        ((t0) t0.f344539d).g(new r());
    }

    public static JSONObject c() throws JSONException, IOException {
        JSONObject jSONObject;
        if (f161926c == null) {
            String str = "";
            String strT = z.f161938a.c().t("KEY_LAST_REQUEST_CONFIG_STRING", "");
            kotlin.jvm.internal.o.f(strT, "decodeString(...)");
            if (!x8.K0(strT)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strT);
                    f161926c = jSONObject2;
                    a(jSONObject2);
                    str = "server config";
                } catch (Exception unused) {
                }
            }
            if (f161926c == null) {
                InputStream inputStreamOpen = null;
                try {
                    try {
                        inputStreamOpen = a3.f181960a.getAssets().open("sport_config.json");
                        jSONObject = new JSONObject(new String(rj.f.b(inputStreamOpen)));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Sport.SportConfigLogic", e16, "get assets sport config json", new Object[0]);
                        jSONObject = new JSONObject();
                        if (inputStreamOpen != null) {
                        }
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                        }
                    }
                    f161926c = jSONObject;
                    a(jSONObject);
                    str = "asset";
                } catch (Throwable th6) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th6;
                }
            }
            if (f161926c == null) {
                f161926c = new JSONObject();
                str = "new";
            }
            m2.j("MicroMsg.Sport.SportConfigLogic", "get sport config from %s: %s", str, f161926c.toString());
        }
        return f161926c;
    }

    public static boolean d() {
        if (f161924a == 0) {
            f161924a = z.f161938a.a("KEY_LAST_REQUEST_CONFIG_TIME_LONG", 0L);
        }
        long jC = kc.c();
        long j16 = f161924a;
        if (jC - j16 <= 86400000) {
            m2.j("MicroMsg.Sport.SportConfigLogic", "last request time is %s", c0.f(j16));
            return false;
        }
        f161924a = kc.c();
        z.f161938a.d("KEY_LAST_REQUEST_CONFIG_TIME_LONG", f161924a);
        m2.j("MicroMsg.Sport.SportConfigLogic", "start to request sport config", null);
        j1.d().a(1947, f161925b);
        j1.d().g(new i());
        return true;
    }
}
