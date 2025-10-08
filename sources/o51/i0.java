package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i0 implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316573d;

    public i0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView) {
        this.f316573d = appBrandLivePusherView;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        AppBrandLivePusherView appBrandLivePusherView = this.f316573d;
        k1 k1VarE = ((q1) appBrandLivePusherView.f76739i).e(false);
        m2.j("MicroMsg.AppBrandLivePusherView", "onBackground code:%d info:%s", Integer.valueOf(k1VarE.f316580a), k1VarE.f316581b);
        appBrandLivePusherView.f76734d.disable();
    }
}
