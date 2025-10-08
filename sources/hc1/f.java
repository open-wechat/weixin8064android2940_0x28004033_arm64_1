package hc1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandKillByClientMessage;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandKillByClientMessage f260507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f260508e;

    public f(AppBrandKillByClientMessage appBrandKillByClientMessage, k6 k6Var) {
        this.f260507d = appBrandKillByClientMessage;
        this.f260508e = k6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f260507d.b(this.f260508e);
    }
}
