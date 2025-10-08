package w5;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import c6.m;
import e5.q;
import java.util.ArrayList;
import java.util.Collections;
import t5.a0;
import u5.w;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f388965a = a0.e("Alarms");

    public static void a(Context context, String str, int i16) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i16, b.a(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        a0.c().a(f388965a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i16)), new Throwable[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(service);
        Collections.reverse(arrayList);
        ie0.a.d(alarmManager, arrayList.toArray(), "androidx/work/impl/background/systemalarm/Alarms", "cancelExactAlarm", "(Landroid/content/Context;Ljava/lang/String;I)V", "android/app/AlarmManager_EXEC_", "cancel", "(Landroid/app/PendingIntent;)V");
        alarmManager.cancel((PendingIntent) arrayList.get(0));
        ie0.a.f(alarmManager, "androidx/work/impl/background/systemalarm/Alarms", "cancelExactAlarm", "(Landroid/content/Context;Ljava/lang/String;I)V", "android/app/AlarmManager_EXEC_", "cancel", "(Landroid/app/PendingIntent;)V");
    }

    public static void b(Context context, w wVar, String str, long j16) {
        int iIntValue;
        WorkDatabase workDatabase = wVar.f369966c;
        m mVar = (m) workDatabase.k();
        c6.i iVarA = mVar.a(str);
        if (iVarA != null) {
            a(context, str, iVarA.f19726b);
            c(context, str, iVarA.f19726b, j16);
            return;
        }
        synchronized (d6.g.class) {
            workDatabase.c();
            try {
                Long lA = ((c6.h) workDatabase.j()).a("next_alarm_manager_id");
                int i16 = 0;
                iIntValue = lA != null ? lA.intValue() : 0;
                if (iIntValue != Integer.MAX_VALUE) {
                    i16 = iIntValue + 1;
                }
                ((c6.h) workDatabase.j()).b(new c6.e("next_alarm_manager_id", i16));
                workDatabase.h();
            } finally {
                workDatabase.f();
            }
        }
        c6.i iVar = new c6.i(str, iIntValue);
        q qVar = mVar.f19729a;
        qVar.b();
        qVar.c();
        try {
            mVar.f19730b.e(iVar);
            qVar.h();
            qVar.f();
            c(context, str, iIntValue, j16);
        } catch (Throwable th6) {
            qVar.f();
            throw th6;
        }
    }

    public static void c(Context context, String str, int i16, long j16) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i16, b.a(context, str), 201326592);
        if (alarmManager != null) {
            je0.a aVar = new je0.a();
            aVar.c(service);
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Long.valueOf(j16));
            aVar.c(0);
            ie0.a.d(alarmManager, aVar.b(), "androidx/work/impl/background/systemalarm/Alarms", "setExactAlarm", "(Landroid/content/Context;Ljava/lang/String;IJ)V", "android/app/AlarmManager_EXEC_", "setExact", "(IJLandroid/app/PendingIntent;)V");
            int iIntValue = ((Integer) aVar.a(0)).intValue();
            je0.c.f279565a.set(aVar);
            alarmManager.setExact(iIntValue, ((Long) aVar.a(1)).longValue(), (PendingIntent) je0.c.a().a(2));
            ie0.a.f(alarmManager, "androidx/work/impl/background/systemalarm/Alarms", "setExactAlarm", "(Landroid/content/Context;Ljava/lang/String;IJ)V", "android/app/AlarmManager_EXEC_", "setExact", "(IJLandroid/app/PendingIntent;)V");
        }
    }
}
