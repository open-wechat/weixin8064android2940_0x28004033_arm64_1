package ki4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.z0;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f290355a = new c();

    public final JSONObject a() {
        String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("websearch:hotsearch:config", "");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getHotSearchConfig: " + strT, null);
        kotlin.jvm.internal.o.d(strT);
        return ii4.a.f(strT);
    }

    public final String b() {
        String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("websearch:hotsearch:data", "");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getHotSearchData: " + strT, null);
        return strT;
    }

    public final void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "saveHotSearchConfig: " + jSONObject, null);
        ((g2) ((z0) n0.c(z0.class))).aa().A("websearch:hotsearch:config", jSONObject.toString());
    }

    public final void d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "saveHotSearchData: " + str, null);
        ((g2) ((z0) n0.c(z0.class))).aa().A("websearch:hotsearch:data", str);
    }
}
