package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class a50 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f105922p;

    /* renamed from: q, reason: collision with root package name */
    public final String f105923q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f105924r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f105925s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a50(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f105922p = rootView;
        this.f105923q = "FinderLivePromoteBubbleStatusPlugin";
        this.f105924r = oh5.h.a(new y40(this));
        this.f105925s = oh5.h.a(new x40(this));
        rootView.setOnTouchListener(new w40(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ((zd2.c6) P0(zd2.c6.class)).G.observe(this, new z40(this));
    }
}
