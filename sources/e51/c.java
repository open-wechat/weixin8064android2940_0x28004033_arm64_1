package e51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import de5.h;
import h21.h2;
import j61.k2;
import org.json.JSONException;
import org.json.JSONObject;
import uc.f;

/* loaded from: classes8.dex */
public class c implements h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f218655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f218656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f218657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f218658g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f218659h;

    public c(d dVar, String str, String str2, l lVar, int i16) {
        this.f218659h = dVar;
        this.f218655d = str;
        this.f218656e = str2;
        this.f218657f = lVar;
        this.f218658g = i16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "JsApiSetEntryPath";
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        h2 h2Var = (h2) f.a(h2.class);
        String strA = this.f218656e;
        if (h2Var != null) {
            strA = ((k2) h2Var).a(strA);
        }
        r4 r4VarH = r4.H(strA + "_entryPagePath");
        if (r4VarH != null) {
            r4VarH.A("keyEntryPagePath", this.f218655d);
        }
        d dVar = this.f218659h;
        dVar.getClass();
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
        this.f218657f.a(this.f218658g, dVar.u(str, jSONObject));
    }
}
