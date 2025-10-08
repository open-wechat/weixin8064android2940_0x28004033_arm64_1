package com.tencent.mm.booter;

import android.app.job.JobParameters;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JobParameters f60385d;

    /* renamed from: e */
    public final /* synthetic */ KeepAliveService f60386e;

    public a0(KeepAliveService keepAliveService, JobParameters jobParameters) {
        this.f60386e = keepAliveService;
        this.f60385d = jobParameters;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "onStartJob() delay", null);
        KeepAliveService.a();
        try {
            this.f60386e.jobFinished(this.f60385d, false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.KeepAliveService", "onStartJob() jobFinished() Exception=%s", e16.getMessage());
        }
    }
}
