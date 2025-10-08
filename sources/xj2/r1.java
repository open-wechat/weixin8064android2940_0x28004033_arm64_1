package xj2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMProcessBar;
import java.util.ArrayList;
import java.util.Collections;
import s65.o3;
import s65.q3;
import wq4.yk2;

/* loaded from: classes3.dex */
public final class r1 extends o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveReplayViewCallback f424223a;

    public r1(FinderLiveReplayViewCallback finderLiveReplayViewCallback) {
        this.f424223a = finderLiveReplayViewCallback;
    }

    @Override // s65.o3
    public void b(int i16) throws Resources.NotFoundException {
        yk2 yk2Var;
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424223a;
        View viewD = finderLiveReplayViewCallback.f117986g.d(R.id.f7r);
        View viewFindViewById = viewD != null ? viewD.findViewById(R.id.imc) : null;
        MMProcessBar mMProcessBar = viewFindViewById instanceof MMProcessBar ? (MMProcessBar) viewFindViewById : null;
        View viewD2 = finderLiveReplayViewCallback.f117986g.d(R.id.f7r);
        View viewFindViewById2 = viewD2 != null ? viewD2.findViewById(R.id.ile) : null;
        ak2.c cVar = k1.f424159r.a().f424163b;
        if ((cVar == null || (yk2Var = cVar.f4086a) == null || yk2Var.getInteger(3) != 0) ? false : true) {
            if (mMProcessBar != null) {
                mMProcessBar.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$initView$2$1", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$initView$2$1", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            finderLiveReplayViewCallback.f117986g.N(0);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "live list load finish is show", null);
            return;
        }
        BaseFeedLoader baseFeedLoader = ((s0) finderLiveReplayViewCallback.f117984e).f424228f;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
        if (mMProcessBar != null) {
            mMProcessBar.c(R.raw.finder_live_icon_location_loading, a3.f181960a.getResources().getColor(R.color.an));
        }
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(0);
        }
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$initView$2$1", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$initView$2$1", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "load more progress bar is show", null);
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "onLoadMoreEnd", null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "onRefreshBegin", null);
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424223a;
        finderLiveReplayViewCallback.f117986g.post(new q1(finderLiveReplayViewCallback));
    }

    @Override // s65.o3
    public void e(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "onRefreshEnd", null);
    }
}
