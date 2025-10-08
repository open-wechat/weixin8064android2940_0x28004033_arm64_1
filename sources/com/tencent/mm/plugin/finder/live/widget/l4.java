package com.tencent.mm.plugin.finder.live.widget;

import wq4.hk1;
import wq4.wl1;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class l4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r4 f112403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f112404b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f112405c;

    public l4(r4 r4Var, boolean z16, boolean z17) {
        this.f112403a = r4Var;
        this.f112404b = z16;
        this.f112405c = z17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        yx2 yx2Var;
        yx2 yx2Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        r4 r4Var = this.f112403a;
        r4Var.f113001n = false;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            hk1 hk1Var = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            r4Var.f112997j = hk1Var;
            r4Var.f112999l = (hk1Var == null || (yx2Var2 = (yx2) hk1Var.getCustom(0)) == null) ? null : yx2Var2.getString(2);
            hk1 hk1Var2 = r4Var.f112997j;
            r4Var.f113000m = (hk1Var2 == null || (yx2Var = (yx2) hk1Var2.getCustom(0)) == null) ? false : yx2Var.getBoolean(1);
            boolean z16 = this.f112405c;
            boolean z17 = this.f112404b;
            if (z17) {
                r4.a(r4Var);
            } else if (z16) {
                r4Var.j();
            } else {
                r4.b(r4Var);
            }
            StringBuilder sb6 = new StringBuilder("CgiFinderLiveGetGameTeamInfo hasContinue: ");
            sb6.append(r4Var.f113000m);
            sb6.append(", hasLastBuffer: ");
            sb6.append(r4Var.f112999l != null);
            sb6.append(", isLoadMore: ");
            sb6.append(z17);
            sb6.append(", isResume: ");
            sb6.append(z16);
            com.tencent.mm.sdk.platformtools.m2.j(r4Var.f112991d, sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
