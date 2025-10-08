package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulSuitViewV2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r8 f111883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(r8 r8Var) {
        super(0);
        this.f111883d = r8Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("#detailsView.onRequestReset suit=");
        r8 r8Var = this.f111883d;
        sb6.append(r8Var.f113015c.getSuit());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulWidget", sb6.toString(), null);
        Iterator it = ((ArrayList) r8.a(r8Var)).iterator();
        while (it.hasNext()) {
            vi0.i iVar = (vi0.i) it.next();
            qb2.d dVar = qb2.d.f334249a;
            FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2 = r8Var.f113015c;
            int suit = finderLiveCameraOptBeautyPowerfulSuitViewV2.getSuit();
            String beautyId = iVar.f382003a;
            kotlin.jvm.internal.o.g(beautyId, "beautyId");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BeautySuitDataManager", "#setBeautyToDefault suitId=" + suit + " beautyId=" + beautyId, null);
            dVar.e().remove(dVar.a(suit, beautyId));
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = r8Var.f113016d;
            if (finderLiveCameraOptBeautyPowerfulDetailsViewV2 == null) {
                kotlin.jvm.internal.o.o("detailsView");
                throw null;
            }
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.g();
            r8.b(r8Var, iVar, dVar.d(finderLiveCameraOptBeautyPowerfulSuitViewV2.getSuit(), iVar.f382003a, false));
        }
        r8Var.d(4);
        return oh5.f0.f319900a;
    }
}
