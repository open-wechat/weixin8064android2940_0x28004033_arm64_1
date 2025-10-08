package ma1;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import yy0.o1;

/* loaded from: classes8.dex */
public class c extends oa1.a {
    @Override // oa1.a, oa1.d
    public void a(AppBrandRuntime appBrandRuntime, JSONObject jSONObject) throws JSONException {
        super.a(appBrandRuntime, jSONObject);
        try {
            jSONObject.put("notSupport", ((HashSet) e.f303671b).contains(z2.a(appBrandRuntime.f70470m)));
            jSONObject.put("switchWebsocket", ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_nodejs_websocket_open, 0));
            String str = o1.f440463m;
            if (str == null) {
                str = "";
            }
            jSONObject.put("jsApiPermissionDebugOn", str.equals("1"));
            t1 t1VarZ = appBrandRuntime.Z();
            if (t1VarZ != null) {
                jSONObject.put("enableSpaceStatics", t1VarZ.getStorageSpaceStatistics() != null);
            } else {
                m2.s("MicroMsg.AppBrandNodeJSInstallHelperWC", "prepareData for %s, fs null", appBrandRuntime.f70470m);
            }
        } catch (JSONException unused) {
        }
    }
}
