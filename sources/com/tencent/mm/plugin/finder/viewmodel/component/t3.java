package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDrawerUIC f127831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(1);
        this.f127831d = finderProfileDrawerUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f127831d;
        if (finderProfileDrawerUIC != null) {
            finderProfileDrawerUIC.f125618q.remove(it);
        }
        return oh5.f0.f319900a;
    }
}
