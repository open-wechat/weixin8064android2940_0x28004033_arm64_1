package cn2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb5.o f25463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f25464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(vb5.o oVar, t tVar) {
        super(1);
        this.f25463d = oVar;
        this.f25464e = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        vb5.o oVar = this.f25463d;
        if (oVar != null) {
            FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = (FinderLiveCameraOptBeautyPowerfulDetailsView) oVar;
            m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#reload", null);
            finderLiveCameraOptBeautyPowerfulDetailsView.setSelectedEffect(finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect());
        }
        t tVar = this.f25464e;
        tVar.f25489q = iIntValue;
        tVar.b().putInt("beauty_suit", tVar.f25489q);
        Iterator it = ((Iterable) ((oh5.n) tVar.f25492t).getValue()).iterator();
        while (it.hasNext()) {
            int i16 = ((xb5.c) it.next()).f422267a;
            tVar.g(i16, tVar.a(tVar.f25489q, i16));
        }
        tVar.f();
        return oh5.f0.f319900a;
    }
}
