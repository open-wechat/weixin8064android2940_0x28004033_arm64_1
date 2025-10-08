package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;

/* loaded from: classes8.dex */
public final class a6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b6 f83463d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.w f83464e;

    public a6(b6 b6Var, com.tencent.mm.plugin.appbrand.jsruntime.w wVar) {
        this.f83463d = b6Var;
        this.f83464e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b6 b6Var = this.f83463d;
        AppBrandCommonBindingJni appBrandCommonBindingJniG = b6Var.g();
        kotlin.jvm.internal.o.d(appBrandCommonBindingJniG);
        appBrandCommonBindingJniG.startInspectorOnJS(b6Var.f83471b);
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = this.f83464e;
        if (wVar != null) {
            final fk.a aVar = (fk.a) ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).h0();
            aVar.f229917b.j(new Runnable() { // from class: fk.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar2 = aVar;
                    aVar2.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "blockJsThread", null);
                    synchronized (aVar2.f229938w) {
                        aVar2.f229938w[0] = true;
                        while (true) {
                            boolean[] zArr = aVar2.f229938w;
                            if (zArr[0]) {
                                try {
                                    zArr.wait();
                                } catch (InterruptedException e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AbstractJSRuntime", e16, "blockJsThread, interrupted", new Object[0]);
                                }
                            }
                        }
                    }
                }
            }, true);
        }
    }
}
