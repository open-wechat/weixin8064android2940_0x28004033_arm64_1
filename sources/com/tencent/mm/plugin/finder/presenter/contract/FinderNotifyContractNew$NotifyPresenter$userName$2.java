package com.tencent.mm.plugin.finder.presenter.contract;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import np2.c;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyPresenter$userName$2 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderNotifyContractNew.NotifyPresenter f116270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyPresenter$userName$2(FinderNotifyContractNew.NotifyPresenter notifyPresenter) {
        super(0);
        this.f116270d = notifyPresenter;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentActivity activity;
        String strE;
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116270d;
        return (notifyPresenter.f116231e != 1 || (activity = notifyPresenter.f116230d.getActivity()) == null || (strE = c.e(activity)) == null) ? "" : strE;
    }
}
