package wd3;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderRecordListUI f391240d;

    public o(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391240d = mallOrderRecordListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ud3.o oVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/MallOrderRecordListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MallOrderRecordListUI mallOrderRecordListUI = this.f391240d;
        if (i16 < ((ArrayList) mallOrderRecordListUI.f144053h).size() && (oVar = (ud3.o) ((ArrayList) mallOrderRecordListUI.f144053h).get(i16)) != null) {
            Bundle input = mallOrderRecordListUI.getInput();
            input.putString("key_trans_id", oVar.f372438d);
            input.putInt("key_pay_type", oVar.f372446o);
            input.putString("bill_id", oVar.A);
            com.tencent.mm.wallet_core.a.d(mallOrderRecordListUI, input);
        }
        r1.s0(26, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/MallOrderRecordListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
