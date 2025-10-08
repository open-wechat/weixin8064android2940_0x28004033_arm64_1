package r44;

import ht4.o0;
import ht4.u0;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class c implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f341976d;

    public c(h54.b observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f341976d = new WeakReference(observer);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        h54.b bVar = (h54.b) this.f341976d.get();
        if (bVar != null) {
            if (str == null) {
                str = "";
            }
            h54.b.e0(bVar, str, u0Var != null ? u0Var.f264843b : -1, null, 4, null);
        }
    }
}
