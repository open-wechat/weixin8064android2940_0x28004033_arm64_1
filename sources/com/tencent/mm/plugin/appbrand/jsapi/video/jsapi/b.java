package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.appbrand.page.kd;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class b implements kd {

    /* renamed from: a */
    public final /* synthetic */ AppBrandVideoView f78695a;

    public b(a aVar, AppBrandVideoView appBrandVideoView) {
        this.f78695a = appBrandVideoView;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.kd
    public void a() throws JSONException {
        AppBrandVideoView appBrandVideoView = this.f78695a;
        appBrandVideoView.o("onExitFullScreen", new Object[0]);
        if (appBrandVideoView.f78615i.y()) {
            appBrandVideoView.f78615i.G();
        }
        appBrandVideoView.c(false);
    }
}
