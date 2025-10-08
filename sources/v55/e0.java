package v55;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class e0 {

    /* renamed from: d */
    public static final long f378907d;

    /* renamed from: e */
    public static final long f378908e;

    /* renamed from: a */
    public final Handler f378909a;

    /* renamed from: b */
    public long f378910b = 0;

    /* renamed from: c */
    public int f378911c = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f378907d = timeUnit.toMillis(5L);
        f378908e = timeUnit.toMillis(10L);
    }

    public e0(Looper looper) {
        this.f378909a = new d0(this, looper);
    }

    public void a() {
        this.f378909a.sendEmptyMessageDelayed(1, f378907d);
    }
}
