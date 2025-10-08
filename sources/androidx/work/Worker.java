package androidx.work;

import android.content.Context;
import e6.m;
import ma.a;
import t5.u0;
import t5.y;

/* loaded from: classes11.dex */
public abstract class Worker extends ListenableWorker {

    /* renamed from: i, reason: collision with root package name */
    public m f8146i;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    public final a e() {
        this.f8146i = new m();
        this.f8141e.f8149c.execute(new u0(this));
        return this.f8146i;
    }

    public abstract y h();
}
