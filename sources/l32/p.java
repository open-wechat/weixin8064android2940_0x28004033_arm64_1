package l32;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.h4;
import tw4.s4;

/* loaded from: classes2.dex */
public final class p implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f295583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f295584b;

    public p(w wVar, i1 i1Var) {
        this.f295583a = wVar;
        this.f295584b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        w1 w1Var = this.f295583a.E;
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).Ia(this.f295584b, (h4) menuItem);
    }
}
