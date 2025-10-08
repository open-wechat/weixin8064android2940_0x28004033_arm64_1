package pz1;

import com.tencent.mm.sdk.platformtools.d4;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class u implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f331915d;

    public u(Runnable runnable) {
        this.f331915d = new WeakReference(runnable);
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Runnable runnable = (Runnable) this.f331915d.get();
        if (runnable == null) {
            return false;
        }
        runnable.run();
        return true;
    }
}
