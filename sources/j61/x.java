package j61;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f277601f;

    public x(com.tencent.mm.plugin.appbrand.y yVar, int i16, a0 a0Var) {
        this.f277599d = yVar;
        this.f277600e = i16;
        this.f277601f = a0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        a0 a0Var = this.f277601f;
        int i16 = this.f277600e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f277599d;
        if (!z16) {
            a0Var.getClass();
            String str = TextUtils.isEmpty("fail: ipcInvoke.") ? "fail:internal error" : "fail: ipcInvoke.";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, a0Var.u(str, jSONObject));
            return;
        }
        a0Var.getClass();
        String str3 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        yVar.a(i16, a0Var.u(str3, jSONObject2));
    }
}
