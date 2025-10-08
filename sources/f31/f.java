package f31;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dd.k;

/* loaded from: classes8.dex */
public class f extends k {
    @Override // dd.k
    public void a() {
        super.a();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        hg.d.b("gamelog_delegate");
        m2.j("MicroMsg.MBLogDelegateRegistryWC", "dl: load gamelog_delegate [%d]ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
