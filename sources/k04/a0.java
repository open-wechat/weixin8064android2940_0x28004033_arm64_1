package k04;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;

/* loaded from: classes12.dex */
public class a0 implements TypeEvaluator {
    public a0(DynamicGridView dynamicGridView) {
    }

    public int a(int i16, int i17, float f16) {
        SnsMethodCalculate.markStartTimeMs("interpolate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        int i18 = (int) (i16 + (f16 * (i17 - i16)));
        SnsMethodCalculate.markEndTimeMs("interpolate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        return i18;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("evaluate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        Rect rect = (Rect) obj;
        Rect rect2 = (Rect) obj2;
        SnsMethodCalculate.markStartTimeMs("evaluate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        Rect rect3 = new Rect(a(rect.left, rect2.left, f16), a(rect.top, rect2.top, f16), a(rect.right, rect2.right, f16), a(rect.bottom, rect2.bottom, f16));
        SnsMethodCalculate.markEndTimeMs("evaluate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        SnsMethodCalculate.markEndTimeMs("evaluate", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$6");
        return rect3;
    }
}
