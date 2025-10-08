package nw3;

import android.view.View;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCoverContainerLayout f314872d;

    public b(SnsCoverContainerLayout snsCoverContainerLayout) {
        this.f314872d = snsCoverContainerLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$replaceBackView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/preview/SnsCoverContainerLayout$replaceBackView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a coverClickListener = this.f314872d.getCoverClickListener();
        if (coverClickListener != null) {
            coverClickListener.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/cover/preview/SnsCoverContainerLayout$replaceBackView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$replaceBackView$1");
    }
}
