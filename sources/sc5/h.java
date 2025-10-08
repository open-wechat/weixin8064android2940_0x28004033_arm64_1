package sc5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public class h implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ AtomicReference f354798d;

    /* renamed from: e */
    public final /* synthetic */ AtomicReference f354799e;

    /* renamed from: f */
    public final /* synthetic */ Object f354800f;

    public h(j jVar, AtomicReference atomicReference, AtomicReference atomicReference2, Object obj) {
        this.f354798d = atomicReference;
        this.f354799e = atomicReference2;
        this.f354800f = obj;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f354798d.set(iBinder);
        this.f354799e.set(this);
        synchronized (this.f354800f) {
            try {
                this.f354800f.notifyAll();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
