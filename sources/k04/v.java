package k04;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ DynamicGridView f285503d;

    public v(DynamicGridView dynamicGridView) {
        this.f285503d = dynamicGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        DynamicGridView dynamicGridView = this.f285503d;
        dynamicGridView.getClass();
        SnsMethodCalculate.markStartTimeMs("isEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        boolean z16 = dynamicGridView.A;
        SnsMethodCalculate.markEndTimeMs("isEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (!z16 && dynamicGridView.isEnabled()) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            AdapterView.OnItemClickListener onItemClickListener = dynamicGridView.f160272J;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            if (onItemClickListener != null) {
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                AdapterView.OnItemClickListener onItemClickListener2 = dynamicGridView.f160272J;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                onItemClickListener2.onItemClick(adapterView, view, i16, j16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$1");
    }
}
