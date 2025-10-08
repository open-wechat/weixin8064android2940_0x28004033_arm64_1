package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150316d;

    public v0(ProductUI productUI) {
        this.f150316d = productUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ProductUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProductUI productUI = this.f150316d;
        go3.e3 e3Var = productUI.f149974r;
        if (e3Var != null && !x8.K0(e3Var.field_certificationurl)) {
            productUI.O6(10002, productUI.f149974r.field_certificationurl);
            productUI.X6(productUI.f149974r.field_certificationurl);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ProductUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
