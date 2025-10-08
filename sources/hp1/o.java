package hp1;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264025d;

    public o(CollectBillUI collectBillUI) {
        this.f264025d = collectBillUI;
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
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectBillUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (i16 < 0 || i16 >= adapterView.getAdapter().getCount()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectBillUI", "illegal position: %s, count: %s", Integer.valueOf(i16), Integer.valueOf(adapterView.getAdapter().getCount()));
            ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        CollectBillUI collectBillUI = this.f264025d;
        ep1.g gVar = (ep1.g) collectBillUI.f90941e.getItemAtPosition(i16);
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectBillUI", "invalid position: %d", Integer.valueOf(i16));
        } else {
            Intent intent = new Intent();
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            intent.putExtra("trans_id", gVar.f222746b);
            intent.putExtra("bill_id", gVar.f222745a);
            oq4.l.j(collectBillUI.getContext(), "order", ".ui.MallOrderTransactionInfoUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
