package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277549f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277550g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f277551h;

    public o(p pVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f277551h = pVar;
        this.f277547d = yVar;
        this.f277548e = i16;
        this.f277549f = jSONObject;
        this.f277550g = jSONObject2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277547d;
        g3 g3VarD0 = yVar.getRuntime().d0();
        int renderPagesCount = g3VarD0.getRenderPagesCount();
        int i16 = this.f277548e;
        if (renderPagesCount > 1) {
            int iOptInt = this.f277549f.optInt("delta", 1);
            if (iOptInt >= renderPagesCount) {
                iOptInt = renderPagesCount - 1;
            }
            g3VarD0.x(iOptInt, "scene_jsapi_navigate_back", this.f277550g, new o$$a(this, yVar, i16));
            return;
        }
        p pVar = this.f277551h;
        pVar.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:cannot navigate back at first page" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 201001);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        yVar.a(i16, pVar.u(str, jSONObject));
    }
}
