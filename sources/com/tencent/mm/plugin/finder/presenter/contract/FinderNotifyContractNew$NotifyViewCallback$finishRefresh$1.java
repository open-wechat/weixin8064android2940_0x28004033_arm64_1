package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyViewCallback$finishRefresh$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f116288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116289e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyViewCallback$finishRefresh$1(boolean z16, FinderNotifyContractNew.NotifyViewCallback notifyViewCallback) {
        super(0);
        this.f116288d = z16;
        this.f116289e = notifyViewCallback;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        boolean z16 = this.f116288d;
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116289e;
        if (z16) {
            String string = a3.f181960a.getResources().getString(R.string.epa);
            int color = a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_3);
            String str = FinderNotifyContractNew.NotifyViewCallback.f116271t;
            notifyViewCallback.l(string, color, false);
        } else {
            String str2 = FinderNotifyContractNew.NotifyViewCallback.f116271t;
            notifyViewCallback.l(null, 0, false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = notifyViewCallback.f116275g;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.P(0);
        }
        String str3 = FinderNotifyContractNew.NotifyViewCallback.f116271t;
        StringBuilder sb6 = new StringBuilder("finishRefresh: onFinishRefresh notifyDataSetChanged:");
        sb6.append(notifyViewCallback.f116274f);
        sb6.append(" size:");
        RecyclerView recyclerView = notifyViewCallback.f116282q;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        c2 adapter = recyclerView.getAdapter();
        sb6.append(adapter != null ? Integer.valueOf(adapter.getItemCount()) : null);
        m2.j(str3, sb6.toString(), null);
        return f0.f319900a;
    }
}
