package ne;

import com.tencent.mm.plugin.appbrand.page.s6;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.skyline.IRouteDoneCallback;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class d0 implements IRouteDoneCallback, s6 {

    /* renamed from: d, reason: collision with root package name */
    public final IRouteDoneCallback f310537d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f310538e;

    public d0(w wVar, IRouteDoneCallback iRouteDoneCallback) {
        wVar.Z(this);
        this.f310538e = new AtomicBoolean(false);
        this.f310537d = iRouteDoneCallback;
    }

    @Override // com.tencent.skyline.IRouteDoneCallback
    public void onDone() {
        if (this.f310538e.getAndSet(true)) {
            return;
        }
        boolean zE = x3.e();
        IRouteDoneCallback iRouteDoneCallback = this.f310537d;
        if (zE) {
            iRouteDoneCallback.onDone();
        } else {
            Objects.requireNonNull(iRouteDoneCallback);
            x3.h(new w$$c(iRouteDoneCallback));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        onDone();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.q4
    public void v5(boolean z16) {
    }
}
