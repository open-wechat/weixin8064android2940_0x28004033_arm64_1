package i84;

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
import b94.n1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.TingNotificationProxy;
import com.tencent.mm.plugin.ting.notification.TingBroadcastReceiver1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import eo.g0;
import gf5.gc0;
import java.util.Arrays;
import rd5.t0;
import rd5.u0;
import s3.d0;
import s3.e0;
import s3.j0;

/* loaded from: classes9.dex */
public abstract class h implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Service f268341a;

    /* renamed from: b, reason: collision with root package name */
    public final g74.a f268342b;

    /* renamed from: c, reason: collision with root package name */
    public WeakPtr f268343c;

    /* renamed from: d, reason: collision with root package name */
    public int f268344d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f268345e;

    public h(Service context, g74.a tingBizType, WeakPtr weakPtr) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f268341a = context;
        this.f268342b = tingBizType;
        this.f268343c = weakPtr;
        this.f268345e = oh5.h.a(new f(this));
    }

    public void a() {
        try {
            m2.j("MicroMsg.TingPlayAppBaseNotificationManager", "cancelNotification", null);
            ((NotificationManager) ((oh5.n) this.f268345e).getValue()).cancel(c());
            this.f268341a.stopForeground(true);
        } catch (Exception e16) {
            m2.n("MicroMsg.TingPlayAppBaseNotificationManager", e16, "cancelNotification exception", new Object[0]);
        }
    }

    public final PendingIntent b(int i16) {
        Service service = this.f268341a;
        Intent intent = new Intent(service, (Class<?>) TingBroadcastReceiver1.class);
        intent.putExtra("com.tencent.mm.ting.ActionCode", i16);
        PendingIntent broadcast = PendingIntent.getBroadcast(service, i16, intent, 201326592);
        kotlin.jvm.internal.o.f(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public abstract int c();

    public abstract int[] d();

    public void e(gc0 playingInfo, int i16, String title, String description, Bitmap bitmap, MediaSessionCompat$Token sessionToken) throws Resources.NotFoundException {
        PendingIntent activity;
        do5.g gVar;
        do5.g gVar2;
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(sessionToken, "sessionToken");
        if (i16 == 0 || i16 == 1) {
            m2.j("MicroMsg.TingPlayAppBaseNotificationManager", "updateSystemNotification state = " + i16 + ", just cancel", null);
            a();
            return;
        }
        String packageName = this.f268341a.getPackageName();
        kotlin.jvm.internal.o.f(packageName, "getPackageName(...)");
        j0 j0Var = new j0(this.f268341a, packageName);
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
        Service service = this.f268341a;
        boolean zYa = fVar.ya(service);
        g74.a aVar = this.f268342b;
        if (zYa) {
            Intent intent = new Intent(service, (Class<?>) TingBroadcastReceiver1.class);
            intent.putExtra("com.tencent.mm.ting.ActionCode", 5);
            intent.putExtra("com.tent.mm.ting.TingBizType", aVar.f236598d);
            WeakPtr weakPtr = this.f268343c;
            intent.putExtra("com.tent.mm.ting.PlayAppId", (weakPtr == null || (gVar2 = (n1) weakPtr.lock()) == null) ? null : Integer.valueOf(((do5.i) gVar2).getAppId().f238585d));
            activity = PendingIntent.getBroadcast(service, 5, intent, g0.a(134217728));
            kotlin.jvm.internal.o.f(activity, "getBroadcast(...)");
        } else {
            Intent intent2 = new Intent(service, (Class<?>) TingNotificationProxy.class);
            WeakPtr weakPtr2 = this.f268343c;
            intent2.putExtra("com.tent.mm.ting.PlayAppId", (weakPtr2 == null || (gVar = (n1) weakPtr2.lock()) == null) ? null : Integer.valueOf(((do5.i) gVar).getAppId().f238585d));
            intent2.putExtra("com.tent.mm.ting.TingBizType", aVar.f236598d);
            activity = PendingIntent.getActivity(service, 52, intent2, g0.a(134217728));
            kotlin.jvm.internal.o.f(activity, "getActivity(...)");
        }
        j0Var.f351597g = activity;
        PendingIntent pendingIntentB = b(1);
        Service service2 = this.f268341a;
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6p), service2.getString(R.string.f48421h51), pendingIntentB).a());
        if (i16 == 3) {
            e0 e0VarA = new d0(IconCompat.d(service2, R.drawable.c6n), service2.getString(R.string.h4z), b(2)).a();
            if (this.f268344d != i16) {
                m2.j("MicroMsg.TingPlayAppBaseNotificationManager", "setupNotificationAction actionCode = 2, title = " + ((Object) e0VarA.f351573i), null);
            }
            j0Var.b(e0VarA);
        } else {
            e0 e0VarA2 = new d0(IconCompat.d(service2, R.drawable.c6o), service2.getString(R.string.f48420h50), b(4)).a();
            if (this.f268344d != i16) {
                m2.j("MicroMsg.TingPlayAppBaseNotificationManager", "setupNotificationAction actionCode = 4, title = " + ((Object) e0VarA2.f351573i), null);
            }
            j0Var.b(e0VarA2);
        }
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6m), service2.getString(R.string.h4y), b(3)).a());
        w4.b bVar = new w4.b();
        bVar.f388869c = sessionToken;
        int[] iArrD = d();
        bVar.f388868b = Arrays.copyOf(iArrD, iArrD.length);
        j0Var.l(bVar);
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 26) {
            String packageName2 = this.f268341a.getPackageName();
            kotlin.jvm.internal.o.f(packageName2, "getPackageName(...)");
            j0Var.f351614x = packageName2;
            NotificationManager notificationManager = (NotificationManager) ((oh5.n) this.f268345e).getValue();
            String packageName3 = this.f268341a.getPackageName();
            kotlin.jvm.internal.o.f(packageName3, "getPackageName(...)");
            if (notificationManager.getNotificationChannel(packageName3) == null) {
                String packageName4 = this.f268341a.getPackageName();
                kotlin.jvm.internal.o.f(packageName4, "getPackageName(...)");
                String string = this.f268341a.getString(R.string.m_v);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                NotificationChannel notificationChannel = new NotificationChannel(packageName4, string, 2);
                String string2 = this.f268341a.getString(R.string.m_u);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                notificationChannel.setDescription(string2);
                ((NotificationManager) ((oh5.n) this.f268345e).getValue()).createNotificationChannel(notificationChannel);
            }
        }
        if (i16 == 2) {
            j0Var.h(2, false);
            u0 u0Var = t0.f344539d;
            g gVar3 = new g(this);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(gVar3, 20L, false);
        }
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        if (i16 != 2) {
            if (i17 >= 30) {
                this.f268341a.startForeground(c(), notificationC, 2);
            } else {
                this.f268341a.startForeground(c(), notificationC);
            }
        }
        ((NotificationManager) ((oh5.n) this.f268345e).getValue()).notify(c(), notificationC);
        this.f268344d = i16;
    }
}
