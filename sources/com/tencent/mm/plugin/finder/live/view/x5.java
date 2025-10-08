package com.tencent.mm.plugin.finder.live.view;

import wq4.nt2;

/* loaded from: classes.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f110377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f110378e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(String str, c6 c6Var) {
        super(4);
        this.f110377d = str;
        this.f110378e = c6Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String link = (String) obj3;
        kotlin.jvm.internal.o.g(link, "link");
        String str = this.f110377d;
        c6 c6Var = this.f110378e;
        ah0.v.V(new w5(((Number) obj).intValue(), str, link, c6Var, (nt2) obj4, (String) obj2));
        return oh5.f0.f319900a;
    }
}
