package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupSubDetailsView;
import java.util.List;

/* loaded from: classes3.dex */
public final class ba extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fa f111320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(fa faVar) {
        super(0);
        this.f111320d = faVar;
    }

    @Override // di5.a
    public Object invoke() {
        List<com.tencent.mm.plugin.finder.live.view.c5> subMakeupItems;
        fa faVar = this.f111320d;
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = faVar.f111791g;
        if (finderLiveCameraOptMakeupSubDetailsView != null && (subMakeupItems = finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems()) != null) {
            for (com.tencent.mm.plugin.finder.live.view.c5 c5Var : subMakeupItems) {
                qb2.ae aeVar = qb2.ae.f334170a;
                String strD = aeVar.d();
                int i16 = c5Var.f109823a;
                com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#setSubValueToDefault suitId=" + strD + " subType=" + i16, null);
                aeVar.g().remove(aeVar.a(strD, i16));
                sh0.t tVarB = faVar.b();
                String strD2 = aeVar.d();
                int i17 = c5Var.f109823a;
                tVarB.f(i17, aeVar.e(strD2, i17));
            }
        }
        fa.a(faVar);
        sh0.t tVarB2 = faVar.b();
        qb2.ae aeVar2 = qb2.ae.f334170a;
        sh0.f.a(tVarB2, aeVar2.i(aeVar2.d(), 2), false, false, 4, null);
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView2 = faVar.f111791g;
        if (finderLiveCameraOptMakeupSubDetailsView2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#reload", null);
            finderLiveCameraOptMakeupSubDetailsView2.setSelectedEffect(finderLiveCameraOptMakeupSubDetailsView2.selectedEffect);
            finderLiveCameraOptMakeupSubDetailsView2.d();
        }
        return oh5.f0.f319900a;
    }
}
