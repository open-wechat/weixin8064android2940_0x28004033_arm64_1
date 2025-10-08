package rm1;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import tw4.t4;
import wq4.os4;

/* loaded from: classes.dex */
public final class l0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os4 f347029e;

    public l0(CardInvalidTicketListUI cardInvalidTicketListUI, os4 os4Var) {
        this.f347028d = cardInvalidTicketListUI;
        this.f347029e = os4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int i17 = CardInvalidTicketListUI.f89820w;
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f347028d;
        cardInvalidTicketListUI.getClass();
        os4 os4Var = this.f347029e;
        if (os4Var == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardInvalidTicketListUI.getContext(), 1, true);
        TextView textView = new TextView(cardInvalidTicketListUI.getContext());
        textView.setText(cardInvalidTicketListUI.getString(R.string.asv));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(cardInvalidTicketListUI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = cardInvalidTicketListUI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = cardInvalidTicketListUI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new m0(cardInvalidTicketListUI);
        i1Var.f198469q = new n0(cardInvalidTicketListUI, os4Var);
        i1Var.u();
    }
}
