package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class yc implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rc f193112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193113f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tc f193114g;

    public yc(tc tcVar, nx4.c cVar, rc rcVar, com.tencent.mm.storage.i8 i8Var) {
        this.f193114g = tcVar;
        this.f193111d = cVar;
        this.f193112e = rcVar;
        this.f193113f = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f193111d.L(true);
        o55.r rVar = this.f193112e.f192275i;
        nx4.c cVar = this.f193111d;
        tc tcVar = this.f193114g;
        pz4.n.d(rVar, cVar, tcVar.f192659w, tcVar.f192658v, 49, 0, 1, this.f193113f.P0(), 0);
        tcVar.f192659w = -1;
        tcVar.f192658v = -1;
    }
}
