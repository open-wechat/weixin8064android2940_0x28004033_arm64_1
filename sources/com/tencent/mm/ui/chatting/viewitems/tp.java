package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class tp implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f192742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pp f192744f;

    public tp(pp ppVar, cq cqVar, com.tencent.mm.storage.i8 i8Var) {
        this.f192744f = ppVar;
        this.f192742d = cqVar;
        this.f192743e = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        pp ppVar = this.f192744f;
        ppVar.f192101s.L(true);
        cq cqVar = this.f192742d;
        pz4.n.e(cqVar.f190754h, ppVar.f192101s, ppVar.f192105w, ppVar.f192104v, 1, cqVar.f190755i.f342672n, this.f192743e.P0());
        cqVar.f190755i.f342672n = 1;
        ppVar.f192105w = -1;
        ppVar.f192104v = -1;
    }
}
