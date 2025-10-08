package wd3;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderDetailInfoUI f391221d;

    public f(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391221d = mallOrderDetailInfoUI;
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
        ie0.a.b("com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391221d;
        ud3.b bVar = (ud3.b) ((ArrayList) mallOrderDetailInfoUI.f144027f).get(i16);
        if (!TextUtils.isEmpty(bVar.f372413c)) {
            yd3.d.c(mallOrderDetailInfoUI, bVar.f372413c);
        }
        MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, bVar.f372411a);
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
