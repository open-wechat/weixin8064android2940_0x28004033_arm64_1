package vz0;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.MobileVerifyUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes11.dex */
public class k0 implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = m0.f387256a + 1;
        m0.f387256a = i16;
        if (i16 == 1 || i16 == 16 || i16 % 96 == 0) {
            Context context = a3.f181960a;
            ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1).get(0).topActivity.getClassName();
            if (!MobileVerifyUI.class.getName().equals(r3.getClassName())) {
                Intent intent = new Intent(context, (Class<?>) MobileVerifyUI.class);
                intent.addFlags(2);
                intent.addFlags(536870912);
                intent.addFlags(67108864);
                PendingIntent activity = PendingIntent.getActivity(context, 36, intent, eo.g0.a(1073741824));
                s3.j0 j0Var = new s3.j0(context, "reminder_channel_id");
                j0Var.g(context.getString(R.string.f46503xr));
                Notification notification = j0Var.B;
                notification.icon = R.drawable.c7v;
                notification.when = System.currentTimeMillis();
                j0Var.f351597g = activity;
                s3.h0 h0Var = new s3.h0(j0Var);
                h0Var.f351582b = s3.j0.d(context.getString(R.string.gv8));
                s3.j0 j0Var2 = h0Var.f351649a;
                Notification notificationC = j0Var2 != null ? j0Var2.c() : null;
                notificationC.defaults |= 1;
                notificationC.flags = 16 | notificationC.flags;
                ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).m(36, notificationC, false);
            }
        }
        return true;
    }
}
