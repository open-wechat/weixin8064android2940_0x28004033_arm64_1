package cb1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f21578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f21578d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandRuntime runtime = this.f21578d.f21587d.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        return new j2(null, runtime);
    }
}
