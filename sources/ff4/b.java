package ff4;

import androidx.lifecycle.j0;
import kotlin.jvm.internal.i;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final j0 f228715d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f228716e;

    public b(j0 j0Var, Object obj, i iVar) {
        this.f228715d = j0Var;
        this.f228716e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f228715d.setValue(this.f228716e);
    }
}
