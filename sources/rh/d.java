package rh;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import vi.j;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f345921d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f345922e;

    /* renamed from: f, reason: collision with root package name */
    public final String f345923f;

    /* renamed from: g, reason: collision with root package name */
    public final IBackgroundStatefulOwner f345924g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f345925h;

    /* renamed from: i, reason: collision with root package name */
    public final b f345926i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f345927m;

    public d(String name, IBackgroundStatefulOwner backgroundOwner, ArrayList trimCallback, b config, boolean z16) {
        o.g(name, "name");
        o.g(backgroundOwner, "backgroundOwner");
        o.g(trimCallback, "trimCallback");
        o.g(config, "config");
        this.f345923f = name;
        this.f345924g = backgroundOwner;
        this.f345925h = trimCallback;
        this.f345926i = config;
        this.f345927m = z16;
        HandlerThread handlerThreadB = vi.g.b();
        o.f(handlerThreadB, "MatrixHandlerThread.getDefaultHandlerThread()");
        this.f345921d = new Handler(handlerThreadB.getLooper());
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f345922e;
        if (i16 >= this.f345926i.f345919b.size()) {
            j.b("Matrix.TrimMemoryNotifier", "index[" + i16 + "] out of bounds[" + this.f345926i.f345919b.size() + ']', new Object[0]);
            return;
        }
        StringBuilder sb6 = new StringBuilder("!!![");
        sb6.append(this.f345923f);
        sb6.append("] trim timeout [");
        int i17 = i16 + 1;
        sb6.append(i17);
        sb6.append('/');
        sb6.append(this.f345926i.f345919b.size());
        sb6.append("] ");
        sb6.append((Long) this.f345926i.f345919b.get(i16));
        j.c("Matrix.TrimMemoryNotifier", sb6.toString(), new Object[0]);
        i.f345935c.d(this.f345925h);
        if (i17 < this.f345926i.f345919b.size()) {
            this.f345922e = i17;
            Object obj = this.f345926i.f345919b.get(i17);
            o.f(obj, "config.delayMillis[nextIndex]");
            long jLongValue = ((Number) obj).longValue();
            this.f345921d.postDelayed(this, jLongValue);
            j.c("Matrix.TrimMemoryNotifier", "...[" + this.f345923f + "] trim delay[" + (i17 + 1) + '/' + this.f345926i.f345919b.size() + "] " + jLongValue, new Object[0]);
        }
    }
}
