package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class bm implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ OccupyFinderUI25 f103982a;

    /* renamed from: b */
    public final /* synthetic */ FinderLocalFeedLoader f103983b;

    public bm(OccupyFinderUI25 occupyFinderUI25, FinderLocalFeedLoader finderLocalFeedLoader) {
        this.f103982a = occupyFinderUI25;
        this.f103983b = finderLocalFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) throws Resources.NotFoundException {
        int i17;
        int i18;
        oe oeVar = this.f103982a.f103861z;
        if (oeVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        FinderLocalFeedLoader finderLocalFeedLoader = this.f103983b;
        boolean z16 = finderLocalFeedLoader.f121540i;
        boolean z17 = finderLocalFeedLoader.f121541m;
        com.tencent.mm.plugin.finder.feed.l0 l0Var = oeVar.f103031e;
        ge geVar = l0Var instanceof ge ? (ge) l0Var : null;
        if (geVar == null) {
            return;
        }
        MMActivity mMActivity = oeVar.f103030d;
        View viewFindViewById = mMActivity.findViewById(R.id.imn);
        if (viewFindViewById == null) {
            i17 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            i17 = 0;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onInitEnd", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onInitEnd", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oeVar.l().setEnableRefresh(z16);
        oeVar.l().setEnableLoadMore(z17);
        BaseFeedLoader baseFeedLoader = geVar.f101244s;
        ArrayList dataListJustForAdapter = baseFeedLoader != null ? baseFeedLoader.getDataListJustForAdapter() : null;
        if (dataListJustForAdapter != null) {
            Iterator it = dataListJustForAdapter.iterator();
            i18 = i17;
            while (it.hasNext()) {
                if ((((sf2.j5) it.next()).getItemId() == geVar.f104330v ? 1 : i17) != 0) {
                    break;
                } else {
                    i18++;
                }
            }
            i18 = -1;
        } else {
            i18 = -1;
        }
        if (i18 >= 0) {
            RecyclerView.LayoutManager layoutManager = oeVar.getRecyclerView().getLayoutManager();
            if (layoutManager != null) {
                FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                arrayList2.add(Integer.valueOf(i18));
                Collections.reverse(arrayList2);
                ie0.a.d(finderLinearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onInitEnd", "(ZZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                finderLinearLayoutManager.P(((Integer) arrayList2.get(i17)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onInitEnd", "(ZZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            if (!z16) {
                RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = oeVar.l().getStickTopLoadingLayout();
                if (stickTopLoadingLayout != null) {
                    stickTopLoadingLayout.setVisibility(8);
                }
                oeVar.l().setStickTopLoadingLayout(null);
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).D3(oeVar.getRecyclerView());
            return;
        }
        String string = mMActivity.getResources().getString(R.string.d0g);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        RecyclerView recyclerView = oeVar.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        oh5.g gVar = oeVar.f104594t;
        TextView textView = (TextView) ((View) ((oh5.n) gVar).getValue()).findViewById(R.id.cti);
        if (textView != null) {
            textView.setTextColor(-1);
        }
        View view = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "showErrorUi", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(i17)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "showErrorUi", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if ((string.length() != 0 ? i17 : 1) != 0) {
            textView.setText(R.string.cv_);
        } else {
            textView.setText(string);
        }
    }
}
