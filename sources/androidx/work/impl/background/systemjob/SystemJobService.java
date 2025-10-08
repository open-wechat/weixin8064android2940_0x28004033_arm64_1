package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import t5.a0;
import t5.x0;
import u5.b;
import u5.e;
import u5.w;

/* loaded from: classes11.dex */
public class SystemJobService extends JobService implements b {

    /* renamed from: f, reason: collision with root package name */
    public static final String f8168f = a0.e("SystemJobService");

    /* renamed from: d, reason: collision with root package name */
    public w f8169d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f8170e = new HashMap();

    @Override // u5.b
    public void d(String str, boolean z16) {
        JobParameters jobParameters;
        a0.c().a(f8168f, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f8170e) {
            jobParameters = (JobParameters) ((HashMap) this.f8170e).remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z16);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            w wVarC = w.c(getApplicationContext());
            this.f8169d = wVarC;
            wVarC.f369969f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            a0.c().f(f8168f, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        w wVar = this.f8169d;
        if (wVar != null) {
            e eVar = wVar.f369969f;
            synchronized (eVar.f369937q) {
                ((ArrayList) eVar.f369936p).remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras;
        if (this.f8169d == null) {
            a0.c().a(f8168f, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            a0.c().b(f8168f, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f8170e) {
            if (((HashMap) this.f8170e).containsKey(string)) {
                a0.c().a(f8168f, String.format("Job is already being executed by SystemJobService: %s", string), new Throwable[0]);
                return false;
            }
            a0.c().a(f8168f, String.format("onStartJob for %s", string), new Throwable[0]);
            ((HashMap) this.f8170e).put(string, jobParameters);
            int i16 = Build.VERSION.SDK_INT;
            x0 x0Var = new x0();
            if (jobParameters.getTriggeredContentUris() != null) {
                Arrays.asList(jobParameters.getTriggeredContentUris());
            }
            if (jobParameters.getTriggeredContentAuthorities() != null) {
                Arrays.asList(jobParameters.getTriggeredContentAuthorities());
            }
            if (i16 >= 28) {
                jobParameters.getNetwork();
            }
            this.f8169d.g(string, x0Var);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        PersistableBundle extras;
        if (this.f8169d == null) {
            a0.c().a(f8168f, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            a0.c().b(f8168f, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        a0.c().a(f8168f, String.format("onStopJob for %s", string), new Throwable[0]);
        synchronized (this.f8170e) {
            ((HashMap) this.f8170e).remove(string);
        }
        this.f8169d.h(string);
        e eVar = this.f8169d.f369969f;
        synchronized (eVar.f369937q) {
            zContains = ((HashSet) eVar.f369935o).contains(string);
        }
        return !zContains;
    }
}
