package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityTabUIC f96414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(FinderActivityTabUIC finderActivityTabUIC) {
        super(0);
        this.f96414d = finderActivityTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f96414d.getContext().getString(R.string.f8u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return ph5.c0.k(new i1(string, 0));
    }
}
