package hi3;

import com.tencent.maas.analytics.MJAssetInfoStatistics;
import java.util.List;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f261932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, int i16) {
        super(0);
        this.f261932d = list;
        this.f261933e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        MJAssetInfoStatistics mJAssetInfoStatistics = k.f261944b;
        if (mJAssetInfoStatistics != null) {
            mJAssetInfoStatistics.d(this.f261932d, this.f261933e);
        }
        return f0.f319900a;
    }
}
