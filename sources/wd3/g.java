package wd3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderDetailInfoUI f391222d;

    public g(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391222d = mallOrderDetailInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391222d;
        if (mallOrderDetailInfoUI.f144043y != null && mallOrderDetailInfoUI.f144044z != null) {
            if (view.getId() == R.id.kkm) {
                mallOrderDetailInfoUI.f144043y.setSelected(true);
                mallOrderDetailInfoUI.f144044z.setSelected(false);
                mallOrderDetailInfoUI.f144042x = 100;
            } else {
                mallOrderDetailInfoUI.f144043y.setSelected(false);
                mallOrderDetailInfoUI.f144044z.setSelected(true);
                mallOrderDetailInfoUI.f144042x = -100;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
