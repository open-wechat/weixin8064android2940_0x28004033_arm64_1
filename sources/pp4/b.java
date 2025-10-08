package pp4;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f329708a;

    /* renamed from: b, reason: collision with root package name */
    public static final BroadcastReceiver f329709b = new c();

    public static void a(final Activity activity) {
        if (activity == null) {
            m2.e("MicroMsg.AlarmPermissionHelper", "checkExactAlarmPermission, activity is null", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.a0.c() || Build.VERSION.SDK_INT < 31 || activity.getApplicationInfo().targetSdkVersion < 31) {
            return;
        }
        AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
        if (alarmManager == null) {
            m2.e("MicroMsg.AlarmPermissionHelper", "am is null", null);
            return;
        }
        if (alarmManager.canScheduleExactAlarms()) {
            return;
        }
        if (!((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_enable_request_exact_alarm_permission, false)) {
            m2.j("MicroMsg.AlarmPermissionHelper", "skip request schedule exact alarm permission", null);
            return;
        }
        if (System.currentTimeMillis() - u.f("android.permission.SCHEDULE_EXACT_ALARM", 161) < 60000) {
            return;
        }
        if (u.f("android.permission.SCHEDULE_EXACT_ALARM", 161) != 0 && !s3.h.e(activity, "android.permission.SCHEDULE_EXACT_ALARM")) {
            m2.j("MicroMsg.AlarmPermissionHelper", "user disable request schedule exact alarm permission", null);
        } else {
            if (f329708a) {
                return;
            }
            f329708a = true;
            e1.B(activity, activity.getString(R.string.f48508mv2), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.f46319sg), false, new DialogInterface.OnClickListener() { // from class: pp4.b$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    m2.j("MicroMsg.AlarmPermissionHelper", "need request schedule exact alarm permission", null);
                    IntentFilter intentFilter = new IntentFilter("android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED");
                    BroadcastReceiver broadcastReceiver = b.f329709b;
                    Activity activity2 = activity;
                    activity2.registerReceiver(broadcastReceiver, intentFilter, 2);
                    Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/pluginsdk/permission/AlarmPermissionHelper", "lambda$checkExactAlarmPermission$0", "(Landroid/app/Activity;Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity2, "com/tencent/mm/pluginsdk/permission/AlarmPermissionHelper", "lambda$checkExactAlarmPermission$0", "(Landroid/app/Activity;Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    u.m("android.permission.SCHEDULE_EXACT_ALARM", 161);
                    b.f329708a = false;
                }
            }, new b$$b());
        }
    }
}
