package qi2;

import android.view.MenuItem;
import qo4.w1;
import tw4.h4;
import tw4.s4;

/* loaded from: classes2.dex */
public final class h0 implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f337329a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f337330b;

    public h0(w1 w1Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f337329a = w1Var;
        this.f337330b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) this.f337329a).Ia(this.f337330b, (h4) menuItem);
    }
}
