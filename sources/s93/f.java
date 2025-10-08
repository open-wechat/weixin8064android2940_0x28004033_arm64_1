package s93;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public h f354106c;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f354104a = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public long f354107d = 10000;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f354105b = new e(this);

    public final void a(long j16) {
        if (j16 < 0) {
            return;
        }
        this.f354107d = j16;
        Handler handler = this.f354104a;
        Runnable runnable = this.f354105b;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, this.f354107d);
    }
}
