package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j3;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "isLiked", "Lsf2/j3;", "msg", "Loh5/f0;", "invoke", "(ZLsf2/j3;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$2 extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$2(FinderNotifyContractNew.NotifyViewCallback notifyViewCallback) {
        super(2);
        this.f116291d = notifyViewCallback;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        j3 msg = (j3) obj2;
        o.g(msg, "msg");
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116291d.f116273e;
        notifyPresenter.getClass();
        FinderMsgOperateVM finderMsgOperateVM = notifyPresenter.f116246w;
        if (finderMsgOperateVM != null) {
            finderMsgOperateVM.e(zBooleanValue, msg, FinderMsgOperateVM.f116050f.a(msg.f355358d));
            return f0.f319900a;
        }
        o.o("msgOperateVM");
        throw null;
    }
}
