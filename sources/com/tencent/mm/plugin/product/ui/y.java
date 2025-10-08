package com.tencent.mm.plugin.product.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f144571d;

    public y(a0 a0Var, b0 b0Var) {
        this.f144571d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductImageAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.MallProductImageAdapter", "henryyr user: clicked the ImageView", null);
        a0 a0Var = this.f144571d;
        x xVar = a0Var.f144464f.f144469g;
        if (xVar != null) {
            String str = a0Var.f144463e;
            MallGalleryUI mallGalleryUI = ((k) xVar).f144505a;
            boolean z16 = !mallGalleryUI.f144394m;
            mallGalleryUI.f144394m = z16;
            if (z16) {
                mallGalleryUI.showTitleView();
            } else {
                mallGalleryUI.hideTitleView();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductImageAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
