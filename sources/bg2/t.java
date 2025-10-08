package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.w21;

/* loaded from: classes2.dex */
public final class t implements rg2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveItemConvertFactory f15628a;

    public t(NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory) {
        this.f15628a = nearbyLiveItemConvertFactory;
    }

    @Override // rg2.j
    public void a(int i16, com.tencent.mm.protobuf.g gVar, int i17, di5.l gciListener) {
        kotlin.jvm.internal.o.g(gciListener, "gciListener");
        m2.j("NearbyLiveItemConvertFactory", "createBigCardLiveConvert loadData not suppport", null);
    }

    @Override // rg2.j
    public int e() {
        return this.f15628a.getBottomExtraInfo();
    }

    @Override // rg2.j
    public com.tencent.mm.protobuf.g f() {
        m2.j("NearbyLiveItemConvertFactory", "createBigCardLiveConvert getOutsideLastBuffer not suppport", null);
        return null;
    }

    @Override // rg2.j
    public w21 l() {
        m2.j("NearbyLiveItemConvertFactory", "createBigCardLiveConvert getOutsideFinderGetLiveTabsResponse not suppport", null);
        return null;
    }
}
