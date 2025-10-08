package com.tencent.mm.plugin.product.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144472d;

    public c1(MallProductSubmitUI mallProductSubmitUI) {
        this.f144472d = mallProductSubmitUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f144472d.showDialog(1);
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
