package com.tencent.mm.plugin.finder.feed.ui;

import wq4.dm2;

/* loaded from: classes2.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGallerySearchUI f104317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(FinderGallerySearchUI finderGallerySearchUI) {
        super(1);
        this.f104317d = finderGallerySearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f104317d.U6(fVar != null ? fVar.f66520a : 0, fVar != null ? fVar.f66521b : 0, fVar != null ? (dm2) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
