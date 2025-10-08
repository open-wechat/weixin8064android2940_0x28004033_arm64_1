package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.plugin.appbrand.page.r4;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class y0 implements r4 {

    /* renamed from: a, reason: collision with root package name */
    public final r4 f310703a;

    /* renamed from: b, reason: collision with root package name */
    public final ge.n f310704b;

    public y0(r4 origin, ge.n runtime) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f310703a = origin;
        this.f310704b = runtime;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void a() {
        t8 t8VarG0 = this.f310704b.g0();
        kotlin.jvm.internal.o.e(t8VarG0, "null cannot be cast to non-null type com.tencent.luggage.sdk.jsapi.component.service.AppBrandServiceLU");
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((com.tencent.luggage.sdk.jsapi.component.service.x) t8VarG0).H0(AppServiceSkylineExtensionImpl.class);
        if (appServiceSkylineExtensionImpl == null) {
            this.f310703a.a();
        } else {
            appServiceSkylineExtensionImpl.b(new x0(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void c(String str, Object obj) {
        this.f310703a.c(str, obj);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void cancel() {
        this.f310703a.cancel();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void setAnimationEnabled(boolean z16) {
        this.f310703a.setAnimationEnabled(z16);
    }
}
