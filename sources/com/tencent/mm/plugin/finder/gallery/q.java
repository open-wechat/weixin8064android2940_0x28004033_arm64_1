package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryFragment f105564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderGalleryFragment finderGalleryFragment) {
        super(1);
        this.f105564d = finderGalleryFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderGalleryFragment finderGalleryFragment = this.f105564d;
        a0 a0Var = finderGalleryFragment.f105496w;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        a0Var.i();
        v0 v0Var = finderGalleryFragment.f105497x;
        if (v0Var != null) {
            RefreshLoadMoreLayout.T(v0Var.f101166n, 0, false, null, 7, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
