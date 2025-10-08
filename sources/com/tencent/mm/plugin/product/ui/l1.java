package com.tencent.mm.plugin.product.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144509d;

    public l1(MallProductUI mallProductUI) {
        this.f144509d = mallProductUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        nf3.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        x0 x0Var = (x0) view.getTag();
        w wVar = this.f144509d.f144458x;
        wVar.getClass();
        if (x0Var != null && (uVar = x0Var.f144570f) != null) {
            m2.j("MicroMsg.MallProductUI", "goProductUI type : " + uVar.f310958c, null);
            int i17 = uVar.f310958c;
            Activity activity = wVar.f144560d;
            if (i17 == 0) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", uVar.f310959d);
                r1.W(activity, intent);
            } else if (i17 == 1) {
                String strReplace = uVar.f310960e.replace("product_id=", "");
                Intent intent2 = new Intent();
                intent2.putExtra("key_product_id", strReplace);
                intent2.putExtra("key_product_scene", 6);
                oq4.l.j(activity, "mall", ".product.ui.MallProductUI", intent2, null);
                activity.finish();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
