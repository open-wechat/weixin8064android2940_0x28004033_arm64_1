package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.wcdb.core.Database;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Void;", "invoke", "(Ljava/lang/Void;)Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgViewCallback$initView$8 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgViewCallback f115970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgViewCallback$initView$8(FinderMsgContract.MsgViewCallback msgViewCallback) {
        super(1);
        this.f115970d = msgViewCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderMsgContract.MsgPresenter msgPresenter = this.f115970d.f115941f;
        FinderMsgContract.f115902a.getClass();
        return Integer.valueOf(msgPresenter.e(Database.DictDefaultMatchValue, FinderMsgContract.f115904c, false, true));
    }
}
