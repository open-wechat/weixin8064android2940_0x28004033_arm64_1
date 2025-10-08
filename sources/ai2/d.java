package ai2;

import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import rg2.j;
import wq4.w21;

/* loaded from: classes9.dex */
public final class d implements j {

    /* renamed from: a */
    public final /* synthetic */ ThemeLivingItemConvertFactory f3652a;

    public d(ThemeLivingItemConvertFactory themeLivingItemConvertFactory) {
        this.f3652a = themeLivingItemConvertFactory;
    }

    @Override // rg2.j
    public void a(int i16, g gVar, int i17, l gciListener) {
        o.g(gciListener, "gciListener");
        m2.j("ThemeLargeLivingItemCon", "createBigCardLiveConvert loadData not suppport", null);
    }

    @Override // rg2.j
    public int e() {
        return this.f3652a.getBottomExtraInfo();
    }

    @Override // rg2.j
    public g f() {
        m2.j("ThemeLargeLivingItemCon", "createBigCardLiveConvert getOutsideLastBuffer not suppport", null);
        return null;
    }

    @Override // rg2.j
    public w21 l() {
        m2.j("ThemeLargeLivingItemCon", "createBigCardLiveConvert getOutsideFinderGetLiveTabsResponse not suppport", null);
        return null;
    }
}
