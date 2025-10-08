package com.tencent.matrix.resource;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public final class j extends k {

    /* renamed from: d, reason: collision with root package name */
    public final JobInfo f34366d;

    /* renamed from: e, reason: collision with root package name */
    public final JobScheduler f34367e;

    public j(Context context, ComponentName componentName, int i16) {
        super(componentName);
        b(i16);
        this.f34366d = new JobInfo.Builder(i16, componentName).setOverrideDeadline(0L).build();
        this.f34367e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // com.tencent.matrix.resource.k
    public void a(Intent intent) {
        this.f34367e.enqueue(this.f34366d, new JobWorkItem(intent));
    }
}
