package l84;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.core.graphics.drawable.IconCompat;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.TingNotificationProxy;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppBroadcastReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import eo.g0;
import gf5.bc0;
import gf5.gc0;
import java.util.Arrays;
import rd5.t0;
import rd5.u0;
import s3.d0;
import s3.e0;
import s3.j0;

/* loaded from: classes9.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Service f296726a;

    /* renamed from: b, reason: collision with root package name */
    public final g84.c f296727b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakPtr f296728c;

    /* renamed from: d, reason: collision with root package name */
    public int f296729d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f296730e;

    public t(Service context, g84.c cVar, WeakPtr weakPtr) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f296726a = context;
        this.f296727b = cVar;
        this.f296728c = weakPtr;
        this.f296730e = oh5.h.a(new r(this));
    }

    public final void a() {
        try {
            m2.j("MicroMsg.TingPlayAppNotificationManager", "cancelNotification", null);
            ((NotificationManager) ((oh5.n) this.f296730e).getValue()).cancel(c());
            this.f296726a.stopForeground(true);
        } catch (Exception e16) {
            m2.n("MicroMsg.TingPlayAppNotificationManager", e16, "cancelNotification exception", new Object[0]);
        }
    }

    public final PendingIntent b(int i16) {
        Service service = this.f296726a;
        Intent intent = new Intent(service, (Class<?>) TingPlayAppBroadcastReceiver.class);
        intent.putExtra("com.tencent.mm.ting.ActionCode", i16);
        PendingIntent broadcast = PendingIntent.getBroadcast(service, i16, intent, 201326592);
        kotlin.jvm.internal.o.f(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final int c() {
        bc0 bc0VarQ;
        g84.c cVar = this.f296727b;
        if (cVar == null || (bc0VarQ = cVar.q()) == null) {
            return 0;
        }
        return bc0VarQ.f238585d;
    }

    public final void d(gc0 playingInfo, int i16, String title, String description, Bitmap bitmap, MediaSessionCompat$Token sessionToken) throws Resources.NotFoundException {
        PendingIntent activity;
        bc0 bc0VarQ;
        bc0 bc0VarQ2;
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(sessionToken, "sessionToken");
        if (i16 == 0 || i16 == 1) {
            m2.j("MicroMsg.TingPlayAppNotificationManager", "updateSystemNotification state = " + i16 + ", just cancel", null);
            a();
            return;
        }
        String packageName = this.f296726a.getPackageName();
        kotlin.jvm.internal.o.f(packageName, "getPackageName(...)");
        j0 j0Var = new j0(this.f296726a, packageName);
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f351610t = -1;
        j0Var.h(2, true);
        j0Var.f351600j = 2;
        j0Var.e(false);
        j0Var.C = true;
        j0Var.g(title);
        j0Var.f(description);
        if (bitmap != null) {
            j0Var.j(bitmap);
        }
        j0Var.f351604n = 0;
        j0Var.f351605o = 0;
        j0Var.f351606p = false;
        g70.f fVar = (g70.f) ((h70.j) n0.c(h70.j.class));
        Service service = this.f296726a;
        boolean zYa = fVar.ya(service);
        g84.c cVar = this.f296727b;
        if (zYa) {
            Intent intent = new Intent(service, (Class<?>) TingPlayAppBroadcastReceiver.class);
            intent.putExtra("com.tencent.mm.ting.ActionCode", 5);
            intent.putExtra("com.tent.mm.ting.PlayAppId", (cVar == null || (bc0VarQ2 = cVar.q()) == null) ? null : Integer.valueOf(bc0VarQ2.f238585d));
            activity = PendingIntent.getBroadcast(service, 5, intent, g0.a(134217728));
            kotlin.jvm.internal.o.f(activity, "getBroadcast(...)");
        } else {
            Intent intent2 = new Intent(service, (Class<?>) TingNotificationProxy.class);
            intent2.putExtra("com.tent.mm.ting.PlayAppId", (cVar == null || (bc0VarQ = cVar.q()) == null) ? null : Integer.valueOf(bc0VarQ.f238585d));
            activity = PendingIntent.getActivity(service, 52, intent2, g0.a(134217728));
            kotlin.jvm.internal.o.f(activity, "getActivity(...)");
        }
        j0Var.f351597g = activity;
        PendingIntent pendingIntentB = b(1);
        Service service2 = this.f296726a;
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6p), service2.getString(R.string.f48421h51), pendingIntentB).a());
        if (i16 == 3) {
            e0 e0VarA = new d0(IconCompat.d(service2, R.drawable.c6n), service2.getString(R.string.h4z), b(2)).a();
            if (this.f296729d != i16) {
                m2.j("MicroMsg.TingPlayAppNotificationManager", "setupNotificationAction actionCode = 2, title = " + ((Object) e0VarA.f351573i), null);
            }
            j0Var.b(e0VarA);
        } else {
            e0 e0VarA2 = new d0(IconCompat.d(service2, R.drawable.c6o), service2.getString(R.string.f48420h50), b(4)).a();
            if (this.f296729d != i16) {
                m2.j("MicroMsg.TingPlayAppNotificationManager", "setupNotificationAction actionCode = 4, title = " + ((Object) e0VarA2.f351573i), null);
            }
            j0Var.b(e0VarA2);
        }
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6m), service2.getString(R.string.h4y), b(3)).a());
        w4.b bVar = new w4.b();
        bVar.f388869c = sessionToken;
        bVar.f388868b = Arrays.copyOf(new int[]{0, 1, 2}, 3);
        j0Var.l(bVar);
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 26) {
            String packageName2 = this.f296726a.getPackageName();
            kotlin.jvm.internal.o.f(packageName2, "getPackageName(...)");
            j0Var.f351614x = packageName2;
            NotificationManager notificationManager = (NotificationManager) ((oh5.n) this.f296730e).getValue();
            String packageName3 = this.f296726a.getPackageName();
            kotlin.jvm.internal.o.f(packageName3, "getPackageName(...)");
            if (notificationManager.getNotificationChannel(packageName3) == null) {
                String packageName4 = this.f296726a.getPackageName();
                kotlin.jvm.internal.o.f(packageName4, "getPackageName(...)");
                String string = this.f296726a.getString(R.string.m_v);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                NotificationChannel notificationChannel = new NotificationChannel(packageName4, string, 2);
                String string2 = this.f296726a.getString(R.string.m_u);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                notificationChannel.setDescription(string2);
                ((NotificationManager) ((oh5.n) this.f296730e).getValue()).createNotificationChannel(notificationChannel);
            }
        }
        if (i16 == 2) {
            j0Var.h(2, false);
            u0 u0Var = t0.f344539d;
            s sVar = new s(this);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(sVar, 20L, false);
        }
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        if (i16 != 2) {
            if (i17 >= 30) {
                this.f296726a.startForeground(c(), notificationC, 2);
            } else {
                this.f296726a.startForeground(c(), notificationC);
            }
        }
        ((NotificationManager) ((oh5.n) this.f296730e).getValue()).notify(c(), notificationC);
        this.f296729d = i16;
    }
}
