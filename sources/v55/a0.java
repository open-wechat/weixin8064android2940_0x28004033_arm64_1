package v55;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.RemoteViews;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public abstract class a0 {
    public static final void a(Context context, Intent intent, RemoteViews remoteViews, String description, String str, String channelId, boolean z16, boolean z17) {
        s3.j0 j0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(channelId, "channelId");
        intent.setFlags(268435456);
        if (str != null) {
            intent.setClassName(a3.f181960a.getPackageName(), str);
        }
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 0, intent, eo.g0.a(134217728));
        if (remoteViews != null) {
            j0Var = new s3.j0(context, channelId);
            j0Var.f351600j = 1;
            j0Var.f351608r = "call";
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            j0Var.f351597g = activity;
            notification.icon = R.drawable.c7v;
            j0Var.g(a3.f181960a.getString(R.string.xr));
            j0Var.f(description);
            j0Var.h(2, true);
            j0Var.h(16, true);
            if (!eo.h.c(31) || a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                j0Var.f351611u = remoteViews;
                j0Var.f351612v = remoteViews;
            } else if (eo.e0.b()) {
                j0Var.f351611u = remoteViews;
                j0Var.f351612v = remoteViews;
                j0Var.l(new s3.p0());
            } else if (ho.b.a()) {
                j0Var.f351611u = remoteViews;
                j0Var.f351612v = remoteViews;
            }
        } else {
            j0Var = new s3.j0(context, channelId);
            j0Var.f351600j = 1;
            j0Var.f351608r = "reminder";
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Notification notification2 = j0Var.B;
            notification2.when = jCurrentTimeMillis2;
            j0Var.f351597g = activity;
            notification2.icon = R.drawable.c7v;
            j0Var.g(a3.f181960a.getString(R.string.xr));
            j0Var.f(description);
            j0Var.h(2, true);
            j0Var.h(16, true);
        }
        if (z17) {
            if (eo.h.c(34)) {
                Object systemService = context.getSystemService("notification");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                if (!((NotificationManager) systemService).canUseFullScreenIntent()) {
                    Intent data = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT").setData(Uri.parse("package:" + a3.f181961b));
                    data.addFlags(268435456);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(data);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/util/FullscreenIntentActivityUtil", "callNormalNotification", "(Landroid/content/Context;Landroid/content/Intent;Landroid/widget/RemoteViews;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/util/FullscreenIntentActivityUtil", "callNormalNotification", "(Landroid/content/Context;Landroid/content/Intent;Landroid/widget/RemoteViews;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                j0Var.i(activity, true);
            } else {
                j0Var.i(activity, true);
            }
        }
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        if (z16) {
            notificationC.flags |= 4;
        }
        ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).m(41, notificationC, true);
    }
}
