package q53;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import eo.g0;
import java.util.ArrayList;
import s3.j0;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f333359d;

    public n(String str) {
        this.f333359d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        ArrayList arrayList = LauncherUI.f185233z;
        Intent intent = new Intent(context, (Class<?>) LauncherUI.class);
        intent.addFlags(268435456).addFlags(67108864);
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 36, intent, g0.a(1073741824));
        Context context2 = a3.f181960a;
        if (x8.K0(po4.a.f329281c)) {
            String string = rg0.m.w().getString("login_channel_id", "");
            po4.a.f329281c = string;
            if (x8.K0(string) || ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(po4.a.f329281c) == null) {
                ((z) ((gd3.i) n0.c(gd3.i.class))).da();
            }
        }
        j0 j0Var = new j0(context2, po4.a.f329281c);
        j0Var.m(null);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.f351597g = activity;
        j0Var.g(a3.f181960a.getString(R.string.f46466wp));
        j0Var.f(this.f333359d);
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        notificationC.icon = R.drawable.c7v;
        notificationC.flags |= 16;
        notificationC.sound = RingtoneManager.getDefaultUri(2);
        ((z) ((gd3.i) n0.c(gd3.i.class))).ga(48, notificationC);
    }
}
