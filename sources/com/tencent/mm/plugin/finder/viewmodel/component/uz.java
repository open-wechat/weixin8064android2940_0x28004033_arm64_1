package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.SpringBackLayout;

/* loaded from: classes.dex */
public final class uz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SpringBackLayout f128049d;

    /* renamed from: e */
    public final /* synthetic */ c00 f128050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz(SpringBackLayout springBackLayout, c00 c00Var) {
        super(0);
        this.f128049d = springBackLayout;
        this.f128050e = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        c00 c00Var = this.f128050e;
        SpringBackLayout springBackLayout = this.f128049d;
        springBackLayout.post(new tz(c00Var, springBackLayout));
        return oh5.f0.f319900a;
    }
}
