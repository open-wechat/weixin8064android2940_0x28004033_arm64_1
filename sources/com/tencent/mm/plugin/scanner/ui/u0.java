package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150311d;

    public u0(ProductUI productUI) {
        this.f150311d = productUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ProductUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProductUI.M6(this.f150311d);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ProductUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
