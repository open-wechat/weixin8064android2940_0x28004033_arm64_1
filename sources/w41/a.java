package w41;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends m5 {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "onUpdateWXConfig";

    public final void u(AppBrandRuntime appBrandRuntime, String str) {
        try {
            s("opConfig", new JSONObject(str));
            p(appBrandRuntime.g0());
            m();
        } catch (Exception e16) {
            m2.e("MicroMsg.JsEventOnUpdateWXConfig", "dispatchOpConfig(rt:%s), exception=%s", appBrandRuntime.f70470m, e16);
        }
    }
}
