package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import c6.g0;
import c6.i;
import c6.i0;
import c6.j;
import c6.k0;
import c6.l0;
import c6.m;
import c6.o;
import c6.q;
import c6.w;
import c6.x;
import e5.u;
import g5.a;
import g5.b;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import t5.a0;
import t5.f;
import t5.y;

/* loaded from: classes11.dex */
public class DiagnosticsWorker extends Worker {

    /* renamed from: m, reason: collision with root package name */
    public static final String f8183m = a0.e("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String i(o oVar, i0 i0Var, j jVar, List list) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            i iVarA = ((m) jVar).a(wVar.f19742a);
            Integer numValueOf = iVarA != null ? Integer.valueOf(iVarA.f19726b) : null;
            String str = wVar.f19742a;
            q qVar = (q) oVar;
            qVar.getClass();
            u uVarC = u.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
            if (str == null) {
                uVarC.bindNull(1);
            } else {
                uVarC.bindString(1, str);
            }
            e5.q qVar2 = qVar.f19734a;
            qVar2.b();
            Cursor cursorA = b.a(qVar2, uVarC, false, null);
            try {
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    arrayList.add(cursorA.getString(0));
                }
                cursorA.close();
                uVarC.f();
                sb6.append(String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", wVar.f19742a, wVar.f19744c, numValueOf, wVar.f19743b.name(), TextUtils.join(",", arrayList), TextUtils.join(",", ((k0) i0Var).a(wVar.f19742a))));
            } catch (Throwable th6) {
                cursorA.close();
                uVarC.f();
                throw th6;
            }
        }
        return sb6.toString();
    }

    @Override // androidx.work.Worker
    public y h() throws Throwable {
        u uVar;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iA13;
        int iA14;
        j jVar;
        o oVar;
        i0 i0Var;
        int i16;
        WorkDatabase workDatabase = u5.w.c(this.f8140d).f369966c;
        x xVarN = workDatabase.n();
        o oVarL = workDatabase.l();
        i0 i0VarO = workDatabase.o();
        j jVarK = workDatabase.k();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        g0 g0Var = (g0) xVarN;
        g0Var.getClass();
        u uVarC = u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        uVarC.bindLong(1, jCurrentTimeMillis);
        e5.q qVar = g0Var.f19712a;
        qVar.b();
        Cursor cursorA = b.a(qVar, uVarC, false, null);
        try {
            iA = a.a(cursorA, "required_network_type");
            iA2 = a.a(cursorA, "requires_charging");
            iA3 = a.a(cursorA, "requires_device_idle");
            iA4 = a.a(cursorA, "requires_battery_not_low");
            iA5 = a.a(cursorA, "requires_storage_not_low");
            iA6 = a.a(cursorA, "trigger_content_update_delay");
            iA7 = a.a(cursorA, "trigger_max_content_delay");
            iA8 = a.a(cursorA, "content_uri_triggers");
            iA9 = a.a(cursorA, d4.COL_ID);
            iA10 = a.a(cursorA, "state");
            iA11 = a.a(cursorA, "worker_class_name");
            iA12 = a.a(cursorA, "input_merger_class_name");
            iA13 = a.a(cursorA, "input");
            iA14 = a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = a.a(cursorA, "initial_delay");
            int iA16 = a.a(cursorA, "interval_duration");
            int iA17 = a.a(cursorA, "flex_duration");
            int iA18 = a.a(cursorA, "run_attempt_count");
            int iA19 = a.a(cursorA, "backoff_policy");
            int iA20 = a.a(cursorA, "backoff_delay_duration");
            int iA21 = a.a(cursorA, "period_start_time");
            int iA22 = a.a(cursorA, "minimum_retention_duration");
            int iA23 = a.a(cursorA, "schedule_requested_at");
            int iA24 = a.a(cursorA, "run_in_foreground");
            int iA25 = a.a(cursorA, "out_of_quota_policy");
            int i17 = iA14;
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                String string = cursorA.getString(iA9);
                int i18 = iA9;
                String string2 = cursorA.getString(iA11);
                int i19 = iA11;
                f fVar = new f();
                int i26 = iA;
                fVar.f361475a = l0.c(cursorA.getInt(iA));
                fVar.f361476b = cursorA.getInt(iA2) != 0;
                fVar.f361477c = cursorA.getInt(iA3) != 0;
                fVar.f361478d = cursorA.getInt(iA4) != 0;
                fVar.f361479e = cursorA.getInt(iA5) != 0;
                int i27 = iA2;
                int i28 = iA3;
                fVar.f361480f = cursorA.getLong(iA6);
                fVar.f361481g = cursorA.getLong(iA7);
                fVar.f361482h = l0.a(cursorA.getBlob(iA8));
                w wVar = new w(string, string2);
                wVar.f19743b = l0.e(cursorA.getInt(iA10));
                wVar.f19745d = cursorA.getString(iA12);
                wVar.f19746e = t5.m.a(cursorA.getBlob(iA13));
                int i29 = i17;
                wVar.f19747f = t5.m.a(cursorA.getBlob(i29));
                int i36 = iA10;
                i17 = i29;
                int i37 = iA15;
                wVar.f19748g = cursorA.getLong(i37);
                int i38 = iA12;
                int i39 = iA16;
                wVar.f19749h = cursorA.getLong(i39);
                int i46 = iA13;
                int i47 = iA17;
                wVar.f19750i = cursorA.getLong(i47);
                int i48 = iA18;
                wVar.f19752k = cursorA.getInt(i48);
                int i49 = iA19;
                wVar.f19753l = l0.b(cursorA.getInt(i49));
                iA17 = i47;
                int i56 = iA20;
                wVar.f19754m = cursorA.getLong(i56);
                int i57 = iA21;
                wVar.f19755n = cursorA.getLong(i57);
                iA21 = i57;
                int i58 = iA22;
                wVar.f19756o = cursorA.getLong(i58);
                iA22 = i58;
                int i59 = iA23;
                wVar.f19757p = cursorA.getLong(i59);
                int i66 = iA24;
                wVar.f19758q = cursorA.getInt(i66) != 0;
                int i67 = iA25;
                wVar.f19759r = l0.d(cursorA.getInt(i67));
                wVar.f19751j = fVar;
                arrayList.add(wVar);
                iA25 = i67;
                iA2 = i27;
                iA10 = i36;
                iA12 = i38;
                iA23 = i59;
                iA11 = i19;
                iA3 = i28;
                iA = i26;
                iA24 = i66;
                iA15 = i37;
                iA9 = i18;
                iA20 = i56;
                iA13 = i46;
                iA16 = i39;
                iA18 = i48;
                iA19 = i49;
            }
            cursorA.close();
            uVar.f();
            g0 g0Var2 = (g0) xVarN;
            List listD = g0Var2.d();
            List listB = g0Var2.b(200);
            boolean zIsEmpty = arrayList.isEmpty();
            String str = f8183m;
            if (zIsEmpty) {
                jVar = jVarK;
                oVar = oVarL;
                i0Var = i0VarO;
                i16 = 0;
            } else {
                i16 = 0;
                a0.c().d(str, "Recently completed work:\n\n", new Throwable[0]);
                jVar = jVarK;
                oVar = oVarL;
                i0Var = i0VarO;
                a0.c().d(str, i(oVar, i0Var, jVar, arrayList), new Throwable[0]);
            }
            if (!((ArrayList) listD).isEmpty()) {
                a0.c().d(str, "Running work:\n\n", new Throwable[i16]);
                a0.c().d(str, i(oVar, i0Var, jVar, listD), new Throwable[i16]);
            }
            if (!((ArrayList) listB).isEmpty()) {
                a0.c().d(str, "Enqueued work:\n\n", new Throwable[i16]);
                a0.c().d(str, i(oVar, i0Var, jVar, listB), new Throwable[i16]);
            }
            return y.a();
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }
}
