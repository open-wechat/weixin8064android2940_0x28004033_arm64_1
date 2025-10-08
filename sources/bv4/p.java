package bv4;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class p implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f18422d;

    public p(w wVar) {
        this.f18422d = wVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        w wVar = this.f18422d;
        try {
            v vVar = wVar.mTransitTask;
            wVar.mStatusLock.unlock();
            vVar.invoke();
            wVar.mStatusLock.lock();
            return null;
        } catch (Throwable th6) {
            wVar.mStatusLock.lock();
            throw th6;
        }
    }
}
