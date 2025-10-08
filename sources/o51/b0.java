package o51;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class b0 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f316540b;

    public b0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView, String str) {
        this.f316539a = appBrandLivePusherView;
        this.f316540b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) throws JSONException {
        boolean zK0 = x8.K0(str);
        AppBrandLivePusherView appBrandLivePusherView = this.f316539a;
        if (zK0) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "convertFilterImageToLocalPath, load filter image fail", null);
            HashMap map = new HashMap();
            map.put("url", this.f316540b);
            appBrandLivePusherView.d(f51.g.f225974m, 10005, "load filter image fail", map);
            return;
        }
        String strA = rj.w.a(str, false);
        m2.j("MicroMsg.JsApiInsertLivePusher", "convertFilterImageToLocalPath, localPath:%s", strA);
        Bundle bundle = new Bundle();
        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, strA);
        appBrandLivePusherView.g(bundle);
    }
}
