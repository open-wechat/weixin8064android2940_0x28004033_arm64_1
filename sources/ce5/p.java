package ce5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class p implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f23294d = new n(this, Looper.getMainLooper());

    public p(m mVar) {
    }

    @Override // ce5.a
    public void a(de5.l lVar) {
        this.f23294d.postDelayed(lVar, lVar.getDelay(TimeUnit.MILLISECONDS));
    }
}
