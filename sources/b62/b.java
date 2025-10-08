package b62;

import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f12765d;

    public b(c cVar) {
        this.f12765d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f12765d.f12768c.entrySet().iterator();
        while (it.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it.next()).getValue()).cancel();
        }
    }
}
