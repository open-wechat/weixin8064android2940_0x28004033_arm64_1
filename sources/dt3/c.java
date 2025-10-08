package dt3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final void a(float f16, View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("doHandExpandAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("doHandExpandAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
            return;
        }
        if (marginLayoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("doHandExpandAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            SnsMethodCalculate.markEndTimeMs("doHandExpandAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
            return;
        }
        float f17 = i28 - ((i28 - i18) * f16);
        float f18 = i29 - ((i29 - i19) * f16);
        int i36 = ((int) ((i16 - i26) * f16)) + i26;
        layoutParams2.leftMargin = i36;
        int i37 = ((int) ((i17 - i27) * f16)) + i27;
        layoutParams2.topMargin = i37;
        layoutParams2.rightMargin = (int) ((marginLayoutParams.width - f17) - i36);
        layoutParams2.bottomMargin = (int) ((marginLayoutParams.height - f18) - i37);
        layoutParams2.width = (int) f17;
        layoutParams2.height = (int) f18;
        view.setLayoutParams(layoutParams2);
        SnsMethodCalculate.markEndTimeMs("doHandExpandAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
    }

    public final ViewGroup.MarginLayoutParams b(float f16, FrameLayout frameLayout, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doHandleExpandAnimationParentView", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("doHandleExpandAnimationParentView", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
            return null;
        }
        marginLayoutParams.height = (int) (i16 - ((i16 - i17) * f16));
        SnsMethodCalculate.markEndTimeMs("doHandleExpandAnimationParentView", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$Companion");
        return marginLayoutParams;
    }
}
