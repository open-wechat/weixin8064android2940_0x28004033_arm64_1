package bb0;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oa4.x;
import s3.j0;

@cv4.b
/* loaded from: classes9.dex */
public final class q extends w implements cb0.o {
    public void aa(String title, String text, PendingIntent pendingIntent) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(text, "text");
        x xVar = x.f317587a;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "showNotification, title = %s, text = %s", title, text);
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(null);
        j0Var.h(16, true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Notification notification = j0Var.B;
        notification.when = jCurrentTimeMillis;
        j0Var.g(title);
        j0Var.f(text);
        j0Var.f351597g = pendingIntent;
        notification.icon = R.drawable.c7v;
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(9342, notificationC);
    }
}
