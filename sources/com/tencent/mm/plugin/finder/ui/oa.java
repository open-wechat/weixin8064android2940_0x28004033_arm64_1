package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class oa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMultiTaskRouterUI f121883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(FinderMultiTaskRouterUI finderMultiTaskRouterUI) {
        super(0);
        this.f121883d = finderMultiTaskRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderMultiTaskRouterUI.f120986q;
        FinderMultiTaskRouterUI finderMultiTaskRouterUI = this.f121883d;
        finderMultiTaskRouterUI.finish();
        finderMultiTaskRouterUI.overridePendingTransition(0, 0);
        return oh5.f0.f319900a;
    }
}
