package da1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f209387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f209388e;

    public i(k kVar, AppBrandRuntime appBrandRuntime) {
        this.f209388e = kVar;
        this.f209387d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f209388e.b(this.f209387d);
    }
}
