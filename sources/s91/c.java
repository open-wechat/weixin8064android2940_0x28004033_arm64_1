package s91;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import t91.i;
import t91.u;
import t91.z;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f354089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f354090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f354091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f354092g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(JSONObject jSONObject, y yVar, d dVar, int i16) {
        super(0);
        this.f354089d = jSONObject;
        this.f354090e = yVar;
        this.f354091f = dVar;
        this.f354092g = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVarM2;
        i iVar;
        JSONObject jSONObject = this.f354089d;
        int iOptInt = jSONObject.optInt("frameId", 0);
        int iOptInt2 = jSONObject.optInt("biz");
        y yVar = this.f354090e;
        AppBrandRuntime runtime = yVar.getRuntime();
        k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
        int i16 = this.f354092g;
        d dVar = this.f354091f;
        if (k6Var == null || (aVarM2 = k6Var.m2()) == null || (iVar = (i) ((com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVarM2).f80807c.get(iOptInt2)) == null) {
            yVar.a(i16, dVar.o("fail biz instance not found"));
        } else {
            z zVar = (z) iVar;
            zVar.e(new u(zVar, iOptInt));
            dVar.getClass();
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, dVar.u(str, jSONObject2));
        }
        return f0.f319900a;
    }
}
