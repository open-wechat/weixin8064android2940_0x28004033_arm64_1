package l32;

import android.view.MenuItem;
import qo4.w1;
import tw4.h4;
import tw4.t4;
import wq4.om2;

/* loaded from: classes2.dex */
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f295581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ om2 f295582e;

    public o(w wVar, om2 om2Var) {
        this.f295581d = wVar;
        this.f295582e = om2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        w wVar = this.f295581d;
        w1 w1Var = wVar.E;
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((h4) menuItem, new n(wVar, this.f295582e));
    }
}
