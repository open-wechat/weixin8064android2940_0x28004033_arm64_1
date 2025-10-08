package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f90084d;

    public z2(CardListSelectedUI cardListSelectedUI) {
        this.f90084d = cardListSelectedUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardListSelectedUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = CardListSelectedUI.L;
        this.f90084d.x();
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
