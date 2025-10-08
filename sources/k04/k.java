package k04;

import android.graphics.Rect;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;

/* loaded from: classes4.dex */
public class k implements i0 {

    /* renamed from: a */
    public final /* synthetic */ DynamicGridView f285472a;

    /* renamed from: b */
    public final /* synthetic */ s f285473b;

    public k(s sVar, DynamicGridView dynamicGridView) {
        this.f285473b = sVar;
        this.f285472a = dynamicGridView;
    }

    public boolean a(Rect rect) {
        boolean zIntersect;
        SnsMethodCalculate.markStartTimeMs("isIntersect", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        s sVar = this.f285473b;
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("checkIntersectDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        if (rect == null) {
            SnsMethodCalculate.markEndTimeMs("checkIntersectDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            zIntersect = false;
        } else {
            zIntersect = ah0.v.q(sVar.f285490f).intersect(rect);
            SnsMethodCalculate.markEndTimeMs("checkIntersectDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        }
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        SnsMethodCalculate.markEndTimeMs("isIntersect", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
        return zIntersect;
    }
}
