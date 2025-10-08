package w5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c6.g0;
import c6.m;
import c6.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t5.a0;
import t5.b0;

/* loaded from: classes11.dex */
public class b implements u5.b {

    /* renamed from: g */
    public static final String f388966g = a0.e("CommandHandler");

    /* renamed from: d */
    public final Context f388967d;

    /* renamed from: e */
    public final Map f388968e = new HashMap();

    /* renamed from: f */
    public final Object f388969f = new Object();

    public b(Context context) {
        this.f388967d = context;
    }

    public static Intent a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public void c(Intent intent, int i16, k kVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            a0.c().a(f388966g, String.format("Handling constraints changed %s", intent), new Throwable[0]);
            e eVar = new e(this.f388967d, i16, kVar);
            List listE = ((g0) kVar.f388998h.f369966c.n()).e();
            String str = c.f388970a;
            ArrayList arrayList = (ArrayList) listE;
            Iterator it = arrayList.iterator();
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            while (it.hasNext()) {
                t5.f fVar = ((w) it.next()).f19751j;
                z16 |= fVar.f361478d;
                z17 |= fVar.f361476b;
                z18 |= fVar.f361479e;
                z19 |= fVar.f361475a != b0.NOT_REQUIRED;
                if (z16 && z17 && z18 && z19) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f8163a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = eVar.f388975a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z16).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z17).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z18).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z19);
            context.sendBroadcast(intent2);
            y5.d dVar = eVar.f388977c;
            dVar.b(listE);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                w wVar = (w) it5.next();
                String str3 = wVar.f19742a;
                if (jCurrentTimeMillis >= wVar.a() && (!wVar.b() || dVar.a(str3))) {
                    arrayList2.add(wVar);
                }
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                String str4 = ((w) it6.next()).f19742a;
                Intent intentA = a(context, str4);
                a0.c().a(e.f388974d, String.format("Creating a delay_met command for workSpec with id (%s)", str4), new Throwable[0]);
                kVar.e(new h(kVar, intentA, eVar.f388976b));
            }
            dVar.c();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            a0.c().a(f388966g, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i16)), new Throwable[0]);
            kVar.f388998h.f();
            return;
        }
        Bundle extras = intent.getExtras();
        if (!((extras == null || extras.isEmpty() || extras.get(new String[]{"KEY_WORKSPEC_ID"}[0]) == null) ? false : true)) {
            a0.c().b(f388966g, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
            String str5 = f388966g;
            a0.c().a(str5, String.format("Handling schedule work for %s", string), new Throwable[0]);
            WorkDatabase workDatabase = kVar.f388998h.f369966c;
            workDatabase.c();
            try {
                w wVarI = ((g0) workDatabase.n()).i(string);
                if (wVarI == null) {
                    a0.c().f(str5, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                } else if (wVarI.f19743b.h()) {
                    a0.c().f(str5, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                } else {
                    long jA = wVarI.a();
                    boolean zB = wVarI.b();
                    Context context2 = this.f388967d;
                    u5.w wVar2 = kVar.f388998h;
                    if (zB) {
                        a0.c().a(str5, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        a.b(context2, wVar2, string, jA);
                        Intent intent3 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                        kVar.e(new h(kVar, intent3, i16));
                    } else {
                        a0.c().a(str5, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        a.b(context2, wVar2, string, jA);
                    }
                    workDatabase.h();
                }
                return;
            } finally {
                workDatabase.f();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            Bundle extras2 = intent.getExtras();
            synchronized (this.f388969f) {
                String string2 = extras2.getString("KEY_WORKSPEC_ID");
                a0 a0VarC = a0.c();
                String str6 = f388966g;
                a0VarC.a(str6, String.format("Handing delay met for %s", string2), new Throwable[0]);
                if (((HashMap) this.f388968e).containsKey(string2)) {
                    a0.c().a(str6, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string2), new Throwable[0]);
                } else {
                    f fVar2 = new f(this.f388967d, i16, string2, kVar);
                    ((HashMap) this.f388968e).put(string2, fVar2);
                    fVar2.c();
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                a0.c().f(f388966g, String.format("Ignoring intent %s", intent), new Throwable[0]);
                return;
            }
            Bundle extras3 = intent.getExtras();
            String string3 = extras3.getString("KEY_WORKSPEC_ID");
            boolean z26 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
            a0.c().a(f388966g, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i16)), new Throwable[0]);
            d(string3, z26);
            return;
        }
        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
        a0.c().a(f388966g, String.format("Handing stopWork work for %s", string4), new Throwable[0]);
        kVar.f388998h.h(string4);
        String str7 = a.f388965a;
        m mVar = (m) kVar.f388998h.f369966c.k();
        c6.i iVarA = mVar.a(string4);
        if (iVarA != null) {
            a.a(this.f388967d, string4, iVarA.f19726b);
            a0.c().a(a.f388965a, String.format("Removing SystemIdInfo for workSpecId (%s)", string4), new Throwable[0]);
            mVar.b(string4);
        }
        kVar.d(string4, false);
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        synchronized (this.f388969f) {
            u5.b bVar = (u5.b) ((HashMap) this.f388968e).remove(str);
            if (bVar != null) {
                bVar.d(str, z16);
            }
        }
    }
}
