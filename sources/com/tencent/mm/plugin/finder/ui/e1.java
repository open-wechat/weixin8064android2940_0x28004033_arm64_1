package com.tencent.mm.plugin.finder.ui;

import wq4.kz0;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderBlackListUI f121403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(FinderBlackListUI finderBlackListUI) {
        super(1);
        this.f121403d = finderBlackListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kz0 it = (kz0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderBlackListUI finderBlackListUI = this.f121403d;
        kotlinx.coroutines.l.d(us4.m.b(finderBlackListUI), null, null, new d1(finderBlackListUI, it, null), 3, null);
        return oh5.f0.f319900a;
    }
}
