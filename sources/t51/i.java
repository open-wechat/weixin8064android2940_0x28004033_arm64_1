package t51;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f361556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f361557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f361558f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.h f361559g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f361560h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f361561i;

    public i(y yVar, int i16, JSONObject jSONObject, com.tencent.luggage.sdk.launching.h hVar, Object obj, l lVar) {
        this.f361556d = yVar;
        this.f361557e = i16;
        this.f361558f = jSONObject;
        this.f361559g = hVar;
        this.f361560h = obj;
        this.f361561i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        l lVar = this.f361561i;
        int i16 = this.f361557e;
        y yVar = this.f361556d;
        try {
            StringBuilder sb6 = new StringBuilder("invoke onWXAppResult, appId:");
            sb6.append(yVar.getAppId());
            sb6.append(", callbackId:");
            sb6.append(i16);
            sb6.append(" data:");
            sb6.append(this.f361558f);
            sb6.append(" receiver: ");
            com.tencent.luggage.sdk.launching.h hVar = this.f361559g;
            String name = hVar != null ? hVar.getClass().getName() : null;
            if (name == null) {
                name = "null";
            }
            sb6.append(name);
            m2.j("MicroMsg.AppBrand.JsApiNavigateBackNative", sb6.toString(), null);
            if (hVar != null) {
                Object obj = this.f361560h;
                String string = obj != null ? obj.toString() : null;
                if (string == null) {
                    string = "";
                }
                hVar.a(new IPCString(string));
            }
            lVar.getClass();
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, lVar.u(str, jSONObject));
        } catch (Exception e17) {
            String str3 = "fail " + e17.getMessage();
            lVar.getClass();
            if (TextUtils.isEmpty(str3)) {
                str3 = "fail:internal error";
            }
            String str4 = str3 != null ? str3 : "";
            String str5 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.a(i16, lVar.u(str4, jSONObject2));
        }
    }
}
