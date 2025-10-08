package s3;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* loaded from: classes11.dex */
public final class w implements v {

    /* renamed from: a, reason: collision with root package name */
    public final JobWorkItem f351662a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f351663b;

    public w(x xVar, JobWorkItem jobWorkItem) {
        this.f351663b = xVar;
        this.f351662a = jobWorkItem;
    }

    @Override // s3.v
    public void complete() {
        synchronized (this.f351663b.f351665b) {
            JobParameters jobParameters = this.f351663b.f351666c;
            if (jobParameters != null) {
                jobParameters.completeWork(this.f351662a);
            }
        }
    }

    @Override // s3.v
    public Intent getIntent() {
        return this.f351662a.getIntent();
    }
}
