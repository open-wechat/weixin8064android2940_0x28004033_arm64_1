package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class al extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bl f100410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f100411e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(bl blVar, MMActivity mMActivity) {
        super(1);
        this.f100410d = blVar;
        this.f100411e = mMActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View viewP;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        bl blVar = this.f100410d;
        if (blVar.f103191e.getSize() == 0) {
            j1 j1Var = blVar.f103192f;
            if (j1Var != null && (viewP = j1Var.p()) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setBackground(this.f100411e.getDrawable(R.color.a9e));
                TextView textView = (TextView) viewP.findViewById(R.id.dft);
                if (textView != null) {
                    textView.setVisibility(0);
                }
                View viewFindViewById = viewP.findViewById(R.id.lbi);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = viewP.findViewById(R.id.m2g);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            j1 j1Var2 = blVar.f103192f;
            RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var2 != null ? j1Var2.f101166n : null;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableLoadMore(false);
            }
        } else {
            j1 j1Var3 = blVar.f103192f;
            View viewP2 = j1Var3 != null ? j1Var3.p() : null;
            if (viewP2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view = viewP2;
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderMemberFeedUIContract$MemberFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
