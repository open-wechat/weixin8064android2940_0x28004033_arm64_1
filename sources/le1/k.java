package le1;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final WeakReference f297967d;

    public k(j toast) {
        o.g(toast, "toast");
        this.f297967d = new WeakReference(toast);
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = (j) this.f297967d.get();
        if (jVar != null) {
            jVar.dismiss();
        }
    }
}
