package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class FinderBlockListContract$BlockListPresenter$initData$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListContract.BlockListPresenter f115657d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBlockListContract$BlockListPresenter$initData$1(FinderBlockListContract.BlockListPresenter blockListPresenter) {
        super(0);
        this.f115657d = blockListPresenter;
    }

    @Override // di5.a
    public Object invoke() {
        FinderBlockListContract.BlockListPresenter blockListPresenter = this.f115657d;
        blockListPresenter.f115654g = null;
        blockListPresenter.c();
        return f0.f319900a;
    }
}
