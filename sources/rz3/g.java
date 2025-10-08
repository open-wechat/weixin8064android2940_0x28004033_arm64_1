package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveContentView f351181d;

    public g(ImproveContentView improveContentView) {
        this.f351181d = improveContentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImproveContentView.l(this.f351181d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$2");
    }
}
