package com.tencent.mm.plugin.finder.ui;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f121909d;

    /* renamed from: e */
    public final /* synthetic */ FinderFansListUI f121910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(com.tencent.mm.modelbase.n1 n1Var, FinderFansListUI finderFansListUI) {
        super(1);
        this.f121909d = n1Var;
        this.f121910e = finderFansListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedListO = ((g32.g5) this.f121909d).O();
        if (linkedListO == null) {
            return null;
        }
        FinderFansListUI finderFansListUI = this.f121910e;
        ((cl2.b) ((oh5.n) finderFansListUI.f120889x).getValue()).a();
        ((cl2.b) ((oh5.n) finderFansListUI.f120889x).getValue()).c(linkedListO);
        return oh5.f0.f319900a;
    }
}
