package wo3;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a */
    public long f394120a;

    /* renamed from: b */
    public final Handler f394121b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final Runnable f394122c = new e(this);

    /* renamed from: d */
    public g f394123d;

    public f(long j16) {
        this.f394120a = j16;
    }

    public final void a() {
        Handler handler = this.f394121b;
        Runnable runnable = this.f394122c;
        handler.removeCallbacks(runnable);
        long j16 = this.f394120a;
        if (j16 < 0) {
            return;
        }
        this.f394120a = j16;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, this.f394120a);
    }
}
