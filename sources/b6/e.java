package b6;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Notification f12745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12746f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f12747g;

    public e(SystemForegroundService systemForegroundService, int i16, Notification notification, int i17) {
        this.f12747g = systemForegroundService;
        this.f12744d = i16;
        this.f12745e = notification;
        this.f12746f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = Build.VERSION.SDK_INT;
        Notification notification = this.f12745e;
        int i17 = this.f12744d;
        SystemForegroundService systemForegroundService = this.f12747g;
        if (i16 >= 29) {
            systemForegroundService.startForeground(i17, notification, this.f12746f);
        } else {
            systemForegroundService.startForeground(i17, notification);
        }
    }
}
