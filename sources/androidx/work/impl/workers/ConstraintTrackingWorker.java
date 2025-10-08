package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import e6.m;
import java.util.List;
import ma.a;
import t5.a0;
import y5.c;

/* loaded from: classes11.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* renamed from: q, reason: collision with root package name */
    public static final String f8177q = a0.e("ConstraintTrkngWrkr");

    /* renamed from: i, reason: collision with root package name */
    public final WorkerParameters f8178i;

    /* renamed from: m, reason: collision with root package name */
    public final Object f8179m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f8180n;

    /* renamed from: o, reason: collision with root package name */
    public final m f8181o;

    /* renamed from: p, reason: collision with root package name */
    public ListenableWorker f8182p;

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f8178i = workerParameters;
        this.f8179m = new Object();
        this.f8180n = false;
        this.f8181o = new m();
    }

    @Override // y5.c
    public void a(List list) {
        a0.c().a(f8177q, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f8179m) {
            this.f8180n = true;
        }
    }

    @Override // androidx.work.ListenableWorker
    public boolean c() {
        ListenableWorker listenableWorker = this.f8182p;
        return listenableWorker != null && listenableWorker.c();
    }

    @Override // androidx.work.ListenableWorker
    public void d() {
        ListenableWorker listenableWorker = this.f8182p;
        if (listenableWorker == null || listenableWorker.f8142f) {
            return;
        }
        this.f8182p.g();
    }

    @Override // androidx.work.ListenableWorker
    public a e() {
        this.f8141e.f8149c.execute(new g6.a(this));
        return this.f8181o;
    }

    @Override // y5.c
    public void f(List list) {
    }
}
