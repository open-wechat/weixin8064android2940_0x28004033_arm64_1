package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes4.dex */
public final class y0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f90025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f90026e;

    public y0(c1 c1Var, t0 t0Var) {
        this.f90025d = c1Var;
        this.f90026e = t0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String user_card_id = this.f90026e.a().f395851d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        c1 c1Var = this.f90025d;
        c1Var.getClass();
        VipCardListUI vipCardListUI = c1Var.f89920e;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) vipCardListUI.getContext(), 1, true);
        TextView textView = new TextView(vipCardListUI.getContext());
        textView.setText(vipCardListUI.getString(R.string.asw));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(vipCardListUI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = vipCardListUI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = vipCardListUI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new a1(vipCardListUI);
        i1Var.f198469q = new b1(vipCardListUI, user_card_id);
        i1Var.u();
    }
}
