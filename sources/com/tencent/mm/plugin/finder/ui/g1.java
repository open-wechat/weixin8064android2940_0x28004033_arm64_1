package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderBlackListUI f121597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(FinderBlackListUI finderBlackListUI) {
        super(1);
        this.f121597d = finderBlackListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderBlackListUI finderBlackListUI = this.f121597d;
        kotlinx.coroutines.l.d(us4.m.b(finderBlackListUI), null, null, new f1(finderBlackListUI, null), 3, null);
        return oh5.f0.f319900a;
    }
}
