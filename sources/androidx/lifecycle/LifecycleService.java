package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes11.dex */
public class LifecycleService extends Service implements y {

    /* renamed from: d */
    public final z0 f7258d = new z0(this);

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f7258d.f7345a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f7258d.a(m.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f7258d.a(m.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m mVar = m.ON_STOP;
        z0 z0Var = this.f7258d;
        z0Var.a(mVar);
        z0Var.a(m.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i16) {
        this.f7258d.a(m.ON_START);
        super.onStart(intent, i16);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        return super.onStartCommand(intent, i16, i17);
    }
}
