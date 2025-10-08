package dd;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public static final od.a f210131a = new od.a();

    public void a() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        hg.d.a();
        m2.j("MicroMsg.MBLogDelegateRegistry", "dl: load magicbrush [%d]ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public void b() {
        boolean z16;
        od.a aVar = f210131a;
        i iVar = new i(this);
        if (aVar.f317952a) {
            return;
        }
        synchronized (od.b.class) {
            if (aVar.f317952a) {
                z16 = false;
            } else {
                z16 = true;
                aVar.f317952a = true;
            }
        }
        if (z16) {
            iVar.run();
        }
    }
}
