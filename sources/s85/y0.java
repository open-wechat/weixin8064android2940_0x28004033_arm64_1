package s85;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.r6;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import r53.i3;

/* loaded from: classes13.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ de4.t f354023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context, String str, de4.t tVar) {
        super(1);
        this.f354021d = context;
        this.f354022e = str;
        this.f354023f = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        Intent intent = (Intent) obj;
        if (intent != null) {
            Context context = this.f354021d;
            String otherUserName = this.f354022e;
            de4.t tVar = this.f354023f;
            z85.b bVar = z85.b.f442850a;
            boolean z16 = tVar == de4.t.MP_ROOM_TYPE_VIDEO;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(otherUserName, "otherUserName");
            RemoteViews remoteViewsB = bVar.b(otherUserName, z16, false);
            RemoteViews remoteViewsB2 = bVar.b(otherUserName, z16, true);
            String strH = tl3.i0.h(otherUserName);
            PendingIntent activity = wk5.i0.n(Build.MANUFACTURER, "vivo", true) ? PendingIntent.getActivity(a3.f181960a, 0, intent, eo.g0.a(134217728) | 67108864) : PendingIntent.getActivity(a3.f181960a, 0, intent, eo.g0.a(134217728));
            s3.j0 j0Var = new s3.j0(context, strH);
            j0Var.f351600j = 1;
            j0Var.f351608r = "call";
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            j0Var.f351597g = activity;
            notification.icon = R.drawable.c7v;
            j0Var.g(a3.f181960a.getString(R.string.f46503xr));
            String string = a3.f181964e.getString(z16 ? R.string.f49214kc3 : R.string.f49213kc2);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(otherUserName, true);
            String strH1 = d3VarN != null ? d3VarN.h1() : null;
            ((o53.a) u0Var).getClass();
            j0Var.f(nt0.x1.c(strH1) + string);
            j0Var.h(2, true);
            j0Var.h(16, true);
            if (!eo.h.c(31) || a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                j0Var.f351611u = remoteViewsB;
                j0Var.f351612v = remoteViewsB2;
            } else if (eo.e0.b()) {
                j0Var.f351611u = remoteViewsB;
                j0Var.f351612v = remoteViewsB2;
                j0Var.l(new s3.p0());
            } else if (ho.b.a()) {
                j0Var.f351611u = remoteViewsB;
                j0Var.f351612v = remoteViewsB2;
            }
            if (eo.h.c(34)) {
                Object systemService = context.getSystemService("notification");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                if (((NotificationManager) systemService).canUseFullScreenIntent()) {
                    j0Var.i(activity, true);
                } else {
                    Intent data = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT").setData(Uri.parse("package:" + a3.f181961b));
                    data.addFlags(268435456);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(data);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/voipmp/v2/notify/VoIPMPVoIPNotificationHelper", "voipNotify", "(Landroid/content/Context;Ljava/lang/String;ZLandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/voipmp/v2/notify/VoIPMPVoIPNotificationHelper", "voipNotify", "(Landroid/content/Context;Ljava/lang/String;ZLandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } else {
                j0Var.i(activity, true);
            }
            Notification notificationC = j0Var.c();
            kotlin.jvm.internal.o.f(notificationC, "build(...)");
            notificationC.flags |= 4;
            m2.j("MicroMsg.VoIPMPVoIPNotificationHelper", "voip notify it ", null);
            ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).m(41, notificationC, true);
            z85.b.f442854e = System.currentTimeMillis();
            if (tl3.f0.j() && eo.e0.g()) {
                Context context2 = a3.f181960a;
                tl3.i0 i0Var = tl3.i0.f365530a;
                a3.f181960a.grantUriPermission("com.android.systemui", com.tencent.mm.sdk.platformtools.i1.b(context2, r6.j(new File(tl3.i0.j(otherUserName).h()))), 1);
            }
            z85.b.f442855f = true;
            z85.b.f442856g.alive();
            com.tencent.mm.plugin.voipmp.platform.c cVar = com.tencent.mm.plugin.voipmp.platform.c.f167268b;
            de4.m mVar = de4.m.VoIPMPIlinkSDKStatTypeNotifyAction;
            de4.l lVar = new de4.l();
            lVar.f210704d = de4.c0.ACTION_TYPE_INCOMING_SHOW_NOTIFICATION;
            lVar.f210710m[1] = true;
            cVar.a(mVar, lVar);
        }
        return oh5.f0.f319900a;
    }
}
