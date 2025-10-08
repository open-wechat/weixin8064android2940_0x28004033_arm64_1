package b6;

import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f12752e;

    public g(SystemForegroundService systemForegroundService, int i16) {
        this.f12752e = systemForegroundService;
        this.f12751d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f12752e.f8176h.cancel(this.f12751d);
    }
}
