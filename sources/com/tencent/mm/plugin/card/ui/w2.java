package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f90051d;

    public w2(CardListSelectedUI cardListSelectedUI) {
        this.f90051d = cardListSelectedUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardListSelectedUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (view.getAlpha() != 1.0f) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        CardListSelectedUI cardListSelectedUI = this.f90051d;
        if (cardListSelectedUI.f89504o) {
            cardListSelectedUI.f89506q.put(Integer.valueOf(i16), Boolean.valueOf(!((Boolean) cardListSelectedUI.f89506q.get(Integer.valueOf(i16))).booleanValue()));
        } else {
            for (int i17 = 0; i17 < cardListSelectedUI.f89505p.size(); i17++) {
                cardListSelectedUI.f89506q.put(Integer.valueOf(i17), Boolean.FALSE);
            }
            cardListSelectedUI.f89506q.put(Integer.valueOf(i16), Boolean.TRUE);
            cardListSelectedUI.K = (gm1.a) cardListSelectedUI.f89505p.get(i16);
        }
        cardListSelectedUI.f89503n.notifyDataSetChanged();
        for (int i18 = 0; i18 < cardListSelectedUI.f89505p.size(); i18++) {
            Boolean bool = (Boolean) cardListSelectedUI.f89506q.get(Integer.valueOf(i18));
            if (bool != null && bool.booleanValue()) {
                cardListSelectedUI.enableOptionMenu(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
