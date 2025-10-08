package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoView f78713d;

    public k(l lVar, AppBrandVideoView appBrandVideoView) {
        this.f78713d = appBrandVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f78713d.f();
    }
}
