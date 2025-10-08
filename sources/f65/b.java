package f65;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes4.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f226141a;

    public b(Handler handler) {
        this.f226141a = handler;
    }

    @Override // f65.a
    public void a() {
        this.f226141a.removeCallbacksAndMessages(null);
    }

    @Override // f65.a
    public Looper getLooper() {
        return this.f226141a.getLooper();
    }

    @Override // f65.a
    public void post(Runnable runnable) {
        this.f226141a.post(runnable);
    }

    @Override // f65.a
    public void postDelayed(Runnable runnable, long j16) {
        this.f226141a.postDelayed(runnable, j16);
    }
}
