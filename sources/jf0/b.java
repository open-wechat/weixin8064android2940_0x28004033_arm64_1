package jf0;

import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WakerLock f279588d;

    public b(WakerLock wakerLock) {
        this.f279588d = null;
        this.f279588d = wakerLock;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (h.f279611c) {
            d dVar = (d) h.f279609a.get(this.f279588d.hashCode());
            if (dVar != null) {
                m2.s("MicroMsg.WakeLockManager", "wakerlock held too long: [%d,%d] @[%s] force to unlock it. state: %s", Integer.valueOf(this.f279588d.hashCode()), Integer.valueOf(this.f279588d.innerWakeLockHashCode()), this.f279588d.getCreatePosStackLine(), dVar.a());
            } else {
                m2.s("MicroMsg.WakeLockManager", "wakerlock held too long: [%d,%d] @[%s] force to unlock it. state: %s", Integer.valueOf(this.f279588d.hashCode()), Integer.valueOf(this.f279588d.innerWakeLockHashCode()), this.f279588d.getCreatePosStackLine(), "#lost-trace-state#");
            }
            this.f279588d.unLock();
        }
    }
}
