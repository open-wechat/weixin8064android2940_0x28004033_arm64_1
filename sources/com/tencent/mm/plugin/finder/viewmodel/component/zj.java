package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes.dex */
public final class zj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f128500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f128501e;

    public zj(View view, fl flVar) {
        this.f128500d = view;
        this.f128501e = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        View view = this.f128500d;
        aVar.pe(view, "person_center_head");
        kq1.a aVar2 = (kq1.a) aVar.ae(view, 40, 25496);
        aVar2.xd(view, 40, 1, false);
        aVar2.da(view, new yj(view, this.f128501e));
    }
}
