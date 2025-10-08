package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class u implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ v f79444d;

    /* renamed from: e */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79445e;

    public u(v vVar, WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams) {
        this.f79444d = vVar;
        this.f79445e = wAMagicBrushFrameLaunchParams;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper = (WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper) obj;
        if (!wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79378d) {
            m2.e("MicroMsg.WAMagicBrushFrameColdLaunchRuntimeLoaderProxy", "startWithParams(" + this.f79445e + ") failed, message:" + wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79379e, null);
            this.f79444d.f79447a.b();
            return;
        }
        vb1.y yVar = this.f79444d.f79447a;
        AppBrandSysConfigWC appBrandSysConfigWC = wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79379e;
        kotlin.jvm.internal.o.d(appBrandSysConfigWC);
        yVar.getClass();
        m2.j(yVar.f380784d, "notifyColdLaunchResult", null);
        yVar.f380788h = appBrandSysConfigWC;
        yVar.f380789i = new vb1.j();
        yVar.f380790j = new vb1.h(yVar);
        yVar.f380791k = new vb1.b0(yVar);
        WxaPkgWrappingInfo appPkgInfo = appBrandSysConfigWC.f258277r;
        kotlin.jvm.internal.o.f(appPkgInfo, "appPkgInfo");
        vb1.t tVar = new vb1.t(yVar.c(), appPkgInfo);
        yVar.f380792l = tVar;
        yVar.f380793m = new o5(null, tVar.f380778b);
        ah0.v.V(new vb1.w(yVar));
    }
}
