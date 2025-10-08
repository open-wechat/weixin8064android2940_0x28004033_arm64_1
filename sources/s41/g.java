package s41;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f351749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f351751f;

    public g(l lVar, int i16, j0 j0Var) {
        this.f351749d = lVar;
        this.f351750e = i16;
        this.f351751f = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        j0 j0Var = this.f351751f;
        j0Var.getClass();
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
        this.f351749d.a(this.f351750e, j0Var.u(str, jSONObject));
    }
}
