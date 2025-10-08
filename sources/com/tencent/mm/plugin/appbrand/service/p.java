package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.mnxnet.WeXNetJSBinding;

/* loaded from: classes8.dex */
public class p implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f83560d;

    public p(j jVar) {
        this.f83560d = jVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public void onDestroy() {
        j jVar = this.f83560d;
        WeXNetJSBinding weXNetJSBinding = jVar.G;
        if (weXNetJSBinding != null) {
            weXNetJSBinding.destroy();
        }
        jVar.G = null;
    }
}
