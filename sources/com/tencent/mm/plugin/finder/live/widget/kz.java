package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class kz implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f112380a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f112381b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f112382c;

    public kz(kotlinx.coroutines.x0 x0Var, FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, di5.a aVar) {
        this.f112380a = x0Var;
        this.f112381b = finderLiveVisitorFinderDetailWidget;
        this.f112382c = aVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        kotlinx.coroutines.x0 x0Var = this.f112380a;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget = this.f112381b;
        kotlinx.coroutines.l.d(x0Var, f3Var, null, new jz(finderLiveVisitorFinderDetailWidget, this.f112382c, null), 2, null);
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveVisitorFinderDetailWidget.f111190d, "request finderUserpagePreview failed: " + ((Integer) obj), null);
    }
}
