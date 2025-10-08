package rm1;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import tw4.t4;
import wq4.os4;

/* loaded from: classes4.dex */
public final class i1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os4 f347010e;

    public i1(CardTicketListUI cardTicketListUI, os4 os4Var) {
        this.f347009d = cardTicketListUI;
        this.f347010e = os4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int i17 = CardTicketListUI.C;
        CardTicketListUI cardTicketListUI = this.f347009d;
        cardTicketListUI.getClass();
        os4 os4Var = this.f347010e;
        if (os4Var == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardTicketListUI.getContext(), 1, true);
        TextView textView = new TextView(cardTicketListUI.getContext());
        textView.setText(cardTicketListUI.getString(R.string.asv));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(cardTicketListUI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = cardTicketListUI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = cardTicketListUI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new j1(cardTicketListUI);
        i1Var.f198469q = new k1(cardTicketListUI, os4Var);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(os4Var.f406775h);
        String user_card_id = os4Var.f406771d;
        objArr[1] = user_card_id;
        v0 v0Var = cardTicketListUI.f89840n;
        if (v0Var == null) {
            kotlin.jvm.internal.o.o("mTicketAdapter");
            throw null;
        }
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        objArr[2] = Integer.valueOf(v0Var.w(user_card_id, os4Var.f406775h));
        objArr[3] = 3;
        objArr[4] = Integer.valueOf(cardTicketListUI.f89846t);
        g0Var.c(16326, objArr);
        i1Var.u();
    }
}
