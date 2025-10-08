package eh3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import l44.a0;
import nt0.w1;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f221333d;

    public e(h hVar) {
        this.f221333d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (System.currentTimeMillis() - ((Long) j1.u().d().m(y2.USERINFO_READERAPP_REPORT_TIMESTAMP_LONG, 0L)).longValue() >= 604800000) {
            j1.i();
            boolean z16 = x8.q1((Integer) j1.u().d().l(15, null)) != 0;
            h hVar = this.f221333d;
            if (z16) {
                h.aa(hVar);
            } else {
                j1.d().a(138, hVar.f221336d);
            }
        }
        if (((a0) n0.c(a0.class)).isTeenMode() == w1.F() && ((a0) n0.c(a0.class)).isTeenMode()) {
            ((t0) t0.f344539d).j(new f(false), 5000L);
        }
    }
}
