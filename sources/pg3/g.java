package pg3;

import ht4.x0;
import ht4.y0;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class g implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f327110d;

    public g(x0 x0Var) {
        this.f327110d = new WeakReference(x0Var);
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        WeakReference weakReference = this.f327110d;
        if (weakReference.get() != null) {
            ((x0) weakReference.get()).g(i16, y0Var, obj);
        }
    }
}
