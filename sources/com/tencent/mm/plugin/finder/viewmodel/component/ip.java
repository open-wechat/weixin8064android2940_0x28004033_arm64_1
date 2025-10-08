package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ip extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f126683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        super(0);
        this.f126683d = finderImmersiveVideoUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return y32.r.a(this.f126683d.getRootView().findViewById(R.id.cg7));
    }
}
