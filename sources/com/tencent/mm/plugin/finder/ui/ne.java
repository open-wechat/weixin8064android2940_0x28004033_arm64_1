package com.tencent.mm.plugin.finder.ui;

import wq4.q04;

/* loaded from: classes13.dex */
public final class ne extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f121856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(q04 q04Var, FinderSelectCoverUI finderSelectCoverUI) {
        super(1);
        this.f121856d = q04Var;
        this.f121857e = finderSelectCoverUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).longValue();
        if (j42.e0.b(this.f121856d)) {
            ((rd5.t0) rd5.t0.f344539d).g(new me(this.f121857e, this.f121856d));
        }
        return oh5.f0.f319900a;
    }
}
