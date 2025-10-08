package com.tencent.mm.plugin.card.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.vr;

/* loaded from: classes4.dex */
public class c4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f89595d;

    public c4(CardShopUI cardShopUI) {
        this.f89595d = cardShopUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vr vrVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardShopUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.mu9 && (vrVar = (vr) view.getTag()) != null) {
            float f16 = vrVar.f412754p;
            float f17 = vrVar.f412753o;
            String str = vrVar.f412745d;
            String str2 = vrVar.f412751m;
            CardShopUI cardShopUI = this.f89595d;
            um1.d.c(cardShopUI, f16, f17, str, str2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 5, cardShopUI.f89528h.g(), cardShopUI.f89528h.f(), "", vrVar.f412745d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardShopUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
