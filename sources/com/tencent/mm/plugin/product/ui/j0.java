package com.tencent.mm.plugin.product.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallProductSelectAmountView f144503d;

    public j0(MallProductSelectAmountView mallProductSelectAmountView) {
        this.f144503d = mallProductSelectAmountView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSelectAmountView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallProductSelectAmountView mallProductSelectAmountView = this.f144503d;
        int i16 = mallProductSelectAmountView.f144410m;
        if (i16 - 1 < mallProductSelectAmountView.f144409i) {
            k0 k0Var = mallProductSelectAmountView.f144411n;
            if (k0Var != null) {
                ((n0) k0Var).b(i16, 2);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSelectAmountView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        mallProductSelectAmountView.f144410m = i16 - 1;
        if (mallProductSelectAmountView.a()) {
            mallProductSelectAmountView.f144404d.setText("" + mallProductSelectAmountView.f144410m);
        }
        mallProductSelectAmountView.a();
        k0 k0Var2 = mallProductSelectAmountView.f144411n;
        if (k0Var2 != null) {
            ((n0) k0Var2).a(mallProductSelectAmountView.f144410m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSelectAmountView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
