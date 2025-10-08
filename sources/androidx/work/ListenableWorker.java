package androidx.work;

import android.content.Context;
import e6.m;
import ma.a;

/* loaded from: classes11.dex */
public abstract class ListenableWorker {

    /* renamed from: d */
    public final Context f8140d;

    /* renamed from: e */
    public final WorkerParameters f8141e;

    /* renamed from: f */
    public volatile boolean f8142f;

    /* renamed from: g */
    public boolean f8143g;

    /* renamed from: h */
    public boolean f8144h;

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f8140d = context;
        this.f8141e = workerParameters;
    }

    public a b() {
        m mVar = new m();
        mVar.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return mVar;
    }

    public boolean c() {
        return this.f8144h;
    }

    public void d() {
    }

    public abstract a e();

    public final void g() {
        this.f8142f = true;
        d();
    }
}
