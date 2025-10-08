package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgViewCallback$initView$9 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgViewCallback f115971d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgViewCallback$initView$9(FinderMsgContract.MsgViewCallback msgViewCallback) {
        super(0);
        this.f115971d = msgViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMsgContract.MsgPresenter msgPresenter = this.f115971d.f115941f;
        FinderMsgContract.MsgViewCallback msgViewCallback = msgPresenter.f115909h;
        if (msgViewCallback != null) {
            v.V(new FinderMsgContract$MsgViewCallback$showRefreshTip$1(null, msgViewCallback, false, 0));
        }
        FinderMsgContract.MsgViewCallback msgViewCallback2 = msgPresenter.f115909h;
        if (msgViewCallback2 != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = msgViewCallback2.f115945m;
            if (refreshLoadMoreLayout == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.L(false);
        }
        return f0.f319900a;
    }
}
