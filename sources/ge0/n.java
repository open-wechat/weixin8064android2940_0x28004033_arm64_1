package ge0;

import bv4.n0;
import com.tencent.mm.sdk.event.IEvent;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public class n extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f237683d;

    public n() {
        super(0);
        this.f237683d = new m(this);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Runnable runnable = this.f237683d;
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (kotlin.jvm.internal.o.b("HardCoderStaticOnPostSyncTaskEventListener", "PizzaWorkerCompat")) {
            throw new IllegalStateException("Default or empty tag is not allowed for removable task!");
        }
        ((xw.l) ((bo.f) n0.c(bo.f.class))).getClass();
        ((t0) t0.f344539d).A("HardCoderStaticOnPostSyncTaskEventListener");
        j1.e().d().removeCallbacks(runnable);
        bo.e.c("HardCoderStaticOnPostSyncTaskEventListener", this.f237683d, 3000L);
        return false;
    }
}
