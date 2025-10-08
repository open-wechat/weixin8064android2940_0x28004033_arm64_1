package vv3;

import androidx.recyclerview.widget.r2;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes14.dex */
public class b extends r2 {

    /* renamed from: a */
    public final /* synthetic */ CardLayoutManager f386956a;

    public b(CardLayoutManager cardLayoutManager) {
        this.f386956a = cardLayoutManager;
    }

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        CardLayoutManager cardLayoutManager = this.f386956a;
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$FlingListener");
        try {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            cardLayoutManager.getClass();
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            if (i16 > 0) {
                cardLayoutManager.f154004q = 2;
            } else {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                if (i16 < 0) {
                    cardLayoutManager.f154004q = 1;
                }
            }
            if (cardLayoutManager.f154004q != 0) {
                cardLayoutManager.f154002o = true;
            }
            int iR = cardLayoutManager.r();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            int iN = cardLayoutManager.n(iR);
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            SnsMethodCalculate.markStartTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            c cVar = cardLayoutManager.f154008u;
            if (cVar != null) {
                cVar.d(iN);
            }
            SnsMethodCalculate.markEndTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            SnsMethodCalculate.markStartTimeMs("scrollToTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            SnsMethodCalculate.markStartTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            int i18 = iN * cardLayoutManager.f153995e;
            SnsMethodCalculate.markEndTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            cardLayoutManager.f154007t.smoothScrollBy(i18 - cardLayoutManager.f153994d, 0);
            SnsMethodCalculate.markEndTimeMs("scrollToTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$FlingListener");
        return true;
    }
}
