package bv4;

import android.content.Context;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

/* loaded from: classes11.dex */
public class v extends RecursiveAction {

    /* renamed from: d, reason: collision with root package name */
    public final Context f18434d;

    /* renamed from: e, reason: collision with root package name */
    public final y f18435e;

    /* renamed from: f, reason: collision with root package name */
    public final ForkJoinPool f18436f;

    /* renamed from: g, reason: collision with root package name */
    public final w f18437g;

    /* renamed from: h, reason: collision with root package name */
    public final r f18438h;

    /* renamed from: i, reason: collision with root package name */
    public final r f18439i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f18440m;

    /* renamed from: n, reason: collision with root package name */
    public volatile u f18441n = null;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f18442o = new t(this);

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w f18443p;

    public v(w wVar, Context context, y yVar, ForkJoinPool forkJoinPool, w wVar2, r rVar, r rVar2, boolean z16) {
        this.f18443p = wVar;
        this.f18434d = context;
        this.f18435e = yVar;
        this.f18436f = forkJoinPool;
        this.f18437g = wVar2;
        this.f18438h = rVar;
        this.f18439i = rVar2;
        this.f18440m = z16;
    }

    public final void a() {
        w wVar = this.f18443p;
        try {
            wVar.mStatusLock.lock();
            if (wVar.mTransitTask != null) {
                if (wVar.mTransitTask.f18439i == this.f18438h) {
                    wVar.R9();
                }
                wVar.mTransitTask = null;
            }
        } finally {
            wVar.mStatusLock.unlock();
        }
    }

    @Override // java.util.concurrent.RecursiveAction
    public void compute() {
        boolean z16 = true;
        if (this.f18441n == null) {
            synchronized (this) {
                if (this.f18441n == null) {
                    this.f18441n = new u(this, null);
                    z16 = false;
                }
            }
        }
        if (z16) {
            this.f18441n.join();
        } else {
            this.f18441n.invoke();
        }
    }
}
