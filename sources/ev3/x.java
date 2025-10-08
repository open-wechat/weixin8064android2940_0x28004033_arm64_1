package ev3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f224276a;

    /* renamed from: b, reason: collision with root package name */
    public u f224277b;

    /* renamed from: c, reason: collision with root package name */
    public SnsInfo f224278c;

    public x(int i16) {
        this.f224276a = i16;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicLogic");
        m2.j("AdBrandTopicLogic", "mAdBrandTopicComponent, resetUI", null);
        u uVar = this.f224277b;
        if (uVar != null) {
            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            FrameLayout frameLayout = uVar.f224266t;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            uVar.G = false;
            uVar.H = false;
            uVar.I = false;
            uVar.f224260J.removeCallbacksAndMessages(null);
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        }
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicLogic");
    }
}
