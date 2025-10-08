package com.tencent.mm.plugin.finder.ui;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class ch extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderShareFeedDetailUI f121320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(FinderShareFeedDetailUI finderShareFeedDetailUI) {
        super(2);
        this.f121320d = finderShareFeedDetailUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        dk dkVar = this.f121320d.f121113s;
        if (dkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        sf2.j5 j5VarL0 = dkVar.l0();
        if (j5VarL0 == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(j5VarL0);
        return linkedList;
    }
}
