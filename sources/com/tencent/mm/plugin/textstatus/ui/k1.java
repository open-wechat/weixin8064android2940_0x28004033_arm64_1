package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164102d;

    public k1(t1 t1Var) {
        this.f164102d = t1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView$initIndicator$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t1 t1Var = this.f164102d;
        TextStatusCardFeedUIC cardFeedUIC = t1Var.getCardFeedUIC();
        if (cardFeedUIC != null) {
            int i16 = cardFeedUIC.f163838o + 1;
            com.tencent.mm.sdk.platformtools.m2.j(t1Var.f164331h, "click indicator,scrollToPosition:" + i16, null);
            t1Var.i(i16, false, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView$initIndicator$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
