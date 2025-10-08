package d6;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.text.TextUtils;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.TimeUnit;
import t5.a0;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    public static final String f208239g = a0.e("ForceStopRunnable");

    /* renamed from: h, reason: collision with root package name */
    public static final long f208240h = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: d, reason: collision with root package name */
    public final Context f208241d;

    /* renamed from: e, reason: collision with root package name */
    public final u5.w f208242e;

    /* renamed from: f, reason: collision with root package name */
    public int f208243f = 0;

    public f(Context context, u5.w wVar) {
        this.f208241d = context.getApplicationContext();
        this.f208242e = wVar;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i16 = c4.b.b() ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i16);
        long jCurrentTimeMillis = System.currentTimeMillis() + f208240h;
        if (alarmManager != null) {
            je0.a aVar = new je0.a();
            aVar.c(broadcast);
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Long.valueOf(jCurrentTimeMillis));
            aVar.c(0);
            ie0.a.d(alarmManager, aVar.b(), "androidx/work/impl/utils/ForceStopRunnable", "setAlarm", "(Landroid/content/Context;)V", "android/app/AlarmManager_EXEC_", "setExact", "(IJLandroid/app/PendingIntent;)V");
            int iIntValue = ((Integer) aVar.a(0)).intValue();
            je0.c.f279565a.set(aVar);
            alarmManager.setExact(iIntValue, ((Long) aVar.a(1)).longValue(), (PendingIntent) je0.c.a().a(2));
            ie0.a.f(alarmManager, "androidx/work/impl/utils/ForceStopRunnable", "setAlarm", "(Landroid/content/Context;)V", "android/app/AlarmManager_EXEC_", "setExact", "(IJLandroid/app/PendingIntent;)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.f.a():void");
    }

    public boolean b() {
        t5.d dVar = this.f208242e.f369965b;
        dVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f208239g;
        if (zIsEmpty) {
            a0.c().a(str, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zA = j.a(this.f208241d, dVar);
        a0.c().a(str, String.format("Is default app process = %s", Boolean.valueOf(zA)), new Throwable[0]);
        return zA;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = f208239g;
        u5.w wVar = this.f208242e;
        try {
            if (!b()) {
                return;
            }
            while (true) {
                u5.u.a(this.f208241d);
                a0.c().a(str, "Performing cleanup operations.", new Throwable[0]);
                try {
                    a();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e16) {
                    int i16 = this.f208243f + 1;
                    this.f208243f = i16;
                    if (i16 >= 3) {
                        a0.c().b(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e16);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e16);
                        wVar.f369965b.getClass();
                        throw illegalStateException;
                    }
                    a0.c().a(str, String.format("Retrying after %s", Long.valueOf(i16 * 300)), e16);
                    try {
                        Thread.sleep(this.f208243f * 300);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } finally {
            wVar.e();
        }
    }
}
