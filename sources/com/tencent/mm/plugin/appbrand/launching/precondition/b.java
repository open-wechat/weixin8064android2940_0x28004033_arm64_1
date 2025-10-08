package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f80071d;

    public b(a aVar) {
        this.f80071d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "finishUiEnv InUiEnv", null);
        if (this.f80071d.getBaseContext() instanceof AppBrandLaunchProxyUI) {
            ((AppBrandLaunchProxyUI) this.f80071d.getBaseContext()).finish();
        }
        this.f80071d.setBaseContext(a3.f181960a);
        this.f80071d.f80064d = true;
    }
}
