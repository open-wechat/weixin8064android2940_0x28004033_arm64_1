package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.ui.MMActivity;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import np2.c;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgPresenter$finderUsername$2 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgPresenter f115926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgPresenter$finderUsername$2(FinderMsgContract.MsgPresenter msgPresenter) {
        super(0);
        this.f115926d = msgPresenter;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMsgContract.MsgViewCallback msgViewCallback;
        MMActivity mMActivity;
        String strE;
        FinderMsgContract.MsgPresenter msgPresenter = this.f115926d;
        return (msgPresenter.f115905d != 1 || (msgViewCallback = msgPresenter.f115909h) == null || (mMActivity = msgViewCallback.f115942g) == null || (strE = c.e(mMActivity)) == null) ? "" : strE;
    }
}
