package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class g implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f82585d;

    public g(com.tencent.mm.plugin.appbrand.y yVar) {
        this.f82585d = yVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        p5 pageView;
        g3 g3VarD0 = this.f82585d.getRuntime().d0();
        if (g3VarD0 == null || (pageView = g3VarD0.getPageView()) == null) {
            return null;
        }
        return pageView.a1(false);
    }
}
