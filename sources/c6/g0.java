package c6;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import t5.q0;

/* loaded from: classes11.dex */
public final class g0 implements x {

    /* renamed from: a */
    public final e5.q f19712a;

    /* renamed from: b */
    public final e5.b f19713b;

    /* renamed from: c */
    public final e5.w f19714c;

    /* renamed from: d */
    public final e5.w f19715d;

    /* renamed from: e */
    public final e5.w f19716e;

    /* renamed from: f */
    public final e5.w f19717f;

    /* renamed from: g */
    public final e5.w f19718g;

    /* renamed from: h */
    public final e5.w f19719h;

    /* renamed from: i */
    public final e5.w f19720i;

    public g0(e5.q qVar) {
        this.f19712a = qVar;
        this.f19713b = new y(this, qVar);
        this.f19714c = new z(this, qVar);
        this.f19715d = new a0(this, qVar);
        this.f19716e = new b0(this, qVar);
        this.f19717f = new c0(this, qVar);
        this.f19718g = new d0(this, qVar);
        this.f19719h = new e0(this, qVar);
        this.f19720i = new f0(this, qVar);
        new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(String str) {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19714c;
        i5.i iVarA = wVar.a();
        if (str == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindString(1, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }

    public List b(int i16) throws Throwable {
        e5.u uVar;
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
        e5.u uVarC = e5.u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        uVarC.bindLong(1, i16);
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            iA = g5.a.a(cursorA, "required_network_type");
            iA2 = g5.a.a(cursorA, "requires_charging");
            iA3 = g5.a.a(cursorA, "requires_device_idle");
            iA4 = g5.a.a(cursorA, "requires_battery_not_low");
            iA5 = g5.a.a(cursorA, "requires_storage_not_low");
            iA6 = g5.a.a(cursorA, "trigger_content_update_delay");
            iA7 = g5.a.a(cursorA, "trigger_max_content_delay");
            iA8 = g5.a.a(cursorA, "content_uri_triggers");
            iA9 = g5.a.a(cursorA, d4.COL_ID);
            iA10 = g5.a.a(cursorA, "state");
            iA11 = g5.a.a(cursorA, "worker_class_name");
            iA12 = g5.a.a(cursorA, "input_merger_class_name");
            iA13 = g5.a.a(cursorA, "input");
            iA14 = g5.a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = g5.a.a(cursorA, "initial_delay");
            int iA16 = g5.a.a(cursorA, "interval_duration");
            int iA17 = g5.a.a(cursorA, "flex_duration");
            int iA18 = g5.a.a(cursorA, "run_attempt_count");
            int iA19 = g5.a.a(cursorA, "backoff_policy");
            int iA20 = g5.a.a(cursorA, "backoff_delay_duration");
            int iA21 = g5.a.a(cursorA, "period_start_time");
            int iA22 = g5.a.a(cursorA, "minimum_retention_duration");
            int iA23 = g5.a.a(cursorA, "schedule_requested_at");
            int iA24 = g5.a.a(cursorA, "run_in_foreground");
            int iA25 = g5.a.a(cursorA, "out_of_quota_policy");
            int i17 = iA14;
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                String string = cursorA.getString(iA9);
                int i18 = iA9;
                String string2 = cursorA.getString(iA11);
                int i19 = iA11;
                t5.f fVar = new t5.f();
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
                int i36 = iA12;
                int i37 = iA15;
                wVar.f19748g = cursorA.getLong(i37);
                int i38 = iA4;
                int i39 = iA16;
                wVar.f19749h = cursorA.getLong(i39);
                int i46 = iA17;
                wVar.f19750i = cursorA.getLong(i46);
                int i47 = iA18;
                wVar.f19752k = cursorA.getInt(i47);
                int i48 = iA19;
                wVar.f19753l = l0.b(cursorA.getInt(i48));
                int i49 = iA20;
                wVar.f19754m = cursorA.getLong(i49);
                int i56 = iA21;
                wVar.f19755n = cursorA.getLong(i56);
                int i57 = iA22;
                wVar.f19756o = cursorA.getLong(i57);
                int i58 = iA23;
                wVar.f19757p = cursorA.getLong(i58);
                int i59 = iA24;
                wVar.f19758q = cursorA.getInt(i59) != 0;
                int i66 = iA25;
                wVar.f19759r = l0.d(cursorA.getInt(i66));
                wVar.f19751j = fVar;
                arrayList.add(wVar);
                i17 = i29;
                iA2 = i27;
                iA15 = i37;
                iA16 = i39;
                iA20 = i49;
                iA21 = i56;
                iA24 = i59;
                iA11 = i19;
                iA = i26;
                iA25 = i66;
                iA23 = i58;
                iA12 = i36;
                iA9 = i18;
                iA3 = i28;
                iA22 = i57;
                iA4 = i38;
                iA17 = i46;
                iA18 = i47;
                iA19 = i48;
            }
            cursorA.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }

    public List c(int i16) throws Throwable {
        e5.u uVar;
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
        e5.u uVarC = e5.u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        uVarC.bindLong(1, i16);
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            iA = g5.a.a(cursorA, "required_network_type");
            iA2 = g5.a.a(cursorA, "requires_charging");
            iA3 = g5.a.a(cursorA, "requires_device_idle");
            iA4 = g5.a.a(cursorA, "requires_battery_not_low");
            iA5 = g5.a.a(cursorA, "requires_storage_not_low");
            iA6 = g5.a.a(cursorA, "trigger_content_update_delay");
            iA7 = g5.a.a(cursorA, "trigger_max_content_delay");
            iA8 = g5.a.a(cursorA, "content_uri_triggers");
            iA9 = g5.a.a(cursorA, d4.COL_ID);
            iA10 = g5.a.a(cursorA, "state");
            iA11 = g5.a.a(cursorA, "worker_class_name");
            iA12 = g5.a.a(cursorA, "input_merger_class_name");
            iA13 = g5.a.a(cursorA, "input");
            iA14 = g5.a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = g5.a.a(cursorA, "initial_delay");
            int iA16 = g5.a.a(cursorA, "interval_duration");
            int iA17 = g5.a.a(cursorA, "flex_duration");
            int iA18 = g5.a.a(cursorA, "run_attempt_count");
            int iA19 = g5.a.a(cursorA, "backoff_policy");
            int iA20 = g5.a.a(cursorA, "backoff_delay_duration");
            int iA21 = g5.a.a(cursorA, "period_start_time");
            int iA22 = g5.a.a(cursorA, "minimum_retention_duration");
            int iA23 = g5.a.a(cursorA, "schedule_requested_at");
            int iA24 = g5.a.a(cursorA, "run_in_foreground");
            int iA25 = g5.a.a(cursorA, "out_of_quota_policy");
            int i17 = iA14;
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                String string = cursorA.getString(iA9);
                int i18 = iA9;
                String string2 = cursorA.getString(iA11);
                int i19 = iA11;
                t5.f fVar = new t5.f();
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
                int i36 = iA12;
                int i37 = iA15;
                wVar.f19748g = cursorA.getLong(i37);
                int i38 = iA4;
                int i39 = iA16;
                wVar.f19749h = cursorA.getLong(i39);
                int i46 = iA17;
                wVar.f19750i = cursorA.getLong(i46);
                int i47 = iA18;
                wVar.f19752k = cursorA.getInt(i47);
                int i48 = iA19;
                wVar.f19753l = l0.b(cursorA.getInt(i48));
                int i49 = iA20;
                wVar.f19754m = cursorA.getLong(i49);
                int i56 = iA21;
                wVar.f19755n = cursorA.getLong(i56);
                int i57 = iA22;
                wVar.f19756o = cursorA.getLong(i57);
                int i58 = iA23;
                wVar.f19757p = cursorA.getLong(i58);
                int i59 = iA24;
                wVar.f19758q = cursorA.getInt(i59) != 0;
                int i66 = iA25;
                wVar.f19759r = l0.d(cursorA.getInt(i66));
                wVar.f19751j = fVar;
                arrayList.add(wVar);
                i17 = i29;
                iA2 = i27;
                iA15 = i37;
                iA16 = i39;
                iA20 = i49;
                iA21 = i56;
                iA24 = i59;
                iA11 = i19;
                iA = i26;
                iA25 = i66;
                iA23 = i58;
                iA12 = i36;
                iA9 = i18;
                iA3 = i28;
                iA22 = i57;
                iA4 = i38;
                iA17 = i46;
                iA18 = i47;
                iA19 = i48;
            }
            cursorA.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }

    public List d() throws Throwable {
        e5.u uVar;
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
        e5.u uVarC = e5.u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            iA = g5.a.a(cursorA, "required_network_type");
            iA2 = g5.a.a(cursorA, "requires_charging");
            iA3 = g5.a.a(cursorA, "requires_device_idle");
            iA4 = g5.a.a(cursorA, "requires_battery_not_low");
            iA5 = g5.a.a(cursorA, "requires_storage_not_low");
            iA6 = g5.a.a(cursorA, "trigger_content_update_delay");
            iA7 = g5.a.a(cursorA, "trigger_max_content_delay");
            iA8 = g5.a.a(cursorA, "content_uri_triggers");
            iA9 = g5.a.a(cursorA, d4.COL_ID);
            iA10 = g5.a.a(cursorA, "state");
            iA11 = g5.a.a(cursorA, "worker_class_name");
            iA12 = g5.a.a(cursorA, "input_merger_class_name");
            iA13 = g5.a.a(cursorA, "input");
            iA14 = g5.a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = g5.a.a(cursorA, "initial_delay");
            int iA16 = g5.a.a(cursorA, "interval_duration");
            int iA17 = g5.a.a(cursorA, "flex_duration");
            int iA18 = g5.a.a(cursorA, "run_attempt_count");
            int iA19 = g5.a.a(cursorA, "backoff_policy");
            int iA20 = g5.a.a(cursorA, "backoff_delay_duration");
            int iA21 = g5.a.a(cursorA, "period_start_time");
            int iA22 = g5.a.a(cursorA, "minimum_retention_duration");
            int iA23 = g5.a.a(cursorA, "schedule_requested_at");
            int iA24 = g5.a.a(cursorA, "run_in_foreground");
            int iA25 = g5.a.a(cursorA, "out_of_quota_policy");
            int i16 = iA14;
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                String string = cursorA.getString(iA9);
                int i17 = iA9;
                String string2 = cursorA.getString(iA11);
                int i18 = iA11;
                t5.f fVar = new t5.f();
                int i19 = iA;
                fVar.f361475a = l0.c(cursorA.getInt(iA));
                fVar.f361476b = cursorA.getInt(iA2) != 0;
                fVar.f361477c = cursorA.getInt(iA3) != 0;
                fVar.f361478d = cursorA.getInt(iA4) != 0;
                fVar.f361479e = cursorA.getInt(iA5) != 0;
                int i26 = iA2;
                int i27 = iA3;
                fVar.f361480f = cursorA.getLong(iA6);
                fVar.f361481g = cursorA.getLong(iA7);
                fVar.f361482h = l0.a(cursorA.getBlob(iA8));
                w wVar = new w(string, string2);
                wVar.f19743b = l0.e(cursorA.getInt(iA10));
                wVar.f19745d = cursorA.getString(iA12);
                wVar.f19746e = t5.m.a(cursorA.getBlob(iA13));
                int i28 = i16;
                wVar.f19747f = t5.m.a(cursorA.getBlob(i28));
                int i29 = iA13;
                int i36 = iA15;
                wVar.f19748g = cursorA.getLong(i36);
                int i37 = iA4;
                int i38 = iA16;
                wVar.f19749h = cursorA.getLong(i38);
                int i39 = iA17;
                wVar.f19750i = cursorA.getLong(i39);
                int i46 = iA18;
                wVar.f19752k = cursorA.getInt(i46);
                int i47 = iA19;
                wVar.f19753l = l0.b(cursorA.getInt(i47));
                int i48 = iA20;
                wVar.f19754m = cursorA.getLong(i48);
                int i49 = iA21;
                wVar.f19755n = cursorA.getLong(i49);
                int i56 = iA22;
                wVar.f19756o = cursorA.getLong(i56);
                int i57 = iA23;
                wVar.f19757p = cursorA.getLong(i57);
                int i58 = iA24;
                wVar.f19758q = cursorA.getInt(i58) != 0;
                int i59 = iA25;
                wVar.f19759r = l0.d(cursorA.getInt(i59));
                wVar.f19751j = fVar;
                arrayList.add(wVar);
                i16 = i28;
                iA2 = i26;
                iA15 = i36;
                iA16 = i38;
                iA20 = i48;
                iA21 = i49;
                iA24 = i58;
                iA11 = i18;
                iA = i19;
                iA25 = i59;
                iA23 = i57;
                iA13 = i29;
                iA9 = i17;
                iA3 = i27;
                iA22 = i56;
                iA4 = i37;
                iA17 = i39;
                iA18 = i46;
                iA19 = i47;
            }
            cursorA.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }

