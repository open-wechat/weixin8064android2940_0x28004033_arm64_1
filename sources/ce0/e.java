package ce0;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public enum e implements Choreographer.FrameCallback {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public Choreographer f23157d;

    /* renamed from: e, reason: collision with root package name */
    public long f23158e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final Object f23159f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public boolean f23160g = false;

    e() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        long millis = TimeUnit.NANOSECONDS.toMillis(j16);
        long j17 = this.f23158e;
        if (j17 <= 0 || millis - j17 > 500) {
            this.f23158e = millis;
        }
        if (this.f23160g) {
            h().postFrameCallback(this);
        }
    }

    public final Choreographer h() {
        if (this.f23157d == null) {
            synchronized (this) {
                if (this.f23157d == null) {
                    if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                        new Handler(Looper.getMainLooper()).post(new d(this));
                        try {
                            synchronized (this.f23159f) {
                                this.f23159f.wait();
                            }
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        this.f23157d = Choreographer.getInstance();
                    }
                }
            }
        }
        return this.f23157d;
    }

    public void i() {
        this.f23158e = 0L;
        this.f23160g = false;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.Metronome", "[stop] stack:%s", new c4());
        h().removeFrameCallback(this);
    }
}
