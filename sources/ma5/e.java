package ma5;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class e implements f65.a {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f303712a;

    public e(q3 q3Var) {
        this.f303712a = q3Var;
    }

    @Override // f65.a
    public void a() {
        this.f303712a.removeCallbacksAndMessages(null);
    }

    @Override // f65.a
    public Looper getLooper() {
        return this.f303712a.getLooper();
    }

    @Override // f65.a
    public void post(Runnable runnable) {
        this.f303712a.post(runnable);
    }

    @Override // f65.a
    public void postDelayed(Runnable runnable, long j16) {
        this.f303712a.postDelayed(runnable, j16);
    }
}
