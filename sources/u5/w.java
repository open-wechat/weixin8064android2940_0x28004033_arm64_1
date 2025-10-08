package u5;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.res.Resources;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import c6.g0;
import com.tencent.mm.R;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import t5.j0;
import t5.r0;
import t5.x0;

/* loaded from: classes11.dex */
public class w extends r0 {

    /* renamed from: j */
    public static w f369961j;

    /* renamed from: k */
    public static w f369962k;

    /* renamed from: l */
    public static final Object f369963l;

    /* renamed from: a */
    public Context f369964a;

    /* renamed from: b */
    public t5.d f369965b;

    /* renamed from: c */
    public WorkDatabase f369966c;

    /* renamed from: d */
    public f6.a f369967d;

    /* renamed from: e */
    public List f369968e;

    /* renamed from: f */
    public e f369969f;

    /* renamed from: g */
    public d6.i f369970g;

    /* renamed from: h */
    public boolean f369971h;

    /* renamed from: i */
    public BroadcastReceiver.PendingResult f369972i;

    static {
        t5.a0.e("WorkManagerImpl");
        f369961j = null;
        f369962k = null;
        f369963l = new Object();
    }

    public w(Context context, t5.d dVar, f6.a aVar) throws Resources.NotFoundException {
        e5.m mVar;
        Executor executor;
        String str;
        boolean z16 = context.getResources().getBoolean(R.bool.f);
        Context applicationContext = context.getApplicationContext();
        d6.l lVar = ((f6.c) aVar).f226058a;
        int i16 = WorkDatabase.f8154k;
        if (z16) {
            mVar = new e5.m(applicationContext, WorkDatabase.class, null);
            mVar.f218604h = true;
        } else {
            String str2 = u.f369958a;
            mVar = new e5.m(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            mVar.f218603g = new i(applicationContext);
        }
        mVar.f218601e = lVar;
        j jVar = new j();
        if (mVar.f218600d == null) {
            mVar.f218600d = new ArrayList();
        }
        mVar.f218600d.add(jVar);
        mVar.a(t.f369951a);
        mVar.a(new r(applicationContext, 2, 3));
        mVar.a(t.f369952b);
        mVar.a(t.f369953c);
        mVar.a(new r(applicationContext, 5, 6));
        mVar.a(t.f369954d);
        mVar.a(t.f369955e);
        mVar.a(t.f369956f);
        mVar.a(new s(applicationContext));
        mVar.a(new r(applicationContext, 10, 11));
        mVar.a(t.f369957g);
        mVar.f218605i = false;
        mVar.f218606j = true;
        Context context2 = mVar.f218599c;
        if (context2 == null) {
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }
        Class cls = mVar.f218597a;
        if (cls == null) {
            throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
        }
        Executor executor2 = mVar.f218601e;
        if (executor2 == null && mVar.f218602f == null) {
            Executor executor3 = m0.b.f301583c;
            mVar.f218602f = executor3;
            mVar.f218601e = executor3;
        } else if (executor2 != null && mVar.f218602f == null) {
            mVar.f218602f = executor2;
        } else if (executor2 == null && (executor = mVar.f218602f) != null) {
            mVar.f218601e = executor;
        }
        if (mVar.f218603g == null) {
            mVar.f218603g = new j5.g();
        }
        String str3 = mVar.f218598b;
        i5.e eVar = mVar.f218603g;
        e5.p pVar = mVar.f218607k;
        ArrayList arrayList = mVar.f218600d;
        boolean z17 = mVar.f218604h;
        ActivityManager activityManager = (ActivityManager) context2.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        e5.o oVar = e5.o.WRITE_AHEAD_LOGGING;
        e5.o oVar2 = (activityManager == null || activityManager.isLowRamDevice()) ? e5.o.TRUNCATE : oVar;
        Executor executor4 = mVar.f218601e;
        e5.a aVar2 = new e5.a(context2, str3, eVar, pVar, arrayList, z17, oVar2, executor4, mVar.f218602f, false, mVar.f218605i, mVar.f218606j, null, null, null);
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        String str4 = (name.isEmpty() ? canonicalName : canonicalName.substring(name.length() + 1)).replace('.', '_') + "_Impl";
        try {
            if (name.isEmpty()) {
                str = str4;
            } else {
                str = name + "." + str4;
            }
            e5.q qVar = (e5.q) Class.forName(str).newInstance();
            i5.f fVarE = qVar.e(aVar2);
            qVar.f218615c = fVarE;
            if (fVarE instanceof e5.v) {
                ((e5.v) fVarE).getClass();
            }
            boolean z18 = oVar2 == oVar;
            fVarE.setWriteAheadLoggingEnabled(z18);
            qVar.f218619g = arrayList;
            qVar.f218614b = executor4;
            new ArrayDeque();
            qVar.f218617e = z17;
            qVar.f218618f = z18;
            WorkDatabase workDatabase = (WorkDatabase) qVar;
            Context applicationContext2 = context.getApplicationContext();
            t5.z zVar = new t5.z(dVar.f361470f);
            synchronized (t5.a0.class) {
                t5.a0.f361453a = zVar;
            }
            String str5 = g.f369938a;
            x5.b bVar = new x5.b(applicationContext2, this);
            d6.h.a(applicationContext2, SystemJobService.class, true);
            t5.a0.c().a(g.f369938a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            List listAsList = Arrays.asList(bVar, new v5.c(applicationContext2, dVar, aVar, this));
            e eVar2 = new e(context, dVar, aVar, workDatabase, listAsList);
            Context applicationContext3 = context.getApplicationContext();
            this.f369964a = applicationContext3;
            this.f369965b = dVar;
            this.f369967d = aVar;
            this.f369966c = workDatabase;
            this.f369968e = listAsList;
            this.f369969f = eVar2;
            this.f369970g = new d6.i(workDatabase);
            this.f369971h = false;
            if (applicationContext3.isDeviceProtectedStorage()) {
                throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
            }
            ((f6.c) this.f369967d).a(new d6.f(applicationContext3, this));
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("cannot find implementation for " + cls.getCanonicalName() + ". " + str4 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor" + cls.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
        }
    }

    public static w c(Context context) {
        w wVar;
        Object obj = f369963l;
        synchronized (obj) {
            synchronized (obj) {
                wVar = f369961j;
                if (wVar == null) {
                    wVar = f369962k;
                }
            }
            return wVar;
        }
        if (wVar != null) {
            return wVar;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public static void d(Context context, t5.d dVar) {
        synchronized (f369963l) {
            w wVar = f369961j;
            if (wVar != null && f369962k != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (wVar == null) {
                Context applicationContext = context.getApplicationContext();
                if (f369962k == null) {
                    f369962k = new w(applicationContext, dVar, new f6.c(dVar.f361466b));
                }
                f369961j = f369962k;
            }
        }
    }

    public j0 b(String str) {
        d6.b bVar = new d6.b(this, str);
        ((f6.c) this.f369967d).a(bVar);
        return bVar.f208235d;
    }

    public void e() {
        synchronized (f369963l) {
            this.f369971h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f369972i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f369972i = null;
            }
        }
    }

    public void f() {
        List listD;
        Context context = this.f369964a;
        String str = x5.b.f419996h;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (listD = x5.b.d(context, jobScheduler)) != null) {
            ArrayList arrayList = (ArrayList) listD;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    x5.b.a(jobScheduler, ((JobInfo) it.next()).getId());
                }
            }
        }
        g0 g0Var = (g0) this.f369966c.n();
        e5.q qVar = g0Var.f19712a;
        qVar.b();
        e5.w wVar = g0Var.f19720i;
        i5.i iVarA = wVar.a();
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
            g.a(this.f369965b, this.f369966c, this.f369968e);
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }

    public void g(String str, x0 x0Var) {
        ((f6.c) this.f369967d).a(new d6.m(this, str, x0Var));
    }

    public void h(String str) {
        ((f6.c) this.f369967d).a(new d6.n(this, str, false));
    }
}
