package rz3;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveTranslateLayout f351206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ImproveTranslateLayout improveTranslateLayout) {
        super(0);
        this.f351206d = improveTranslateLayout;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$loadingDrawable$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$loadingDrawable$2");
        ImproveTranslateLayout improveTranslateLayout = this.f351206d;
        Drawable drawable = improveTranslateLayout.getResources().getDrawable(R.drawable.bng);
        drawable.setBounds(0, 0, (int) (ImproveTranslateLayout.d(improveTranslateLayout).getTextSize() * 0.8f), (int) (ImproveTranslateLayout.d(improveTranslateLayout).getTextSize() * 0.8f));
        SnsMethodCalculate.markStartTimeMs("access$getLOADING_DRAWABLE_FILTER_COLOR$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        SnsMethodCalculate.markEndTimeMs("access$getLOADING_DRAWABLE_FILTER_COLOR$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        drawable.setColorFilter(ImproveTranslateLayout.f159273i, PorterDuff.Mode.SRC_IN);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$loadingDrawable$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$loadingDrawable$2");
        return drawable;
    }
}
