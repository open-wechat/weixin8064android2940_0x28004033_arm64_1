package rh;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import vi.j;

/* loaded from: classes11.dex */
public final class h implements ComponentCallbacks2 {

    /* renamed from: d, reason: collision with root package name */
    public long f345931d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f345932e;

    public h() {
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new e(this));
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f345931d < TimeUnit.MINUTES.toMillis(this.f345932e + 1) || this.f345932e >= 10) {
            j.f("Matrix.TrimMemoryNotifier", "onLowMemory skip for frequency", new Object[0]);
            return;
        }
        this.f345931d = jCurrentTimeMillis;
        this.f345932e++;
        j.b("Matrix.TrimMemoryNotifier", "onLowMemory post", new Object[0]);
        vi.g.a().post(f.f345929d);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        if (i16 <= 15) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f345931d < TimeUnit.MINUTES.toMillis(this.f345932e + 1) || this.f345932e >= 10) {
                j.f("Matrix.TrimMemoryNotifier", "onLowMemory skip for frequency", new Object[0]);
                return;
            }
            this.f345931d = jCurrentTimeMillis;
            this.f345932e++;
            j.b("Matrix.TrimMemoryNotifier", "onTrimMemory post: " + i16, new Object[0]);
            vi.g.a().post(new g(i16));
        }
    }
}
