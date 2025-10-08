package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes4.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f89935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f89936e;

    public f(j jVar, a aVar) {
        this.f89935d = jVar;
        this.f89936e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        a aVar = this.f89936e;
        String card_id = aVar.a().f400193d;
        kotlin.jvm.internal.o.f(card_id, "card_id");
        String user_card_id = aVar.a().f400194e;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        j jVar = this.f89935d;
        jVar.getClass();
        CardHomePageV3UI cardHomePageV3UI = jVar.f89954e;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardHomePageV3UI.getContext(), 1, true);
        TextView textView = new TextView(cardHomePageV3UI.getContext());
        textView.setText(cardHomePageV3UI.getString(R.string.f46776at3));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(cardHomePageV3UI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = cardHomePageV3UI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = cardHomePageV3UI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new h(cardHomePageV3UI);
        i1Var.f198469q = new i(cardHomePageV3UI, card_id, user_card_id);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19674, 2, Integer.valueOf(aVar.a().f400199m), aVar.a().f400194e, Long.valueOf(System.currentTimeMillis() / 1000));
    }
}
