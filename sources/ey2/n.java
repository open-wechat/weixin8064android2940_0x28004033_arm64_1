package ey2;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.cu4;

/* loaded from: classes4.dex */
public class n implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224561d;

    public n(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        this.f224561d = honeyPayCardManagerUI;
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
        ie0.a.b("com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        cu4 cu4Var = (cu4) adapterView.getAdapter().getItem(i16);
        if (cu4Var != null && !x8.K0(cu4Var.f396780f)) {
            HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224561d;
            m2.j(honeyPayCardManagerUI.f133794e, "click item: %s, %s", Integer.valueOf(i16), Long.valueOf(cu4Var.f396779e));
            com.tencent.mm.wallet_core.ui.r1.Y(honeyPayCardManagerUI.getContext(), cu4Var.f396780f, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 0, 0, 0, 1, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
