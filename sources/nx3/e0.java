package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class e0 extends d0 {
    public final LinkedList F = new LinkedList();
    public int G = 0;
    public y0 H;

    @Override // nx3.d0
    public List a() {
        SnsMethodCalculate.markStartTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentLinearLayoutInfo");
        LinkedList linkedList = this.F;
        SnsMethodCalculate.markEndTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentLinearLayoutInfo");
        return linkedList;
    }
}
