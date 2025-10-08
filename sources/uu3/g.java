package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f375794d;

    public g(o0 o0Var) {
        this.f375794d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$bindComponentModel$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f375794d;
        com.tencent.mm.plugin.sns.ui.listener.i iVarF = o0Var.B().f();
        if ((iVarF != null ? iVarF.I : null) == null) {
            pw3.p.c("getNullClickListener3", null);
        }
        com.tencent.mm.plugin.sns.ui.listener.i iVarF2 = o0Var.B().f();
        if (iVarF2 != null && (onClickListener = iVarF2.I) != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$bindComponentModel$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3$2");
    }
}
