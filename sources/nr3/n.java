package nr3;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313763d;

    public n(CheckBox checkBox) {
        this.f313763d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/helper/AdCombineFollowHfScreenHelper$showHfScreen$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckBox checkBox = this.f313763d;
        if (checkBox == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/AdCombineFollowHfScreenHelper$showHfScreen$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$2");
        } else {
            checkBox.setChecked(!checkBox.isChecked());
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/AdCombineFollowHfScreenHelper$showHfScreen$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$2");
        }
    }
}
