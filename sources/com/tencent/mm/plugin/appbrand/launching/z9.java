package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.List;

/* loaded from: classes8.dex */
public final class z9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ aa f80579d;

    /* renamed from: e */
    public final /* synthetic */ List f80580e;

    public z9(aa aaVar, List list) {
        this.f80579d = aaVar;
        this.f80580e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = com.tencent.mm.sdk.platformtools.z9.f182649a;
        AppBrandRuntime appBrandRuntime = this.f80579d.f79624c;
        if (appBrandRuntime != null) {
            com.tencent.mm.ipcinvoker.extension.l.a(str, new ModularizingPkgBatchLoadTransaction$IPCCallArgs(appBrandRuntime, this.f80580e), x9.class, y9.f80542d);
        } else {
            kotlin.jvm.internal.o.o("runtime");
            throw null;
        }
    }
}
