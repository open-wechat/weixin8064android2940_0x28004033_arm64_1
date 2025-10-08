package dj;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class u extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f211877a;

    public u(w wVar) {
        this.f211877a = wVar;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        pj.g gVar = pj.g.f327727a;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_magic_ad_get_ads_switch_android, 0) != 0) {
            m2.j("MagicAdCommonFeatureService", "pullAdWhenEnterForeground open", null);
            List list = (List) ((oh5.n) pj.g.f327729c).getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                nj.b bVar = nj.b.f311830a;
                String posId = ((b0) obj).f211808d;
                kotlin.jvm.internal.o.g(posId, "posId");
                if (-1 == nj.b.f311831b.p("magicAd-expiredTime-".concat(posId), -1L)) {
                    arrayList.add(obj);
                }
            }
            this.f211877a.ga(arrayList, c0.f211811e);
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
