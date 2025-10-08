package com.tencent.mm.plugin.finder.view;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class ui extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(FinderSnsHeaderView finderSnsHeaderView) {
        super(0);
        this.f125135d = finderSnsHeaderView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSnsHeaderView finderSnsHeaderView = this.f125135d;
        androidx.recyclerview.widget.c2 adapter = finderSnsHeaderView.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView.LayoutManager layoutManager = finderSnsHeaderView.getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderSnsHeaderView$viewCallback$1$onChanged$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/view/FinderSnsHeaderView$viewCallback$1$onChanged$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        finderSnsHeaderView.a();
        View clearBtn = finderSnsHeaderView.getClearBtn();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(clearBtn, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderSnsHeaderView", "refreshClearBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        clearBtn.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(clearBtn, "com/tencent/mm/plugin/finder/view/FinderSnsHeaderView", "refreshClearBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        finderSnsHeaderView.getClearBtn().post(new qi(finderSnsHeaderView));
        finderSnsHeaderView.getClearBtn().setOnClickListener(new ti(finderSnsHeaderView));
        return oh5.f0.f319900a;
    }
}
