package rm1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import wq4.fr;

/* loaded from: classes4.dex */
public final class a0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f346968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fr f346969e;

    public a0(CardHomePageNewUI cardHomePageNewUI, fr frVar) {
        this.f346968d = cardHomePageNewUI;
        this.f346969e = frVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CardHomePageNewUI cardHomePageNewUI = this.f346968d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardHomePageNewUI.getContext(), 1, false);
        fr frVar = this.f346969e;
        i1Var.f198461i = new y(frVar);
        i1Var.f198469q = new z(frVar, cardHomePageNewUI);
        i1Var.u();
        return false;
    }
}
