package com.tencent.mm.plugin.finder.lottery.history;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderLotteryContract.ViewCallback f113928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BaseFinderLotteryContract.ViewCallback viewCallback) {
        super(0);
        this.f113928d = viewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f113928d.f115642d.findViewById(R.id.f40819dg3);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return f0.f319900a;
    }
}
