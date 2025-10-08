package ki4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.z0;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f290468a;

    public v() {
        String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("s1s-guess:pagecache", "");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getPageCache: " + strT, null);
        kotlin.jvm.internal.o.d(strT);
        JSONObject jSONObjectF = ii4.a.f(strT);
        this.f290468a = jSONObjectF == null ? new JSONObject() : jSONObjectF;
    }

    public final void a() {
        JSONObject jsonObject = this.f290468a;
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "savePageCache: " + jsonObject, null);
        ((g2) ((z0) n0.c(z0.class))).aa().A("s1s-guess:pagecache", jsonObject.toString());
    }
}
