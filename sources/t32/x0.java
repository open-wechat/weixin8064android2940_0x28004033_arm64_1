package t32;

import android.app.NotificationManager;
import android.service.notification.StatusBarNotification;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f360536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(r1 r1Var) {
        super(0);
        this.f360536d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StatusBarNotification[] activeNotifications;
        StringBuilder sb6 = new StringBuilder("[cancelAll] ");
        r1 r1Var = this.f360536d;
        sb6.append(r1Var.j());
        m2.j("Finder.GlobalPushNewXmlConsumer", sb6.toString(), null);
        NotificationManager notificationManager = (NotificationManager) a3.f181960a.getSystemService("notification");
        for (Map.Entry entry : r1Var.j().entrySet()) {
            int i16 = ((a1) entry.getValue()).f360382a;
            if (((a1) entry.getValue()).f360383b) {
                ((as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa()).l("notification-" + i16);
            } else if (notificationManager != null) {
                notificationManager.cancel(i16);
            }
        }
        r1Var.j().clear();
        r1Var.u();
        if (notificationManager != null && (activeNotifications = notificationManager.getActiveNotifications()) != null) {
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification.getNotification().extras.getBoolean("Finder.GlobalPushNewXmlConsumer", false)) {
                    notificationManager.cancel(statusBarNotification.getId());
                    m2.s("Finder.GlobalPushNewXmlConsumer", "fallback cancel(" + statusBarNotification.getId() + ')', null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
