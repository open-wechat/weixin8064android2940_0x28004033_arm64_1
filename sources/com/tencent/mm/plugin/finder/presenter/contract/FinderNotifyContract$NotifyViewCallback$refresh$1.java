package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyViewCallback$refresh$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyViewCallback$refresh$1(FinderNotifyContract.NotifyViewCallback notifyViewCallback) {
        super(0);
        this.f116221d = notifyViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116221d;
        FinderNotifyContract.NotifyPresenter notifyPresenter = notifyViewCallback.f116161g;
        int i16 = notifyViewCallback.f116158d;
        notifyPresenter.k(i16, true);
        notifyViewCallback.f116161g.c(i16);
        return f0.f319900a;
    }
}
