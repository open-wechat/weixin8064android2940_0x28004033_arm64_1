package fv3;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final Interpolator a() {
        SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$Companion");
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$Companion");
        return pathInterpolator;
    }
}
