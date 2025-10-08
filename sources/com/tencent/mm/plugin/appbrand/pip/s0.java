package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;

/* loaded from: classes8.dex */
public abstract class s0 {

    /* renamed from: a */
    public final String f82456a;

    public s0(String appId, AppBrandPipContainerView pipContainerView) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pipContainerView, "pipContainerView");
        this.f82456a = appId;
        pipContainerView.a(new r0(this));
    }
}
