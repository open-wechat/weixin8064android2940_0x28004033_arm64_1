package kz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class n implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f294738d;

    public n(o oVar) {
        this.f294738d = oVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$update$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveAvatarClick$update$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SnsMethodCalculate.markStartTimeMs("access$showFeedDetailDialog", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        this.f294738d.n();
        SnsMethodCalculate.markEndTimeMs("access$showFeedDetailDialog", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveAvatarClick$update$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$update$1");
        return true;
    }
}
