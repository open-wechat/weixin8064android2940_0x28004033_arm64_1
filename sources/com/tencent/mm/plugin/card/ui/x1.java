package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardGiftVideoUI f90054d;

    public x1(CardGiftVideoUI cardGiftVideoUI) {
        this.f90054d = cardGiftVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardGiftVideoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f90054d.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardGiftVideoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
