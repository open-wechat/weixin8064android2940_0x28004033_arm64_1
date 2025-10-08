package dv3;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f216530a;

    /* renamed from: b, reason: collision with root package name */
    public t f216531b;

    /* renamed from: c, reason: collision with root package name */
    public SnsInfo f216532c;

    public v(int i16) {
        this.f216530a = i16;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
        m2.j("AdSingleProductLogic", "adSingleProductLogic, from not ad to resetUI", null);
        t tVar = this.f216531b;
        if (tVar != null) {
            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            AdFrameLayout adFrameLayoutJ = tVar.J();
            if (adFrameLayoutJ != null) {
                adFrameLayoutJ.setVisibility(8);
            }
            AnimatorSet animatorSet = tVar.L;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            FrameLayout frameLayout = tVar.f216529z;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        }
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
    }
}
