package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j5 f106710a;

    public g5(j5 j5Var) {
        this.f106710a = j5Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorDescEditPlugin", "CgiFinderLiveModBasicInfo errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        int i16 = fVar.f66520a;
        j5 j5Var = this.f106710a;
        if (i16 == 0 && fVar.f66521b == 0) {
            tw4.u7.h(j5Var.f3734d.getContext(), j5Var.f3734d.getContext().getString(R.string.dc9));
        } else {
            tw4.u7.h(j5Var.f3734d.getContext(), j5Var.f3734d.getContext().getString(R.string.dc_));
        }
        j5Var.s1(false);
        j5Var.K0(8);
        return oh5.f0.f319900a;
    }
}
