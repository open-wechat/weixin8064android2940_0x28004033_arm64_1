package com.tencent.mm.plugin.finder.webview;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l0 f128680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(1);
        this.f128680d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ep2.s debugInfo = (ep2.s) obj;
        kotlin.jvm.internal.o.g(debugInfo, "debugInfo");
        p0 p0Var = this.f128680d.f128693l;
        FinderWebViewHelper finderWebViewHelper = p0Var instanceof FinderWebViewHelper ? (FinderWebViewHelper) p0Var : null;
        if (finderWebViewHelper == null) {
            return null;
        }
        finderWebViewHelper.reloadUrl(debugInfo.f223002a);
        return oh5.f0.f319900a;
    }
}
