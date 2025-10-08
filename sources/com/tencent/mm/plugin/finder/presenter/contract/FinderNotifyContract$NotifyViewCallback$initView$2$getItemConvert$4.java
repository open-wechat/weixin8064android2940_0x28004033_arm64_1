package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.i3;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsf2/i3;", "msg", "Loh5/f0;", "invoke", "(Lsf2/i3;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$4 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$4(FinderNotifyContract.NotifyViewCallback notifyViewCallback) {
        super(1);
        this.f116193d = notifyViewCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        i3 msg = (i3) obj;
        o.g(msg, "msg");
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116193d.f116161g;
        notifyPresenter.getClass();
        FinderMsgOperateVM finderMsgOperateVM = notifyPresenter.f116092p;
        if (finderMsgOperateVM != null) {
            finderMsgOperateVM.h(msg);
        }
        return f0.f319900a;
    }
}
