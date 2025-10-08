package pn;

import java.util.concurrent.Executor;
import rd5.t0;

/* loaded from: classes6.dex */
public final class n implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f328976d;

    public n(String str) {
        this.f328976d = str;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((t0) t0.f344539d).h(runnable, this.f328976d);
    }
}
