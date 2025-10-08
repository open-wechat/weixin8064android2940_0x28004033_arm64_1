package k04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class n implements j0 {

    /* renamed from: a */
    public final /* synthetic */ DynamicGridView f285475a;

    /* renamed from: b */
    public final /* synthetic */ View f285476b;

    /* renamed from: c */
    public final /* synthetic */ s f285477c;

    public n(s sVar, DynamicGridView dynamicGridView, View view) {
        this.f285477c = sVar;
        this.f285475a = dynamicGridView;
        this.f285476b = view;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("onActionDrop", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$4");
        m2.j("DynamicGrid", "gridView onActionDrop: ", null);
        DynamicGridView dynamicGridView = this.f285475a;
        dynamicGridView.getClass();
        SnsMethodCalculate.markStartTimeMs("stopEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        m2.j("DynamicGridView", "stopEditMode: ", null);
        dynamicGridView.A = false;
        dynamicGridView.requestDisallowInterceptTouchEvent(false);
        dynamicGridView.s();
        if (dynamicGridView.E) {
            dynamicGridView.y(true);
        }
        SnsMethodCalculate.markEndTimeMs("stopEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        float f16 = this.f285477c.f285489e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        dynamicGridView.setElevation(f16);
        SnsMethodCalculate.markEndTimeMs("onActionDrop", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$4");
    }
}
