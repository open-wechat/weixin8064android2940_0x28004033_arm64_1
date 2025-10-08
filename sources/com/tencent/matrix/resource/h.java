package com.tencent.matrix.resource;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* loaded from: classes11.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final JobWorkItem f34361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f34362b;

    public h(i iVar, JobWorkItem jobWorkItem) {
        this.f34362b = iVar;
        this.f34361a = jobWorkItem;
    }

    @Override // com.tencent.matrix.resource.g
    public void complete() {
        synchronized (this.f34362b.f34364b) {
            JobParameters jobParameters = this.f34362b.f34365c;
            if (jobParameters != null) {
                jobParameters.completeWork(this.f34361a);
            }
        }
    }

    @Override // com.tencent.matrix.resource.g
    public Intent getIntent() {
        return this.f34361a.getIntent();
    }
}
