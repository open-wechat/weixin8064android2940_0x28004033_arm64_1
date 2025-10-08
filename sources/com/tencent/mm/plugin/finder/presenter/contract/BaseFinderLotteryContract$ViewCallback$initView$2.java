package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class BaseFinderLotteryContract$ViewCallback$initView$2 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderLotteryContract.ViewCallback f115648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderLotteryContract$ViewCallback$initView$2(BaseFinderLotteryContract.ViewCallback viewCallback) {
        super(0);
        this.f115648d = viewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        this.f115648d.f115643e.f115637d.requestRefresh();
        return f0.f319900a;
    }
}
