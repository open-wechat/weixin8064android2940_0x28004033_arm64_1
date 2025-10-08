package bv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(View view) {
        SnsMethodCalculate.markStartTimeMs("setupFeedbackAccessibilityProtection", "com.tencent.mm.plugin.sns.ad.utils.AdAccessibilityProtectionHelper");
        if (view != null) {
            view.setAccessibilityDelegate(new q());
        }
        SnsMethodCalculate.markEndTimeMs("setupFeedbackAccessibilityProtection", "com.tencent.mm.plugin.sns.ad.utils.AdAccessibilityProtectionHelper");
    }
}
