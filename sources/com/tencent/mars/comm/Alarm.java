package com.tencent.mars.comm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import java.util.TreeMap;
import qj.b;
import ql3.f;

/* loaded from: classes11.dex */
public class Alarm extends BroadcastReceiver {
    private static final int IDKEY_ALARM_DELAY_REPORT = 1256;
    private static final int INTENT_FILTER_ACTION_ID_DEFAULT = 10000;
    private static final String KEXTRA_ID = "ID";
    private static final String KEXTRA_PID = "PID";
    private static final int KV_ALARM_DELAY_REPORT = 18860;
    private static final String TAG = "MicroMsg.Alarm";
    private static Alarm bc_alarm;
    private static TreeMap<Long, AlarmRecord> gPendingAlarms = new TreeMap<>();
    private static WakerLock wakerlock;

    public static class AlarmRecord implements Comparable<AlarmRecord> {

        /* renamed from: id, reason: collision with root package name */
        final long f33942id;
        PendingIntent pendingIntent;
        long waitTime;

        public AlarmRecord(long j16, long j17, PendingIntent pendingIntent) {
            this.f33942id = j16;
            this.waitTime = j17;
            this.pendingIntent = pendingIntent;
        }

        @Override // java.lang.Comparable
        public int compareTo(AlarmRecord alarmRecord) {
            return (int) (this.f33942id - alarmRecord.f33942id);
        }
    }

    private static boolean cancelAlarmMgr(long j16, Context context, PendingIntent pendingIntent) {
        if (((AlarmManager) context.getSystemService("alarm")) == null) {
            m2.e(TAG, "am == null", null);
            return false;
        }
        if (pendingIntent == null) {
            m2.e(TAG, "pendingIntent == null", null);
            return false;
        }
        b.a(context, (int) j16, pendingIntent);
        pendingIntent.cancel();
        return true;
    }

    private native void onAlarm(long j16);

    public static void resetAlarm(Context context) {
        synchronized (gPendingAlarms) {
            for (AlarmRecord alarmRecord : gPendingAlarms.values()) {
                cancelAlarmMgr(alarmRecord.f33942id, context, alarmRecord.pendingIntent);
            }
            gPendingAlarms.clear();
            Alarm alarm = bc_alarm;
            if (alarm != null) {
                context.unregisterReceiver(alarm);
                bc_alarm = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0192 A[Catch: Exception -> 0x01f5, TRY_LEAVE, TryCatch #0 {Exception -> 0x01f5, blocks: (B:19:0x00b7, B:21:0x00bf, B:23:0x00c5, B:24:0x0129, B:25:0x0192), top: B:34:0x00b7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.app.PendingIntent setAlarmMgr(int r22, long r23, long r25, android.content.Context r27) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.comm.Alarm.setAlarmMgr(int, long, long, android.content.Context):android.app.PendingIntent");
    }

    public static boolean start(int i16, long j16, int i17, Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (i17 < 0) {
            m2.e(TAG, "id:%d, after:%d", Long.valueOf(j16), Integer.valueOf(i17));
            return false;
        }
        if (context == null) {
            m2.e(TAG, "null==context, id:%d, after:%d", Long.valueOf(j16), Integer.valueOf(i17));
            return false;
        }
        synchronized (gPendingAlarms) {
            if (wakerlock == null) {
                wakerlock = new WakerLock(context, TAG);
                m2.j(TAG, "start new wakerlock", null);
            }
            if (bc_alarm == null) {
                bc_alarm = new Alarm();
                if (h.a(33)) {
                    context.registerReceiver(bc_alarm, new IntentFilter("ALARM_ACTION(" + String.valueOf(10000) + ")"));
                } else {
                    context.registerReceiver(bc_alarm, new IntentFilter("ALARM_ACTION(" + String.valueOf(10000) + ")"), 2);
                }
            }
            if (gPendingAlarms.containsKey(Long.valueOf(j16))) {
                m2.e(TAG, "id exist=%d", Long.valueOf(j16));
                return false;
            }
            if (i17 >= 0) {
                jElapsedRealtime += i17;
            }
            long j17 = jElapsedRealtime;
            PendingIntent alarmMgr = setAlarmMgr(i16, j16, j17, context);
            if (alarmMgr == null) {
                return false;
            }
            gPendingAlarms.put(Long.valueOf(j16), new AlarmRecord(j16, j17, alarmMgr));
            m2.j(TAG, "Alarm.start [id: %d, after: %d, size: %d]", Long.valueOf(j16), Integer.valueOf(i17), Integer.valueOf(gPendingAlarms.size()));
            return true;
        }
    }

    public static boolean stop(long j16, Context context) {
        m2.j(TAG, "Alarm.stop [id: %d]", Long.valueOf(j16));
        if (context == null) {
            m2.e(TAG, "context==null", null);
            return false;
        }
        synchronized (gPendingAlarms) {
            if (wakerlock == null) {
                wakerlock = new WakerLock(context, TAG);
                m2.j(TAG, "stop new wakerlock", null);
            }
            if (bc_alarm == null) {
                bc_alarm = new Alarm();
                IntentFilter intentFilter = new IntentFilter();
                if (Build.VERSION.SDK_INT >= 31) {
                    context.registerReceiver(bc_alarm, intentFilter, 2);
                } else {
                    context.registerReceiver(bc_alarm, intentFilter);
                }
                m2.j(TAG, "stop new Alarm", null);
            }
            AlarmRecord alarmRecordRemove = gPendingAlarms.remove(Long.valueOf(j16));
            if (alarmRecordRemove == null) {
                return false;
            }
            cancelAlarmMgr(alarmRecordRemove.f33942id, context, alarmRecordRemove.pendingIntent);
            return true;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        if (context == null || intent == null) {
            return;
        }
        long longExtra = intent.getLongExtra(KEXTRA_ID, 0L);
        int intExtra = intent.getIntExtra(KEXTRA_PID, 0);
        if (0 == longExtra || intExtra == 0) {
            return;
        }
        if (intExtra != Process.myPid()) {
            m2.s(TAG, "onReceive id:%d, pid:%d, mypid:%d", Long.valueOf(longExtra), Integer.valueOf(intExtra), Integer.valueOf(Process.myPid()));
            return;
        }
        synchronized (gPendingAlarms) {
            try {
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                AlarmRecord alarmRecordRemove = gPendingAlarms.remove(Long.valueOf(longExtra));
                if (alarmRecordRemove != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - alarmRecordRemove.waitTime;
                    m2.j(TAG, "Alarm.onReceive [id: %d, delta miss time: %d, size: %d]", Long.valueOf(longExtra), Long.valueOf(jElapsedRealtime), Integer.valueOf(gPendingAlarms.size()));
                    long j16 = jElapsedRealtime > 30000 ? jElapsedRealtime <= 60000 ? 1L : jElapsedRealtime <= 120000 ? 2L : jElapsedRealtime <= 300000 ? 3L : 4L : 0L;
                    f fVar = f.INSTANCE;
                    fVar.idkeyStat(1256L, j16, 1L, false);
                    fVar.c(KV_ALARM_DELAY_REPORT, Long.valueOf(jElapsedRealtime));
                    WakerLock wakerLock = wakerlock;
                    if (wakerLock != null) {
                        wakerLock.lock(200L, "Alarm.onReceive");
                    }
                    onAlarm(longExtra);
                } else {
                    m2.e(TAG, "onReceive not found id:%d, pid:%d, gPendingAlarms.size:%d", Long.valueOf(longExtra), Integer.valueOf(intExtra), Integer.valueOf(gPendingAlarms.size()));
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }
}
