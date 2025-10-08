package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;

/* loaded from: classes2.dex */
public final class x60 extends u60 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y60 f128262e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f128263f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x60(y60 y60Var, int i16) {
        super(y60Var, i16);
        this.f128262e = y60Var;
        this.f128263f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("startPreload: start tabType = ");
        int i16 = this.f127983d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderTabPreloadUIC", sb6.toString(), null);
        this.f128262e.f128368e.remove(Integer.valueOf(i16));
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(this.f128263f);
        if (i1VarD3 != null) {
            StringBuilder sb7 = new StringBuilder("[performInsidePreload] tabType=");
            int i17 = i1VarD3.f24094a;
            sb7.append(i17);
            sb7.append(", cache.resp is null = ");
            cj2.x xVar = i1VarD3.f24112s;
            sb7.append(xVar.f24186b == null);
            com.tencent.mm.sdk.platformtools.m2.j(i1VarD3.f24096c, sb7.toString(), null);
            if (xVar.f24186b == null && ((to2.l0) ((oh5.n) i1VarD3.f24095b.f115631f).getValue()).F3(i17)) {
                cj2.i1.r(i1VarD3, cj2.d0.f24052o, null, new cj2.q0(i1VarD3), 2, null);
            }
        }
    }
}
