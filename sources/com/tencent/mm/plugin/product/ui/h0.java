package com.tencent.mm.plugin.product.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductReceiptUI f144491d;

    public h0(MallProductReceiptUI mallProductReceiptUI) {
        this.f144491d = mallProductReceiptUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductReceiptUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallProductReceiptUI mallProductReceiptUI = this.f144491d;
        nf3.k kVar = mallProductReceiptUI.f144400f;
        ((ArrayList) kVar.f310918a).clear();
        kVar.a();
        mallProductReceiptUI.f144403i.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductReceiptUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
