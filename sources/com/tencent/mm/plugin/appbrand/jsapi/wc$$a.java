package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes6.dex */
public final /* synthetic */ class wc$$a implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f78801d;

    public /* synthetic */ wc$$a(wc wcVar) {
        this.f78801d = wcVar;
    }

    @Override // c65.a
    public final void dead() {
        wc wcVar = this.f78801d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = wcVar.f78793b;
        if (i1Var != null) {
            i1Var.t();
            wcVar.f78793b = null;
        }
    }
}
