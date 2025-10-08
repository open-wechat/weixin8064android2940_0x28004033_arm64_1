package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.ui.MMActivity;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import np2.c;
import ph5.n0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyPresenter$finderUserName$2 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$finderUserName$2(FinderNotifyContract.NotifyPresenter notifyPresenter) {
        super(0);
        this.f116116d = notifyPresenter;
    }

    @Override // di5.a
    public Object invoke() {
        FinderNotifyContract.NotifyViewCallback notifyViewCallback;
        MMActivity mMActivity;
        String strE;
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116116d;
        return (notifyPresenter.f116083d != 1 || (notifyViewCallback = (FinderNotifyContract.NotifyViewCallback) n0.X(notifyPresenter.f116091o)) == null || (mMActivity = notifyViewCallback.f116162h) == null || (strE = c.e(mMActivity)) == null) ? "" : strE;
    }
}
