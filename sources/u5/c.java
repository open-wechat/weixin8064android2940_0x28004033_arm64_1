package u5;

import t5.f0;
import t5.h0;
import t5.i0;
import t5.j0;

/* loaded from: classes11.dex */
public class c implements j0 {

    /* renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.j0 f369921c = new androidx.lifecycle.j0();

    /* renamed from: d, reason: collision with root package name */
    public final e6.m f369922d = new e6.m();

    public c() {
        a(j0.f361493b);
    }

    public void a(i0 i0Var) {
        this.f369921c.postValue(i0Var);
        boolean z16 = i0Var instanceof h0;
        e6.m mVar = this.f369922d;
        if (z16) {
            mVar.i((h0) i0Var);
        } else if (i0Var instanceof f0) {
            mVar.j(((f0) i0Var).f361483a);
        }
    }
}
