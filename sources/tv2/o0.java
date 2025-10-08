package tv2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;

/* loaded from: classes12.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKVideoItem f367264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f367265e;

    public o0(u0 u0Var, WebViewJSSDKVideoItem webViewJSSDKVideoItem) {
        this.f367265e = u0Var;
        this.f367264d = webViewJSSDKVideoItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        u0 u0Var = this.f367265e;
        if (u0Var.f367288h) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().c("", this.f367264d.f172704e, CdnLogic.kMediaTypeAppVideo, com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, 2, u0Var.f367289i);
        u0Var.f367287g = System.currentTimeMillis();
    }
}
