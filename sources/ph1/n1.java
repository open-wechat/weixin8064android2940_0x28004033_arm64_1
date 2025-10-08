package ph1;

import android.view.MenuItem;
import tw4.h4;
import tw4.t4;

/* loaded from: classes7.dex */
public final class n1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f327246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327247e;

    public n1(h4 h4Var, jh1.f0 f0Var) {
        this.f327246d = h4Var;
        this.f327247e = f0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (kotlin.jvm.internal.o.b(this.f327246d, menuItem)) {
            jh1.i1.f279987a.i(this.f327247e.f279950i);
        }
    }
}
