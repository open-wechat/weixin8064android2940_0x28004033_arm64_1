package r93;

import android.view.View;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskUIC f343584d;

    public g0(MultiTaskUIC multiTaskUIC) {
        this.f343584d = multiTaskUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitask/ui/uic/MultiTaskUIC$createMultiTaskPanelView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MultiTaskUIC multiTaskUIC = this.f343584d;
        j93.e eVar = multiTaskUIC.f141773d;
        boolean z16 = false;
        if (eVar != null && eVar.f()) {
            z16 = true;
        }
        this.f343584d.a4(true, true, false, false, false, !z16, false, z16);
        if (z16) {
            multiTaskUIC.O3(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskUIC$createMultiTaskPanelView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
