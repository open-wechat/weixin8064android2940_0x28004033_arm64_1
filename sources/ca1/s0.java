package ca1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f21217d;

    /* renamed from: e */
    public final /* synthetic */ u0 f21218e;

    public s0(u0 u0Var, String str, Intent intent) {
        this.f21218e = u0Var;
        this.f21217d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppUIForegroundOwner appUIForegroundOwner = AppUIForegroundOwner.INSTANCE;
        boolean zIsForeground = appUIForegroundOwner.isForeground();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaJsapiNotifyOpenUrlHandler", "now isForeground:%b", Boolean.valueOf(zIsForeground));
        if (zIsForeground) {
            return;
        }
        u0 u0Var = this.f21218e;
        u0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaJsapiNotifyOpenUrlHandler", "showPCPayPushContentNotification", null);
        Intent intent = new Intent();
        intent.setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 0, intent, eo.g0.a(134217728));
        boolean zH = ho.b.h();
        s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Notification notification = j0Var.B;
        notification.when = jCurrentTimeMillis;
        j0Var.g(a3.f181960a.getString(R.string.wp));
        j0Var.f(this.f21217d);
        j0Var.f351597g = activity;
        if (zH) {
            notification.vibrate = x8.f182600b;
        }
        Notification notificationC = j0Var.c();
        notificationC.icon = R.drawable.c7v;
        notificationC.flags |= 16;
        notificationC.sound = RingtoneManager.getDefaultUri(2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaJsapiNotifyOpenUrlHandler", "canVibrate:%b", Boolean.valueOf(zH));
        ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).ga(51, notificationC);
        ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).ma();
        if (u0Var.f21231d) {
            return;
        }
        u0Var.f21231d = true;
        appUIForegroundOwner.addLifecycleCallback(new t0(u0Var));
    }
}
