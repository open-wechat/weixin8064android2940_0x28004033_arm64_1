package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class bh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderShareFeedDetailUI f121286d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(FinderShareFeedDetailUI finderShareFeedDetailUI) {
        super(1);
        this.f121286d = finderShareFeedDetailUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).intValue() != 0) {
            return null;
        }
        dk dkVar = this.f121286d.f121113s;
        if (dkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        sf2.j5 j5VarL0 = dkVar.l0();
        if (j5VarL0 instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5VarL0;
        }
        return null;
    }
}
