package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class jd implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rc f191569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191570f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ed f191571g;

    public jd(ed edVar, nx4.c cVar, rc rcVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191571g = edVar;
        this.f191568d = cVar;
        this.f191569e = rcVar;
        this.f191570f = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f191568d.L(true);
        o55.r rVar = this.f191569e.f192275i;
        nx4.c cVar = this.f191568d;
        ed edVar = this.f191571g;
        pz4.n.d(rVar, cVar, edVar.f190891w, edVar.f190890v, 49, 0, 1, this.f191570f.P0(), 0);
        edVar.f190891w = -1;
        edVar.f190890v = -1;
    }
}
