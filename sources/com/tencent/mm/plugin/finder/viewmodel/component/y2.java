package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderFavDrawer;

/* loaded from: classes2.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFavDrawer f128350d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(FinderFavDrawer finderFavDrawer) {
        super(1);
        this.f128350d = finderFavDrawer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFavDrawer finderFavDrawer = this.f128350d;
        if (finderFavDrawer != null) {
            finderFavDrawer.t(it);
        }
        return oh5.f0.f319900a;
    }
}
