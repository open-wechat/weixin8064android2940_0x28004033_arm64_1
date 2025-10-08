package com.tencent.mm.plugin.finder.search;

import wq4.dm2;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchUI f118211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderContactSearchUI finderContactSearchUI) {
        super(1);
        this.f118211d = finderContactSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f118211d.U6(fVar != null ? fVar.f66520a : 0, fVar != null ? fVar.f66521b : 0, fVar != null ? (dm2) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
