package com.tencent.mm.plugin.product.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144506d;

    public k1(MallProductUI mallProductUI) {
        this.f144506d = mallProductUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f144506d.f144458x;
        r1.f0(wVar.f144560d, wVar.f144563g.j());
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
