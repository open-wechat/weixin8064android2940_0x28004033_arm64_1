package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class mp implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f191809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191810e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ip f191811f;

    public mp(ip ipVar, cq cqVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191811f = ipVar;
        this.f191809d = cqVar;
        this.f191810e = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ip ipVar = this.f191811f;
        ipVar.f191522s.L(true);
        cq cqVar = this.f191809d;
        pz4.n.e(cqVar.f190754h, ipVar.f191522s, ipVar.f191526w, ipVar.f191525v, 1, cqVar.f190755i.f342672n, this.f191810e.P0());
        cqVar.f190755i.f342672n = 1;
        ipVar.f191526w = -1;
        ipVar.f191525v = -1;
    }
}
