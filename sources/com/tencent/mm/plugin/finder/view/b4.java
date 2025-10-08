package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpringBackLayout f123852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f123853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(SpringBackLayout springBackLayout, FinderColumnFrameLayout finderColumnFrameLayout) {
        super(0);
        this.f123852d = springBackLayout;
        this.f123853e = finderColumnFrameLayout;
    }

    @Override // di5.a
    public Object invoke() {
        this.f123852d.post(new a4(this.f123853e));
        return oh5.f0.f319900a;
    }
}
