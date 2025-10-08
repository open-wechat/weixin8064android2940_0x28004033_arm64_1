package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveContentView f351177d;

    public f(ImproveContentView improveContentView) {
        this.f351177d = improveContentView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        this.f351177d.getContentTv().performLongClick();
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$1");
        return false;
    }
}
