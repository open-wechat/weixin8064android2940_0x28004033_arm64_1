package t51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f361549d;

    /* renamed from: e */
    public final /* synthetic */ int f361550e;

    /* renamed from: f */
    public final /* synthetic */ l f361551f;

    public g(y yVar, int i16, l lVar) {
        this.f361549d = yVar;
        this.f361550e = i16;
        this.f361551f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        y yVar = this.f361549d;
        AppBrandRuntime runtime = yVar.getRuntime();
        if (runtime != null) {
            runtime.n();
        }
        l lVar = this.f361551f;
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
        yVar.a(this.f361550e, lVar.u(str, jSONObject));
    }
}
