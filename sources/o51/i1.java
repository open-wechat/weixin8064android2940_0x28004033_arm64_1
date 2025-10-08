package o51;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class i1 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandLivePusherView f316574a;

    public i1(j1 j1Var, AppBrandLivePusherView appBrandLivePusherView) {
        this.f316574a = appBrandLivePusherView;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        String strA = rj.w.a(str, false);
        m2.j("MicroMsg.JsApiUpdateLivePusher", "convertWatermarkImageToLocalPath, targetPath:%s", strA);
        Bundle bundle = new Bundle();
        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE, strA);
        this.f316574a.g(bundle);
    }
}
