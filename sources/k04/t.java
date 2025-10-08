package k04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes11.dex */
public abstract class t {
    public static boolean a(View view, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("inView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
        if (view == null || f16 < view.getLeft() || f16 > view.getRight() || f17 < view.getTop() || f17 > view.getBottom()) {
            SnsMethodCalculate.markEndTimeMs("inView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("inView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
        return true;
    }
}
