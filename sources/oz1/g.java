package oz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f323212d;

    public g(h hVar) {
        this.f323212d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f323212d.f323221o.f323259n.a(new f(this, SystemClock.elapsedRealtime()));
    }
}
