package com.tencent.matrix.resource;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;

/* loaded from: classes11.dex */
public final class i extends JobServiceEngine implements d {

    /* renamed from: a, reason: collision with root package name */
    public final MatrixJobIntentService f34363a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f34364b;

    /* renamed from: c, reason: collision with root package name */
    public JobParameters f34365c;

    public i(MatrixJobIntentService matrixJobIntentService) {
        super(matrixJobIntentService);
        this.f34364b = new Object();
        this.f34363a = matrixJobIntentService;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStartJob(JobParameters jobParameters) {
        synchronized (this.f34364b) {
            this.f34365c = jobParameters;
        }
        this.f34363a.b(false);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStopJob(JobParameters jobParameters) {
        c cVar = this.f34363a.f34343f;
        if (cVar != null) {
            cVar.cancel(false);
        }
        synchronized (this.f34364b) {
            this.f34365c = null;
        }
        return true;
    }
}
