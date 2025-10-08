package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144470d;

    public b1(MallProductSubmitUI mallProductSubmitUI) {
        this.f144470d = mallProductSubmitUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f144470d.f144442z;
        wVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("launch_from_webview", true);
        oq4.l.o(wVar.f144560d, "address", ".ui.WalletSelectAddrUI", intent, 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
