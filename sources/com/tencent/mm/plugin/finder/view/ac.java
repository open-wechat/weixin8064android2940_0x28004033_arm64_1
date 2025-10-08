package com.tencent.mm.plugin.finder.view;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class ac implements gc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dc f123794a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc f123795b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wb f123796c;

    public ac(dc dcVar, bc bcVar, wb wbVar) {
        this.f123794a = dcVar;
        this.f123795b = bcVar;
        this.f123796c = wbVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.gc
    public void a(qd2.k0 item, FinderLiveShoppingCouponView view) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        if (item.f335598v.getInteger(21) != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeSuccessView", "#refreshView ops, click_button_action=" + item.f335598v.getInteger(21) + ". can not do anything.", null);
            return;
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        dc dcVar = this.f123794a;
        String str = dcVar.f124040q;
        bc bcVar = this.f123795b;
        String strE = np2.c.e(bcVar.f123872d);
        LinkedList linkedList = new LinkedList();
        String str2 = item.f335600x;
        if (str2 == null) {
            str2 = "";
        }
        linkedList.add(str2);
        wb wbVar = this.f123796c;
        s00.x0.oh(x0Var, 0L, 0L, str, strE, null, linkedList, wbVar.f125252b, bcVar.f123872d, false, new zb(item, view, dcVar, wbVar), 256, null);
    }
}
