package xz2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.lite.api.p;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lxz2/g;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/plugin/appbrand/jsapi/j0;", "appBrandJsApi", "<init>", "(Lcom/tencent/mm/plugin/appbrand/jsapi/j0;)V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class g extends p {

    /* renamed from: g, reason: collision with root package name */
    public final j0 f428508g;

    public g(j0 appBrandJsApi) {
        o.g(appBrandJsApi, "appBrandJsApi");
        this.f428508g = appBrandJsApi;
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        i iVarB = i.b();
        iVarB.getClass();
        j0 j0Var = this.f428508g;
        boolean z17 = j0Var instanceof com.tencent.mm.plugin.appbrand.jsapi.f;
        HashMap map = iVarB.f428512b;
        a aVar = iVarB.f428511a;
        if (!z17) {
            String strZ = ((z0) j0Var).z(aVar, jSONObject);
            int i16 = (int) this.f134946e.f335427e;
            map.put(Integer.valueOf(i16), this.f134946e);
            iVarB.a(i16, strZ);
            return;
        }
        int i17 = (int) this.f134946e.f335427e;
        map.put(Integer.valueOf(i17), this.f134946e);
        Context context = c();
        aVar.getClass();
        o.g(context, "context");
        aVar.f428499h = new WeakReference(context);
        String appId = this.f134946e.f335424b;
        o.g(appId, "appId");
        aVar.f428502n = appId;
        aVar.f428503o = this.f134946e.f335423a;
        ((com.tencent.mm.plugin.appbrand.jsapi.f) j0Var).A(aVar, jSONObject, i17);
    }
}
