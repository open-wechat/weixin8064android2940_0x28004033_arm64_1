package wd3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.order.model.ProductSectionItem;
import com.tencent.mm.plugin.order.ui.MallOrderProductListUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderProductListUI f391229d;

    public k(MallOrderProductListUI mallOrderProductListUI) {
        this.f391229d = mallOrderProductListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/MallOrderProductListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MallOrderProductListUI mallOrderProductListUI = this.f391229d;
        ProductSectionItem productSectionItem = (ProductSectionItem) ((ArrayList) mallOrderProductListUI.f144047g).get(i16);
        if (productSectionItem != null) {
            mallOrderProductListUI.getClass();
            if (!yd3.d.c(mallOrderProductListUI, productSectionItem.f144013i)) {
                yd3.d.b(mallOrderProductListUI, productSectionItem.f144014m);
            }
            yd3.d.d(Boolean.FALSE, mallOrderProductListUI.f144049i, mallOrderProductListUI.f144048h, productSectionItem.f144009e, productSectionItem.f144014m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/MallOrderProductListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
