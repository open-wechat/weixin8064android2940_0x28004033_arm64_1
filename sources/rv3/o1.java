package rv3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f350171a;

    /* renamed from: b, reason: collision with root package name */
    public k1 f350172b;

    /* renamed from: c, reason: collision with root package name */
    public SnsInfo f350173c;

    public o1(int i16) {
        this.f350171a = i16;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarLogic");
        m2.j("AdStateSettingBarLogic", "adStateSettingBarLogic, from not ad to resetUI", null);
        k1 k1Var = this.f350172b;
        if (k1Var != null) {
            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
            k1Var.K.removeCallbacksAndMessages(null);
            FrameLayout frameLayout = k1Var.f350129v;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            k1Var.B();
            k1Var.f350121J = false;
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        }
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarLogic");
    }
}