    public List e() {
        e5.u uVar;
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
        e5.u uVarC = e5.u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            iA = g5.a.a(cursorA, "required_network_type");
            iA2 = g5.a.a(cursorA, "requires_charging");
            iA3 = g5.a.a(cursorA, "requires_device_idle");
            iA4 = g5.a.a(cursorA, "requires_battery_not_low");
            iA5 = g5.a.a(cursorA, "requires_storage_not_low");
            iA6 = g5.a.a(cursorA, "trigger_content_update_delay");
            iA7 = g5.a.a(cursorA, "trigger_max_content_delay");
            iA8 = g5.a.a(cursorA, "content_uri_triggers");
            iA9 = g5.a.a(cursorA, d4.COL_ID);
            iA10 = g5.a.a(cursorA, "state");
            iA11 = g5.a.a(cursorA, "worker_class_name");
            iA12 = g5.a.a(cursorA, "input_merger_class_name");
            iA13 = g5.a.a(cursorA, "input");
            iA14 = g5.a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = g5.a.a(cursorA, "initial_delay");
            int iA16 = g5.a.a(cursorA, "interval_duration");
            int iA17 = g5.a.a(cursorA, "flex_duration");
            int iA18 = g5.a.a(cursorA, "run_attempt_count");
            int iA19 = g5.a.a(cursorA, "backoff_policy");
            int iA20 = g5.a.a(cursorA, "backoff_delay_duration");
            int iA21 = g5.a.a(cursorA, "period_start_time");
            int iA22 = g5.a.a(cursorA, "minimum_retention_duration");
            int iA23 = g5.a.a(cursorA, "schedule_requested_at");
            int iA24 = g5.a.a(cursorA, "run_in_foreground");
            int iA25 = g5.a.a(cursorA, "out_of_quota_policy");
            int i16 = iA14;
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                String string = cursorA.getString(iA9);
                int i17 = iA9;
                String string2 = cursorA.getString(iA11);
                int i18 = iA11;
                t5.f fVar = new t5.f();
                int i19 = iA;
                fVar.f361475a = l0.c(cursorA.getInt(iA));
                fVar.f361476b = cursorA.getInt(iA2) != 0;
                fVar.f361477c = cursorA.getInt(iA3) != 0;
                fVar.f361478d = cursorA.getInt(iA4) != 0;
                fVar.f361479e = cursorA.getInt(iA5) != 0;
                int i26 = iA2;
                int i27 = iA3;
                fVar.f361480f = cursorA.getLong(iA6);
                fVar.f361481g = cursorA.getLong(iA7);
                fVar.f361482h = l0.a(cursorA.getBlob(iA8));
                w wVar = new w(string, string2);
                wVar.f19743b = l0.e(cursorA.getInt(iA10));
                wVar.f19745d = cursorA.getString(iA12);
                wVar.f19746e = t5.m.a(cursorA.getBlob(iA13));
                int i28 = i16;
                wVar.f19747f = t5.m.a(cursorA.getBlob(i28));
                int i29 = iA13;
                int i36 = iA15;
                wVar.f19748g = cursorA.getLong(i36);
                int i37 = iA4;
                int i38 = iA16;
                wVar.f19749h = cursorA.getLong(i38);
                int i39 = iA17;
                wVar.f19750i = cursorA.getLong(i39);
                int i46 = iA18;
                wVar.f19752k = cursorA.getInt(i46);
                int i47 = iA19;
                wVar.f19753l = l0.b(cursorA.getInt(i47));
                int i48 = iA20;
                wVar.f19754m = cursorA.getLong(i48);
                int i49 = iA21;
                wVar.f19755n = cursorA.getLong(i49);
                int i56 = iA22;
                wVar.f19756o = cursorA.getLong(i56);
                int i57 = iA23;
                wVar.f19757p = cursorA.getLong(i57);
                int i58 = iA24;
                wVar.f19758q = cursorA.getInt(i58) != 0;
                int i59 = iA25;
                wVar.f19759r = l0.d(cursorA.getInt(i59));
                wVar.f19751j = fVar;
                arrayList.add(wVar);
                i16 = i28;
                iA2 = i26;
                iA15 = i36;
                iA16 = i38;
                iA20 = i48;
                iA21 = i49;
                iA24 = i58;
                iA11 = i18;
                iA = i19;
                iA25 = i59;
                iA23 = i57;
                iA13 = i29;
                iA9 = i17;
                iA3 = i27;
                iA22 = i56;
                iA4 = i37;
                iA17 = i39;
                iA18 = i46;
                iA19 = i47;
            }
            cursorA.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }

    public q0 f(String str) {
        e5.u uVarC = e5.u.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            return cursorA.moveToFirst() ? l0.e(cursorA.getInt(0)) : null;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    public List g(String str) {
        e5.u uVarC = e5.u.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    public List h(String str) {
        e5.u uVarC = e5.u.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    public w i(String str) {
        e5.u uVar;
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
        w wVar;
        e5.u uVarC = e5.u.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            iA = g5.a.a(cursorA, "required_network_type");
            iA2 = g5.a.a(cursorA, "requires_charging");
            iA3 = g5.a.a(cursorA, "requires_device_idle");
            iA4 = g5.a.a(cursorA, "requires_battery_not_low");
            iA5 = g5.a.a(cursorA, "requires_storage_not_low");
            iA6 = g5.a.a(cursorA, "trigger_content_update_delay");
            iA7 = g5.a.a(cursorA, "trigger_max_content_delay");
            iA8 = g5.a.a(cursorA, "content_uri_triggers");
            iA9 = g5.a.a(cursorA, d4.COL_ID);
            iA10 = g5.a.a(cursorA, "state");
            iA11 = g5.a.a(cursorA, "worker_class_name");
            iA12 = g5.a.a(cursorA, "input_merger_class_name");
            iA13 = g5.a.a(cursorA, "input");
            iA14 = g5.a.a(cursorA, "output");
            uVar = uVarC;
        } catch (Throwable th6) {
            th = th6;
            uVar = uVarC;
        }
        try {
            int iA15 = g5.a.a(cursorA, "initial_delay");
            int iA16 = g5.a.a(cursorA, "interval_duration");
            int iA17 = g5.a.a(cursorA, "flex_duration");
            int iA18 = g5.a.a(cursorA, "run_attempt_count");
            int iA19 = g5.a.a(cursorA, "backoff_policy");
            int iA20 = g5.a.a(cursorA, "backoff_delay_duration");
            int iA21 = g5.a.a(cursorA, "period_start_time");
            int iA22 = g5.a.a(cursorA, "minimum_retention_duration");
            int iA23 = g5.a.a(cursorA, "schedule_requested_at");
            int iA24 = g5.a.a(cursorA, "run_in_foreground");
            int iA25 = g5.a.a(cursorA, "out_of_quota_policy");
            if (cursorA.moveToFirst()) {
                String string = cursorA.getString(iA9);
                String string2 = cursorA.getString(iA11);
                t5.f fVar = new t5.f();
                fVar.f361475a = l0.c(cursorA.getInt(iA));
                fVar.f361476b = cursorA.getInt(iA2) != 0;
                fVar.f361477c = cursorA.getInt(iA3) != 0;
                fVar.f361478d = cursorA.getInt(iA4) != 0;
                fVar.f361479e = cursorA.getInt(iA5) != 0;
                fVar.f361480f = cursorA.getLong(iA6);
                fVar.f361481g = cursorA.getLong(iA7);
                fVar.f361482h = l0.a(cursorA.getBlob(iA8));
                w wVar2 = new w(string, string2);
                wVar2.f19743b = l0.e(cursorA.getInt(iA10));
                wVar2.f19745d = cursorA.getString(iA12);
                wVar2.f19746e = t5.m.a(cursorA.getBlob(iA13));
                wVar2.f19747f = t5.m.a(cursorA.getBlob(iA14));
                wVar2.f19748g = cursorA.getLong(iA15);
                wVar2.f19749h = cursorA.getLong(iA16);
                wVar2.f19750i = cursorA.getLong(iA17);
                wVar2.f19752k = cursorA.getInt(iA18);
                wVar2.f19753l = l0.b(cursorA.getInt(iA19));
                wVar2.f19754m = cursorA.getLong(iA20);
                wVar2.f19755n = cursorA.getLong(iA21);
                wVar2.f19756o = cursorA.getLong(iA22);
                wVar2.f19757p = cursorA.getLong(iA23);
                wVar2.f19758q = cursorA.getInt(iA24) != 0;
                wVar2.f19759r = l0.d(cursorA.getInt(iA25));
                wVar2.f19751j = fVar;
                wVar = wVar2;
            } else {
                wVar = null;
            }
            cursorA.close();
            uVar.f();
            return wVar;
        } catch (Throwable th7) {
            th = th7;
            cursorA.close();
            uVar.f();
            throw th;
        }
    }

    public List j(String str) {
        e5.u uVarC = e5.u.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            uVarC.bindNull(1);
        } else {
            uVarC.bindString(1, str);
        }
        e5.q qVar = this.f19712a;
        qVar.b();
        Cursor cursorA = g5.b.a(qVar, uVarC, false, null);
        try {
            int iA = g5.a.a(cursorA, d4.COL_ID);
            int iA2 = g5.a.a(cursorA, "state");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                v vVar = new v();
                vVar.f19739a = cursorA.getString(iA);
                vVar.f19740b = l0.e(cursorA.getInt(iA2));
                arrayList.add(vVar);
            }
            return arrayList;
        } finally {
            cursorA.close();
            uVarC.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int k(String str) {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19717f;
        i5.i iVarA = wVar.a();
        if (str == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindString(1, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            int iA = iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
            return iA;
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int l(String str, long j16) {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19719h;
        i5.i iVarA = wVar.a();
        ((j5.h) iVarA).bindLong(1, j16);
        if (str == null) {
            ((j5.h) iVarA).bindNull(2);
        } else {
            ((j5.h) iVarA).bindString(2, str);
        }
        qVar.c();
        try {
            int iA = ((j5.i) iVarA).a();
            qVar.h();
            return iA;
        } finally {
            qVar.f();
            wVar.c(iVarA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int m(String str) {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19718g;
        i5.i iVarA = wVar.a();
        if (str == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindString(1, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            int iA = iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
            return iA;
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(String str, t5.m mVar) throws Throwable {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19715d;
        i5.i iVarA = wVar.a();
        byte[] bArrD = t5.m.d(mVar);
        if (bArrD == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindBlob(1, bArrD);
        }
        if (str == null) {
            ((j5.h) iVarA).bindNull(2);
        } else {
            ((j5.h) iVarA).bindString(2, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(String str, long j16) {
        e5.q qVar = this.f19712a;
        qVar.b();
        e5.w wVar = this.f19716e;
        i5.i iVarA = wVar.a();
        ((j5.h) iVarA).bindLong(1, j16);
        if (str == null) {
            ((j5.h) iVarA).bindNull(2);
        } else {
            ((j5.h) iVarA).bindString(2, str);
        }
        qVar.c();
        try {
            ((j5.i) iVarA).a();
            qVar.h();
        } finally {
            qVar.f();
            wVar.c(iVarA);
        }
    }

    public int p(q0 q0Var, String... strArr) throws SQLException {
        e5.q qVar = this.f19712a;
        qVar.b();
        StringBuilder sb6 = new StringBuilder("UPDATE workspec SET state=? WHERE id IN (");
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append("?");
            if (i16 < length - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        String string = sb6.toString();
        qVar.a();
        qVar.b();
        SQLiteStatement sQLiteStatementCompileStatement = ((j5.c) qVar.f218615c.R()).f276855d.compileStatement(string);
        sQLiteStatementCompileStatement.bindLong(1, l0.f(q0Var));
        int i17 = 2;
        for (String str : strArr) {
            if (str == null) {
                sQLiteStatementCompileStatement.bindNull(i17);
            } else {
                sQLiteStatementCompileStatement.bindString(i17, str);
            }
            i17++;
        }
        qVar.c();
        try {
            int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
            qVar.h();
            return iExecuteUpdateDelete;
        } finally {
            qVar.f();
        }
    }
}
