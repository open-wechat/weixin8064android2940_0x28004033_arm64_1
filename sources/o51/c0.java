package o51;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class c0 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316544a;

    public c0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView) {
        this.f316544a = appBrandLivePusherView;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        String strA = rj.w.a(str, false);
        m2.j("MicroMsg.JsApiInsertLivePusher", "convertWatermarkImageToLocalPath, localPath:%s", strA);
        Bundle bundle = new Bundle();
        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE, strA);
        this.f316544a.g(bundle);
    }
}
