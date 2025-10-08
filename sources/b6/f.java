package b6;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Notification f12749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f12750f;

    public f(SystemForegroundService systemForegroundService, int i16, Notification notification) {
        this.f12750f = systemForegroundService;
        this.f12748d = i16;
        this.f12749e = notification;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f12750f.f8176h.notify(this.f12748d, this.f12749e);
    }
}
