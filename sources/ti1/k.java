package ti1;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.ContactsContract;
import com.tencent.mm.booter.TrafficStatsReceiver;
import com.tencent.mm.modelstat.WatchDogPushReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class k implements co4.m {

    /* renamed from: d, reason: collision with root package name */
    public qu0.b f364704d;

    /* renamed from: e, reason: collision with root package name */
    public WatchDogPushReceiver f364705e;

    /* renamed from: f, reason: collision with root package name */
    public TrafficStatsReceiver f364706f;

    @Override // co4.m
    public void c(Service service) {
        if (this.f364704d != null) {
            service.getContentResolver().unregisterContentObserver(this.f364704d);
            this.f364704d = null;
        }
        service.unregisterReceiver(this.f364705e);
        service.unregisterReceiver(this.f364706f);
        this.f364706f.getClass();
        Intent intent = new Intent("com.tencent.mm.TrafficStatsReceiver");
        int iA = eo.g0.a(268435456);
        m2.j("MicroMsg.AlarmHelper", "cancel(requestCode:%s intent:%s flags:%s)", 111, intent, Integer.valueOf(iA));
        AlarmManager alarmManager = (AlarmManager) service.getSystemService("alarm");
        if (alarmManager == null) {
            m2.e("MicroMsg.AlarmHelper", "cancel(requestCode:%s): am == null", 111);
            return;
        }
        PendingIntent pendingIntentB = qj.b.b(service, 111, intent, iA, true);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(pendingIntentB);
            Collections.reverse(arrayList);
            ie0.a.d(alarmManager, arrayList.toArray(), "com/tencent/mm/alarm/AlarmHelper", "cancel", "(Landroid/content/Context;ILandroid/content/Intent;IZ)V", "android/app/AlarmManager_EXEC_", "cancel", "(Landroid/app/PendingIntent;)V");
            alarmManager.cancel((PendingIntent) arrayList.get(0));
            ie0.a.f(alarmManager, "com/tencent/mm/alarm/AlarmHelper", "cancel", "(Landroid/content/Context;ILandroid/content/Intent;IZ)V", "android/app/AlarmManager_EXEC_", "cancel", "(Landroid/app/PendingIntent;)V");
        } catch (Exception e16) {
            m2.e("MicroMsg.AlarmHelper", "cancel Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            qj.a aVar = qj.b.f337579a;
            if (aVar != null) {
                ((com.tencent.mm.feature.performance.a) aVar).b(111, 2, qj.b.c());
            }
        }
    }

    @Override // co4.m
    public void h(Service service) {
        Uri uri;
        boolean zD = Build.VERSION.SDK_INT < 26;
        if (!zD) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context applicationContext = service.getApplicationContext();
            ((g70.f) jVar).getClass();
            zD = pp4.u.d(applicationContext, "android.permission.READ_CONTACTS", true);
        }
        if (zD) {
            try {
                this.f364704d = new qu0.b(service);
                ContentResolver contentResolver = service.getContentResolver();
                try {
                    uri = ContactsContract.Contacts.CONTENT_URI;
                } catch (Exception unused) {
                    uri = null;
                }
                contentResolver.registerContentObserver(uri, true, this.f364704d);
            } catch (Exception e16) {
                this.f364704d = null;
                m2.e("MicroMsg.CoreService", "onCreate registerContentObserver() Exception = %s", e16.getMessage());
            }
        }
        this.f364705e = new WatchDogPushReceiver();
        if (eo.h.a(33)) {
            service.registerReceiver(this.f364705e, new IntentFilter("com.tencent.mm.WatchDogPushReceiver"));
        } else {
            service.registerReceiver(this.f364705e, new IntentFilter("com.tencent.mm.WatchDogPushReceiver"), 4);
        }
        this.f364706f = new TrafficStatsReceiver();
        if (eo.h.a(33)) {
            service.registerReceiver(this.f364706f, new IntentFilter("com.tencent.mm.TrafficStatsReceiver"));
        } else {
            service.registerReceiver(this.f364706f, new IntentFilter("com.tencent.mm.TrafficStatsReceiver"), 4);
        }
        this.f364706f.getClass();
        qj.b.e(service, 111, 3, SystemClock.elapsedRealtime(), 300000L, new Intent("com.tencent.mm.TrafficStatsReceiver"), eo.g0.a(268435456));
        m2.j("MicroMsg.TrafficStats", "Register alarm, interval: %d ms", 300000L);
    }
}
