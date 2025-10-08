package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h0 implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316570d;

    public h0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView) {
        this.f316570d = appBrandLivePusherView;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        AppBrandLivePusherView appBrandLivePusherView = this.f316570d;
        k1 k1VarJ = ((q1) appBrandLivePusherView.f76739i).j();
        m2.j("MicroMsg.AppBrandLivePusherView", "onForeground code:%d info:%s", Integer.valueOf(k1VarJ.f316580a), k1VarJ.f316581b);
        appBrandLivePusherView.f76734d.enable();
    }
}
