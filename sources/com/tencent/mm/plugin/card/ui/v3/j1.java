package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.o3;
import s65.q3;

/* loaded from: classes4.dex */
public final class j1 extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89956a;

    public j1(VipCardListUI vipCardListUI) {
        this.f89956a = vipCardListUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        VipCardListUI vipCardListUI = this.f89956a;
        String str = vipCardListUI.f89889m;
        ah0.v.V(new i1(vipCardListUI));
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        VipCardListUI vipCardListUI = this.f89956a;
        String str = vipCardListUI.f89889m;
        vipCardListUI.getClass();
        if (vipCardListUI.f89902z) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = vipCardListUI.f89891o;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.H(null);
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
    }
}
