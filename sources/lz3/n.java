package lz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301562d;

    public n(ImproveItemFooter improveItemFooter) {
        this.f301562d = improveItemFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadItemErrorTipView$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadItemErrorTipView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImproveItemFooter.e(this.f301562d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadItemErrorTipView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadItemErrorTipView$2");
    }
}
