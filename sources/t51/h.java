package t51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.MiniProgramNavigationBackResult;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f361552d;

    /* renamed from: e */
    public final /* synthetic */ Object f361553e;

    /* renamed from: f */
    public final /* synthetic */ int f361554f;

    /* renamed from: g */
    public final /* synthetic */ l f361555g;

    public h(y yVar, Object obj, int i16, l lVar) {
        this.f361552d = yVar;
        this.f361553e = obj;
        this.f361554f = i16;
        this.f361555g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        AppBrandRuntime runtime;
        y yVar = this.f361552d;
        if (yVar != null && (runtime = yVar.getRuntime()) != null) {
            y yVar2 = this.f361552d;
            AppBrandRuntime runtime2 = yVar2 != null ? yVar2.getRuntime() : null;
            Object obj = this.f361553e;
            runtime.o(MiniProgramNavigationBackResult.a(runtime2, obj instanceof JSONObject ? (JSONObject) obj : null, null), null);
        }
        i6.a(this.f361552d.getAppId()).f73916l = true;
        y yVar3 = this.f361552d;
        int i16 = this.f361554f;
        l lVar = this.f361555g;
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
        yVar3.a(i16, lVar.u(str, jSONObject));
    }
}
