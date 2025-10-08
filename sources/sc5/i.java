package sc5;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f354801d;

    /* renamed from: e */
    public final /* synthetic */ AtomicReference f354802e;

    /* renamed from: f */
    public final /* synthetic */ AtomicReference f354803f;

    /* renamed from: g */
    public final /* synthetic */ AtomicReference f354804g;

    /* renamed from: h */
    public final /* synthetic */ AtomicReference f354805h;

    /* renamed from: i */
    public final /* synthetic */ Object f354806i;

    /* renamed from: m */
    public final /* synthetic */ j f354807m;

    public i(j jVar, Context context, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, AtomicReference atomicReference4, Object obj) {
        this.f354807m = jVar;
        this.f354801d = context;
        this.f354802e = atomicReference;
        this.f354803f = atomicReference2;
        this.f354804g = atomicReference3;
        this.f354805h = atomicReference4;
        this.f354806i = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB = "";
        try {
            strB = this.f354807m.b(this.f354801d, (IBinder) this.f354802e.get());
        } catch (Throwable unused) {
            this.f354803f.set(-102);
        }
        this.f354804g.set(strB);
        try {
            this.f354801d.unbindService((ServiceConnection) this.f354805h.get());
        } catch (Throwable unused2) {
            this.f354803f.set(-103);
        }
        synchronized (this.f354806i) {
            try {
                this.f354806i.notifyAll();
            } catch (Throwable unused3) {
            }
        }
    }
}
