package sa;

import android.content.BroadcastReceiver;
import android.content.Intent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class u {

    /* renamed from: a */
    public final Intent f354199a;

    /* renamed from: b */
    public final BroadcastReceiver.PendingResult f354200b;

    /* renamed from: c */
    public boolean f354201c = false;

    /* renamed from: d */
    public final ScheduledFuture f354202d;

    public u(Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f354199a = intent;
        this.f354200b = pendingResult;
        this.f354202d = scheduledExecutorService.schedule(new v(this, intent), 9500L, TimeUnit.MILLISECONDS);
    }

    public final synchronized void a() {
        if (!this.f354201c) {
            this.f354200b.finish();
            this.f354202d.cancel(false);
            this.f354201c = true;
        }
    }
}
