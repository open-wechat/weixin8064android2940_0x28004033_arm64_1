package oz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f323197d;

    public b(e eVar) {
        this.f323197d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f323197d.f323209o.f323259n.a(new a(this, SystemClock.elapsedRealtime()));
    }
}
