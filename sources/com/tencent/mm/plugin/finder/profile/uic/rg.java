package com.tencent.mm.plugin.finder.profile.uic;

import java.util.LinkedList;
import wq4.g01;

/* loaded from: classes2.dex */
public final class rg implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117297d;

    public rg(FinderProfileTabUIC finderProfileTabUIC) {
        this.f117297d = finderProfileTabUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.d().s(5801, this);
        if (n1Var instanceof g32.f5) {
            FinderProfileTabUIC finderProfileTabUIC = this.f117297d;
            if (i16 != 0 || i17 != 0) {
                finderProfileTabUIC.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "removeDraftFragment", null);
                ah0.v.V(new mh(finderProfileTabUIC));
                return;
            }
            g32.f5 f5Var = (g32.f5) n1Var;
            com.tencent.mm.protobuf.f fVar = f5Var.f235453g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetDraftResponse");
            LinkedList list = ((g01) fVar).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            if (list.isEmpty()) {
                finderProfileTabUIC.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "removeDraftFragment", null);
                ah0.v.V(new mh(finderProfileTabUIC));
            } else {
                com.tencent.mm.protobuf.f fVar2 = f5Var.f235453g.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetDraftResponse");
                boolean z16 = ((g01) fVar2).getInteger(4) == 1;
                finderProfileTabUIC.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "addDraftFragment", null);
                ah0.v.V(new dg(finderProfileTabUIC, z16));
            }
        }
    }
}
