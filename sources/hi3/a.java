package hi3;

import com.tencent.maas.analytics.MJAssetInfoStatistics;
import java.util.List;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f261923d;

    /* renamed from: e */
    public final /* synthetic */ int f261924e;

    /* renamed from: f */
    public final /* synthetic */ boolean f261925f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List list, int i16, boolean z16) {
        super(0);
        this.f261923d = list;
        this.f261924e = i16;
        this.f261925f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MJAssetInfoStatistics mJAssetInfoStatistics = k.f261944b;
        if (mJAssetInfoStatistics != null) {
            mJAssetInfoStatistics.a(this.f261923d, this.f261924e, this.f261925f);
        }
        return f0.f319900a;
    }
}
