package x5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import c6.e;
import c6.g0;
import c6.h;
import c6.i;
import c6.m;
import d6.g;
import e5.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import t5.a0;
import t5.b0;
import t5.k0;
import t5.q0;
import u5.f;
import u5.w;

/* loaded from: classes11.dex */
public class b implements f {

    /* renamed from: h */
    public static final String f419996h = a0.e("SystemJobScheduler");

    /* renamed from: d */
    public final Context f419997d;

    /* renamed from: e */
    public final JobScheduler f419998e;

    /* renamed from: f */
    public final w f419999f;

    /* renamed from: g */
    public final a f420000g;

    public b(Context context, w wVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        a aVar = new a(context);
        this.f419997d = context;
        this.f419999f = wVar;
        this.f419998e = jobScheduler;
        this.f420000g = aVar;
    }

    public static void a(JobScheduler jobScheduler, int i16) {
        try {
            jobScheduler.cancel(i16);
        } catch (Throwable th6) {
            a0.c().b(f419996h, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i16)), th6);
        }
    }

    public static List d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th6) {
            a0.c().b(f419996h, "getAllPendingJobs() is not reliable on this device.", th6);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0037  */
    @Override // u5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r9) {
        /*
            r8 = this;
            android.content.Context r0 = r8.f419997d
            android.app.job.JobScheduler r1 = r8.f419998e
            java.util.List r0 = d(r0, r1)
            r2 = 0
            if (r0 != 0) goto Lc
            goto L4b
        Lc:
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 2
            r3.<init>(r4)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r0.next()
            android.app.job.JobInfo r4 = (android.app.job.JobInfo) r4
            java.lang.String r5 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r6 = r4.getExtras()
            if (r6 == 0) goto L37
            boolean r7 = r6.containsKey(r5)     // Catch: java.lang.NullPointerException -> L37
            if (r7 == 0) goto L37
            java.lang.String r5 = r6.getString(r5)     // Catch: java.lang.NullPointerException -> L37
            goto L38
        L37:
            r5 = r2
        L38:
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L18
            int r4 = r4.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            goto L18
        L4a:
            r2 = r3
        L4b:
            if (r2 == 0) goto L78
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L78
            java.util.Iterator r0 = r2.iterator()
        L57:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            a(r1, r2)
            goto L57
        L6b:
            u5.w r0 = r8.f419999f
            androidx.work.impl.WorkDatabase r0 = r0.f369966c
            c6.j r0 = r0.k()
            c6.m r0 = (c6.m) r0
            r0.b(r9)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.b.b(java.lang.String):void");
    }

    @Override // u5.f
    public boolean c() {
        return true;
    }

    @Override // u5.f
    public void e(c6.w... wVarArr) {
        int i16;
        int i17;
        w wVar = this.f419999f;
        WorkDatabase workDatabase = wVar.f369966c;
        int length = wVarArr.length;
        int i18 = 0;
        int i19 = 0;
        while (i19 < length) {
            c6.w wVar2 = wVarArr[i19];
            workDatabase.c();
            try {
                c6.w wVarI = ((g0) workDatabase.n()).i(wVar2.f19742a);
                String str = f419996h;
                if (wVarI == null) {
                    a0.c().f(str, "Skipping scheduling " + wVar2.f19742a + " because it's no longer in the DB", new Throwable[i18]);
                    workDatabase.h();
                } else if (wVarI.f19743b != q0.ENQUEUED) {
                    a0.c().f(str, "Skipping scheduling " + wVar2.f19742a + " because it is no longer enqueued", new Throwable[i18]);
                    workDatabase.h();
                } else {
                    i iVarA = ((m) workDatabase.k()).a(wVar2.f19742a);
                    if (iVarA != null) {
                        i17 = iVarA.f19726b;
                        i16 = i19;
                    } else {
                        wVar.f369965b.getClass();
                        int i26 = wVar.f369965b.f361471g;
                        synchronized (g.class) {
                            workDatabase.c();
                            try {
                                Long lA = ((h) workDatabase.j()).a("next_job_scheduler_id");
                                int iIntValue = lA != null ? lA.intValue() : i18;
                                i16 = i19;
                                ((h) workDatabase.j()).b(new e("next_job_scheduler_id", iIntValue == Integer.MAX_VALUE ? i18 : iIntValue + 1));
                                workDatabase.h();
                                if (iIntValue < 0 || iIntValue > i26) {
                                    ((h) workDatabase.j()).b(new e("next_job_scheduler_id", 1));
                                    i17 = 0;
                                } else {
                                    i17 = iIntValue;
                                }
                            } finally {
                            }
                        }
                    }
                    if (iVarA == null) {
                        i iVar = new i(wVar2.f19742a, i17);
                        m mVar = (m) wVar.f369966c.k();
                        q qVar = mVar.f19729a;
                        qVar.b();
                        qVar.c();
                        try {
                            mVar.f19730b.e(iVar);
                            qVar.h();
                            qVar.f();
                        } catch (Throwable th6) {
                            qVar.f();
                            throw th6;
                        }
                    }
                    f(wVar2, i17);
                    workDatabase.h();
                    workDatabase.f();
                    i19 = i16 + 1;
                    i18 = 0;
                }
                i16 = i19;
                workDatabase.f();
                i19 = i16 + 1;
                i18 = 0;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(c6.w wVar, int i16) {
        int i17;
        JobScheduler jobScheduler = this.f419998e;
        a aVar = this.f420000g;
        aVar.getClass();
        t5.f fVar = wVar.f19751j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", wVar.f19742a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", wVar.c());
        JobInfo.Builder extras = new JobInfo.Builder(i16, aVar.f419995a).setRequiresCharging(fVar.f361476b).setRequiresDeviceIdle(fVar.f361477c).setExtras(persistableBundle);
        b0 b0Var = fVar.f361475a;
        int i18 = Build.VERSION.SDK_INT;
        if (i18 < 30 || b0Var != b0.TEMPORARILY_UNMETERED) {
            int iOrdinal = b0Var.ordinal();
            if (iOrdinal == 0) {
                i17 = 0;
            } else if (iOrdinal != 1) {
                i17 = 2;
                if (iOrdinal != 2) {
                    i17 = 3;
                    if (iOrdinal != 3) {
                        i17 = 4;
                        if (iOrdinal != 4 || i18 < 26) {
                            a0.c().a(a.f419994b, String.format("API version too low. Cannot convert network type value %s", b0Var), new Throwable[0]);
                            i17 = 1;
                        }
                    }
                }
            } else {
                i17 = 1;
            }
            extras.setRequiredNetworkType(i17);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!fVar.f361477c) {
            extras.setBackoffCriteria(wVar.f19754m, wVar.f19753l == t5.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(wVar.a() - System.currentTimeMillis(), 0L);
        if (i18 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!wVar.f19758q) {
            extras.setImportantWhileForeground(true);
        }
        if ((((HashSet) fVar.f361482h.f361486a).size() > 0) != false) {
            Iterator it = ((HashSet) fVar.f361482h.f361486a).iterator();
            while (it.hasNext()) {
                t5.g gVar = (t5.g) it.next();
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(gVar.f361484a, gVar.f361485b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(fVar.f361480f);
            extras.setTriggerContentMaxDelay(fVar.f361481g);
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(fVar.f361478d);
            extras.setRequiresStorageNotLow(fVar.f361479e);
        }
        boolean z16 = wVar.f19752k > 0;
        boolean z17 = jMax > 0;
        if (c4.b.b() && wVar.f19758q && !z16 && !z17) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        String str = f419996h;
        a0.c().a(str, String.format("Scheduling work ID %s Job ID %s", wVar.f19742a, Integer.valueOf(i16)), new Throwable[0]);
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                a0.c().f(str, String.format("Unable to schedule work ID %s", wVar.f19742a), new Throwable[0]);
                if (wVar.f19758q && wVar.f19759r == k0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    wVar.f19758q = false;
                    a0.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", wVar.f19742a), new Throwable[0]);
                    f(wVar, i16);
                }
            }
        } catch (IllegalStateException e16) {
            List listD = d(this.f419997d, jobScheduler);
            int size = listD != null ? ((ArrayList) listD).size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            w wVar2 = this.f419999f;
            String str2 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(((ArrayList) ((g0) wVar2.f369966c.n()).e()).size()), Integer.valueOf(wVar2.f369965b.f361472h));
            a0.c().b(str, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e16);
        } catch (Throwable th6) {
            a0.c().b(str, String.format("Unable to schedule %s", wVar), th6);
        }
    }
}
