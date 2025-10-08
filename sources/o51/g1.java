package o51;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class g1 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandLivePusherView f316565a;

    /* renamed from: b */
    public final /* synthetic */ String f316566b;

    public g1(j1 j1Var, AppBrandLivePusherView appBrandLivePusherView, String str) {
        this.f316565a = appBrandLivePusherView;
        this.f316566b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) throws JSONException {
        boolean zK0 = x8.K0(str);
        AppBrandLivePusherView appBrandLivePusherView = this.f316565a;
        if (zK0) {
            m2.j("MicroMsg.JsApiUpdateLivePusher", "convertBackgroundImageToLocalPath, load background image fail", null);
            HashMap map = new HashMap();
            map.put("url", this.f316566b);
            appBrandLivePusherView.d(f51.g.f225974m, CodecError.CONFIG_SURFACE_NOT_VALID, "load background image fail", map);
            return;
        }
        String strA = rj.w.a(str, false);
        m2.j("MicroMsg.JsApiUpdateLivePusher", "convertBackgroundImageToLocalPath, targetPath:%s", strA);
        Bundle bundle = new Bundle();
        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE, strA);
        appBrandLivePusherView.g(bundle);
    }
}
