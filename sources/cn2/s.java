package cn2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb5.p f25471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f25472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vb5.o f25473f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(vb5.p pVar, t tVar, vb5.o oVar) {
        super(0);
        this.f25471d = pVar;
        this.f25472e = tVar;
        this.f25473f = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = t.f25474v;
        StringBuilder sb6 = new StringBuilder("#detailsView.onRequestReset suit=");
        vb5.p pVar = this.f25471d;
        sb6.append(pVar != null ? Integer.valueOf(pVar.getSuit()) : null);
        m2.j("MicroMsg.FinderRecordBeautifyPlugin", sb6.toString(), null);
        t tVar = this.f25472e;
        for (xb5.c cVar : (Iterable) ((oh5.n) tVar.f25492t).getValue()) {
            tVar.b().remove(tVar.d(tVar.f25489q, cVar.f422267a));
            int i16 = tVar.f25489q;
            int i17 = cVar.f422267a;
            tVar.g(i17, tVar.c(i16, i17));
        }
        vb5.o oVar = this.f25473f;
        if (oVar != null) {
            FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = (FinderLiveCameraOptBeautyPowerfulDetailsView) oVar;
            m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#reload", null);
            finderLiveCameraOptBeautyPowerfulDetailsView.setSelectedEffect(finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect());
        }
        tVar.f();
        return oh5.f0.f319900a;
    }
}
