package com.tencent.mm.booter;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.os.Handler;

/* loaded from: classes11.dex */
public class KeepAliveService extends JobService {

    /* renamed from: d, reason: collision with root package name */
    public static final long f60343d;

    static {
        if (eo.h.c(23)) {
            f60343d = 590000L;
        } else {
            f60343d = 50000L;
        }
    }

    public static boolean a() {
        JobInfo.Builder builder;
        JobScheduler jobScheduler;
        if (!rg0.m.w().getBoolean("keepaliveserviceswitch", false)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "scheduleCoreScheduleJob(), time = %d", Long.valueOf(f60343d));
        try {
            builder = new JobInfo.Builder(1, new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) KeepAliveService.class));
            builder.setMinimumLatency(0L);
            builder.setOverrideDeadline(10L);
            builder.setRequiredNetworkType(1);
            builder.setRequiresDeviceIdle(false);
            builder.setRequiresCharging(false);
            jobScheduler = (JobScheduler) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("jobscheduler");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.KeepAliveService", "scheduleKeepAliveJob() Exception:%s" + e16.getMessage(), null);
        }
        if (jobScheduler == null) {
            throw new Exception("Can not get JOB_SCHEDULER_SERVICE");
        }
        int iSchedule = jobScheduler.schedule(builder.build());
        if (iSchedule == 1) {
            return true;
        }
        throw new Exception("scheduleCoreScheduleJob fail, result = " + iSchedule);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "onStartJob()", null);
        if (com.tencent.mm.network.u2.c() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "onStarJob() MMPushCore.getAutoAuth() == null", null);
            n.a(com.tencent.mm.sdk.platformtools.a3.f181960a, "jobservice", true);
        }
        new Handler().postDelayed(new a0(this, jobParameters), f60343d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "onReceive() delay publish PushKeepAliveEvent", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        b0 b0Var = new b0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(b0Var, 60000L, false);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeepAliveService", "onStopJob()", null);
        return false;
    }
}
