package c71;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoWrapper;

/* loaded from: classes14.dex */
public class a0 implements com.tencent.mm.plugin.appbrand.jsapi.media.p1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandVideoWrapper f19924a;

    public a0(AppBrandVideoWrapper appBrandVideoWrapper) {
        this.f19924a = appBrandVideoWrapper;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onPause() {
        v55.n0 n0Var = AppBrandVideoWrapper.f78642y;
        AppBrandVideoWrapper appBrandVideoWrapper = this.f19924a;
        appBrandVideoWrapper.b("onPause", new Object[0]);
        appBrandVideoWrapper.pause();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onResume() {
        v55.n0 n0Var = AppBrandVideoWrapper.f78642y;
        AppBrandVideoWrapper appBrandVideoWrapper = this.f19924a;
        appBrandVideoWrapper.b("onResume", new Object[0]);
        appBrandVideoWrapper.play();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onStop() {
        v55.n0 n0Var = AppBrandVideoWrapper.f78642y;
        AppBrandVideoWrapper appBrandVideoWrapper = this.f19924a;
        appBrandVideoWrapper.b("onStop", new Object[0]);
        appBrandVideoWrapper.stop();
    }
}
