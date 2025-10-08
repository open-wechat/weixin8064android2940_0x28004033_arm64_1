package pl;

import com.tencent.mm.booter.notification.queue.NotificationQueue$ParcelNotificationQueue;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a */
    public NotificationQueue$ParcelNotificationQueue f328104a;

    public synchronized void a() {
        if (this.f328104a == null) {
            this.f328104a = new NotificationQueue$ParcelNotificationQueue();
        }
        this.f328104a.size();
    }

    public void b() {
        NotificationQueue$ParcelNotificationQueue notificationQueue$ParcelNotificationQueue = this.f328104a;
        if (notificationQueue$ParcelNotificationQueue == null) {
            return;
        }
        notificationQueue$ParcelNotificationQueue.size();
        if (this.f328104a.isEmpty()) {
            r4 r4Var = (r4) u2.j();
            r4Var.getClass();
            r4Var.putString("com.tencent.preference.notification.queue", "");
            if (this.f328104a == null) {
                a();
            }
            this.f328104a.size();
        }
    }
}
