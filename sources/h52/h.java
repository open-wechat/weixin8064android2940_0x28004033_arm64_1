package h52;

import android.view.MenuItem;
import qo4.w1;
import tw4.h4;
import tw4.t4;

/* loaded from: classes3.dex */
public final class h implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f259124d;

    public h(i iVar) {
        this.f259124d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        i iVar = this.f259124d;
        w1 w1Var = iVar.f259133i;
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((h4) menuItem, new g(iVar));
    }
}
