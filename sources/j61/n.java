package j61;

import android.os.Handler;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.xe;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "initReady";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    /* renamed from: B */
    public String z(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject) {
        String appId = yVar.getAppId();
        AppBrandRuntime runtime = yVar.getRuntime();
        m mVar = new m(this, yVar, jSONObject, appId);
        xe xeVar = runtime.f70466g;
        Handler handler = xeVar.f86887b;
        if (handler != null) {
            handler.postAtFrontOfQueue(mVar);
        } else {
            xeVar.f86886a.postAtFrontOfQueue(mVar);
        }
        return o("ok");
    }
}
