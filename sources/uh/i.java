package uh;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import com.tencent.matrix.lifecycle.k;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import vi.j;

/* loaded from: classes11.dex */
public class i extends e implements k {

    /* renamed from: e */
    public final long f372949e;

    /* renamed from: g */
    public h f372951g;

    /* renamed from: h */
    public g f372952h;

    /* renamed from: i */
    public final List f372953i = new LinkedList();

    /* renamed from: m */
    public final Runnable f372954m = new f(this);

    /* renamed from: f */
    public final Handler f372950f = new Handler(wh.d.f391947d.getLooper());

    public i(long j16) {
        this.f372949e = j16;
    }

    public void a(Application application) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ProcessExplicitBackgroundOwner.INSTANCE.observeForever(this);
        application.registerActivityLifecycleCallbacks(this);
        j.c("matrix.LeakMonitorDefault", "start", new Object[0]);
        Activity activityA = wh.b.a();
        if (activityA != null) {
            d dVar = new d(this, activityA.hashCode(), new c());
            dVar.b();
            synchronized (this.f372947d) {
                ((LinkedList) this.f372947d).add(dVar);
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f372950f.removeCallbacks(this.f372954m);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f372950f.postDelayed(this.f372954m, this.f372949e);
    }
}
