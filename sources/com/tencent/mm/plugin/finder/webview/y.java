package com.tencent.mm.plugin.finder.webview;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderWebViewHelper finderWebViewHelper) {
        super(3);
        this.f128740d = finderWebViewHelper;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        this.f128740d.onCreateBoxWebViewEnd(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
        return oh5.f0.f319900a;
    }
}
