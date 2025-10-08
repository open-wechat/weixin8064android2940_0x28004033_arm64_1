package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardAcceptCardListUI f89624d;

    public f(CardAcceptCardListUI cardAcceptCardListUI) {
        this.f89624d = cardAcceptCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardAcceptCardListUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = CardAcceptCardListUI.N;
        CardAcceptCardListUI cardAcceptCardListUI = this.f89624d;
        cardAcceptCardListUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "doSelectShareUser", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OpenShareUserSelectView", 0, "", "", "", "");
        Intent intent = new Intent();
        intent.putExtra("KLabel_range_index", cardAcceptCardListUI.E);
        intent.putExtra("Klabel_name_list", cardAcceptCardListUI.F);
        intent.putExtra("Kother_user_name_list", cardAcceptCardListUI.G);
        intent.putExtra("k_sns_label_ui_title", cardAcceptCardListUI.getString(R.string.av9));
        intent.putExtra("k_sns_label_ui_style", 0);
        intent.putExtra("KLabel_is_filter_private", true);
        oq4.l.n(cardAcceptCardListUI, "sns", ".ui.SnsLabelUI", intent, 2);
        cardAcceptCardListUI.mmSetOnActivityResultCallback(cardAcceptCardListUI);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
