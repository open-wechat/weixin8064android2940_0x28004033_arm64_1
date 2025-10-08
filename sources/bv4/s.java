package bv4;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class s implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f18431d;

    public s(v vVar) {
        this.f18431d = vVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        boolean z16;
        synchronized (this.f18431d) {
            z16 = this.f18431d.f18441n != null;
        }
        if (z16) {
            this.f18431d.join();
            return null;
        }
        this.f18431d.invoke();
        return null;
    }
}
