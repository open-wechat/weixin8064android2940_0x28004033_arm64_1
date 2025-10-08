package sm3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class z implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final y f357543d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f357544e;

    public z(y callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f357543d = callback;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f357544e = true;
        h hVar = (h) this.f357543d;
        hVar.getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "innerServiceConnection onServiceConnected %s", componentName);
        l lVar = hVar.f357502a;
        lVar.f357519t.d();
        lVar.f357510h = 0;
        ReentrantLock reentrantLock = lVar.f357511i;
        reentrantLock.lock();
        ArrayList arrayList = lVar.f357513n;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((mm3.f) it.next()).a();
            }
            arrayList.clear();
        }
        qm3.b bVar = lVar.f357509g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        qm3.b bVar2 = lVar.f357509g;
        bVar.f338138c = jCurrentTimeMillis - bVar2.f338137b;
        bVar2.f338137b = 0L;
        reentrantLock.unlock();
        lVar.f357516q = true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f357544e = false;
        h hVar = (h) this.f357543d;
        hVar.getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "innerServiceConnection onServiceDisconnected %s", componentName);
        l lVar = hVar.f357502a;
        lVar.aa();
        lVar.f357516q = false;
    }
}
