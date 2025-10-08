package pp4;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class c extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED")) {
            context.unregisterReceiver(b.f329709b);
            if (Build.VERSION.SDK_INT >= 31) {
                Object obj = u3.j.f369215a;
                AlarmManager alarmManager = (AlarmManager) u3.f.b(context, AlarmManager.class);
                if (alarmManager == null || !alarmManager.canScheduleExactAlarms()) {
                    m2.j("MicroMsg.AlarmPermissionHelper", "unable schedule exact alarms", null);
                } else {
                    m2.j("MicroMsg.AlarmPermissionHelper", "enable schedule exact alarms", null);
                }
            }
        }
    }
}
