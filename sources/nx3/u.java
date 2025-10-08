package nx3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class u extends d0 {
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public float f315226J;
    public float K;
    public int L;
    public String M;
    public String N;
    public String P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public String U = "";
    public String V = "";
    public String W = "";
    public d0 X;
    public float Y;
    public String Z;

    /* renamed from: l1, reason: collision with root package name */
    public String f315227l1;

    /* renamed from: p0, reason: collision with root package name */
    public float f315228p0;

    /* renamed from: p1, reason: collision with root package name */
    public AdClickActionInfo f315229p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f315230q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f315231r1;

    /* renamed from: x0, reason: collision with root package name */
    public String f315232x0;

    /* renamed from: y0, reason: collision with root package name */
    public String f315233y0;

    @Override // nx3.d0
    public List a() {
        SnsMethodCalculate.markStartTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompentBtnInfo");
        ArrayList arrayList = new ArrayList(super.a());
        d0 d0Var = this.X;
        if (d0Var != null) {
            arrayList.add(d0Var);
        }
        SnsMethodCalculate.markEndTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompentBtnInfo");
        return arrayList;
    }
}
