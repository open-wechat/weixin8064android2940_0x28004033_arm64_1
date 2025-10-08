package qi2;

import android.view.MenuItem;
import qo4.w1;
import tw4.h4;
import tw4.t4;
import wq4.om2;

/* loaded from: classes2.dex */
public final class g0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f337317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f337318e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ om2 f337319f;

    public g0(w1 w1Var, j0 j0Var, om2 om2Var) {
        this.f337317d = w1Var;
        this.f337318e = j0Var;
        this.f337319f = om2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        f0 f0Var = new f0(this.f337318e, this.f337319f);
        ((com.tencent.mm.pluginsdk.forward.m) this.f337317d).Fa((h4) menuItem, f0Var);
    }
}
