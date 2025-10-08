package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import di5.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.q3;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyViewCallback$finishLoadMore$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f116287e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyViewCallback$finishLoadMore$1(FinderNotifyContractNew.NotifyViewCallback notifyViewCallback, List list) {
        super(0);
        this.f116286d = notifyViewCallback;
        this.f116287e = list;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = new q3(1);
        q3Var.f352594g = false;
        List list = this.f116287e;
        q3Var.f352593f = true ^ list.isEmpty();
        q3Var.f352595h = list.size();
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f116286d.f116275g;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(q3Var);
        }
        return f0.f319900a;
    }
}
