package hp1;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.collect.ui.CollectBillListUI;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectBillListUI f263924d;

    public g(CollectBillListUI collectBillListUI) {
        this.f263924d = collectBillListUI;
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
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (i16 < 0 || i16 >= adapterView.getAdapter().getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Intent intent = new Intent(this.f263924d.getContext(), (Class<?>) CollectBillUI.class);
        ep1.n1 n1Var = (ep1.n1) adapterView.getItemAtPosition(i16);
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectBillListUI", "invaild record: %d", Integer.valueOf(i16));
            ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        intent.putExtra("key_type", n1Var.f222806a);
        intent.putExtra("key_timestamp", n1Var.f222807b);
        intent.putExtra("key_from_scene", 2);
        CollectBillListUI collectBillListUI = this.f263924d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(collectBillListUI, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        collectBillListUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(collectBillListUI, "com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillListUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
