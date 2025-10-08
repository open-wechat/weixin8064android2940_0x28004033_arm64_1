package s3;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import androidx.core.app.JobIntentService;

/* loaded from: classes11.dex */
public final class x extends JobServiceEngine implements s {

    /* renamed from: a, reason: collision with root package name */
    public final JobIntentService f351664a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f351665b;

    /* renamed from: c, reason: collision with root package name */
    public JobParameters f351666c;

    public x(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f351665b = new Object();
        this.f351664a = jobIntentService;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStartJob(JobParameters jobParameters) {
        this.f351666c = jobParameters;
        this.f351664a.a(false);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStopJob(JobParameters jobParameters) {
        r rVar = this.f351664a.f6701f;
        if (rVar != null) {
            rVar.cancel(false);
        }
        synchronized (this.f351665b) {
            this.f351666c = null;
        }
        return true;
    }
}
