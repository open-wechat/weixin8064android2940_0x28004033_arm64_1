package ge;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f237662d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f237663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f237664f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f237665g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f237666h;

    public k(l lVar, AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, Runnable runnable) {
        this.f237666h = lVar;
        this.f237663e = appBrandRuntime;
        this.f237664f = appBrandRuntime2;
        this.f237665g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f237662d.getAndSet(true)) {
            return;
        }
        super/*com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer*/.J(this.f237663e, this.f237664f, this.f237665g);
    }
}
