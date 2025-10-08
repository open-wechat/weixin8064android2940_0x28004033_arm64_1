package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import mx3.k1;

/* loaded from: classes4.dex */
public class f extends nx3.d0 {
    public List F = new ArrayList();
    public d G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public String f283956J;
    public String K;

    @k1
    public uq3.o dropCardAnimInfo;

    @k1(resType = 2)
    public String newCollectionBackImg;

    @k1(resType = 2)
    public String newCollectionCoverImg;

    @k1
    public e randomPickCardTipInfo;

    @k1(resType = 2)
    public String recollectedCoverImg;

    @k1
    public uq3.v twistCardAnimInfo;

    @Override // nx3.d0
    public List a() {
        SnsMethodCalculate.markStartTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo");
        List list = this.F;
        SnsMethodCalculate.markEndTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo");
        return list;
    }
}
