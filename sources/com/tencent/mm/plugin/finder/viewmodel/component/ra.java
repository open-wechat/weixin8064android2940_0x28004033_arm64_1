package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ra extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderDescPanelUIC f127652f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ea f127653g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, FinderDescPanelUIC finderDescPanelUIC, ea eaVar) {
        super(0);
        this.f127650d = s0Var;
        this.f127651e = baseFinderFeed;
        this.f127652f = finderDescPanelUIC;
        this.f127653g = eaVar;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f127650d;
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null && baseFinderFeed.getItemId() == this.f127651e.getItemId()) {
            this.f127652f.Q3(this.f127653g, s0Var, true);
        }
        return oh5.f0.f319900a;
    }
}
