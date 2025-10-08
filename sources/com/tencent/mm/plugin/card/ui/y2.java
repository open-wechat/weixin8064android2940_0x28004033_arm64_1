package com.tencent.mm.plugin.card.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class y2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f90078d;

    public y2(CardListSelectedUI cardListSelectedUI) {
        this.f90078d = cardListSelectedUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardListSelectedUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CardListSelectedUI cardListSelectedUI = this.f90078d;
        if (!x8.K0(cardListSelectedUI.F)) {
            um1.d.k(cardListSelectedUI, cardListSelectedUI.F, cardListSelectedUI.getString(R.string.ath));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
