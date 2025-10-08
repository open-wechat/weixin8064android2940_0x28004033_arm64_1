package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public abstract class m7 extends j1 {

    /* renamed from: v */
    public final Fragment f101492v;

    /* renamed from: w */
    public final String f101493w;

    /* JADX WARN: Illegal instructions before constructor call */
    public m7(MMActivity context, Fragment fragment, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        super(context, i16, i17, z17, 0, false, 48, null);
        this.f101492v = fragment;
        this.f101493w = "Finder.FinderFavFeedUIContract.FavFeedViewCallback";
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapter);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallbackcom/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V", this, array);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        yo3.l.INSTANCE.b(540999706);
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0 && iX < u().f103191e.getSize()) {
            sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
            if (!(j5Var instanceof BaseFinderFeed)) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallbackcom/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V");
                return;
            }
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            com.tencent.mm.sdk.platformtools.m2.j(this.f101493w, sb6.toString(), null);
            Intent intent = new Intent();
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            BaseFeedLoader baseFeedLoader = u().f103191e;
            FinderFavFeedLoader finderFavFeedLoader = baseFeedLoader instanceof FinderFavFeedLoader ? (FinderFavFeedLoader) baseFeedLoader : null;
            intent.putExtra("key_active_topic_id", finderFavFeedLoader != null ? finderFavFeedLoader.f101547m : 0L);
            z22.x.e(intent, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Na(this.f101159d, intent, 10001);
            Fragment fragment = this.f101492v;
            kotlin.jvm.internal.o.g(fragment, "fragment");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, j5Var.getItemId(), this.f101166n.getRecyclerView(), 0, null, 0L, null, 120, null);
            fk2.i0.f230361a.b(al2VarJ3, j5Var, 18);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallbackcom/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
        if (u().f103191e.getSize() <= this.f101165m * 3) {
            BaseFeedLoader baseFeedLoader = u().f103191e;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader");
            if (((FinderFavFeedLoader) baseFeedLoader).f101545h) {
                RefreshLoadMoreLayout.K(this.f101166n, false, 1, null);
            }
        }
        BaseFeedLoader baseFeedLoader2 = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader");
        FinderFavFeedLoader finderFavFeedLoader = (FinderFavFeedLoader) baseFeedLoader2;
        int i16 = finderFavFeedLoader.f101544g - 1;
        finderFavFeedLoader.f101544g = i16;
        View view = this.f101171s;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.cu2) : null;
        if (textView == null) {
            return;
        }
        textView.setText(this.f101159d.getResources().getString(R.string.cuu, Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void O() {
        View viewP = p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) viewP.findViewById(R.id.dft);
            if (textView != null) {
                textView.setVisibility(0);
            }
            View viewFindViewById = viewP.findViewById(R.id.lbi);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewP.findViewById(R.id.m2g);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void Q() {
        TextView textView;
        String string;
        BaseFeedLoader baseFeedLoader = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader");
        boolean z16 = ((FinderFavFeedLoader) baseFeedLoader).f101547m == 0;
        View f200111x = this.f101166n.getF200111x();
        if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            if (z16) {
                AbstractCollection dataList = u().f103191e.getDataList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : dataList) {
                    if (obj instanceof BaseFinderFeed) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                String strD = dl2.c0.f214813a.d("FinderObjectDynamicItemKey_FinderFavFeedFooterHint");
                if (strD != null) {
                    string = String.format(strD, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                    kotlin.jvm.internal.o.f(string, "format(...)");
                } else {
                    string = null;
                }
                if (string == null) {
                    string = textView.getContext().getResources().getString(R.string.cun, Integer.valueOf(size));
                }
                textView.setText(string);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        View f200111x2 = this.f101166n.getF200111x();
        View viewFindViewById = f200111x2 != null ? f200111x2.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            int i16 = z16 ? 8 : 0;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "refreshFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "refreshFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        h42.n nVarM3;
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        TextView textView = (TextView) g(R.id.dft);
        if (textView != null) {
            String strD = dl2.c0.f214813a.d("FinderObjectDynamicItemKey_FinderFavEmptyTips");
            if (strD == null) {
                strD = this.f101159d.getString(R.string.cul);
            }
            textView.setText(strD);
        }
        Fragment fragment = this.f101492v;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).e(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(getRecyclerView());
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        Object obj = reason.f352591d;
        if (obj == null || !(obj instanceof Integer)) {
            return null;
        }
        Resources resources = this.f101159d.getResources();
        Object obj2 = reason.f352591d;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        return resources.getString(R.string.cuu, obj2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View viewG = g(R.id.dg3);
        if (viewG instanceof View) {
            return viewG;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        MMActivity mMActivity = this.f101159d;
        int dimension = (int) mMActivity.getResources().getDimension(R.dimen.cz);
        String string = mMActivity.getString(R.string.cuo);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return j42.q0.i(string, this.f101159d, '#', R.raw.icons_outlined_star_new_bold, R.color.FG_0, dimension, dimension);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void x(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352593f) {
            return;
        }
        Q();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void y(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        View viewP = p();
        if (viewP != null) {
            androidx.recyclerview.widget.c2 adapter = getRecyclerView().getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (reason.f352589b != -1) {
                if ((wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0) {
                    O();
                    RefreshLoadMoreLayout refreshLoadMoreLayout = this.f101166n;
                    if (refreshLoadMoreLayout == null) {
                        return;
                    }
                    refreshLoadMoreLayout.setVisibility(0);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f101166n;
                if (refreshLoadMoreLayout2 != null) {
                    refreshLoadMoreLayout2.setVisibility(0);
                }
                if (reason.f352593f) {
                    return;
                }
                Q();
                View f200111x = this.f101166n.getF200111x();
                if (f200111x == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(f200111x, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewP, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) viewP.findViewById(R.id.dft);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) viewP.findViewById(R.id.m2g);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View viewFindViewById = viewP.findViewById(R.id.lbi);
            if (viewFindViewById != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", "handleRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewP.findViewById(R.id.m2g);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new l7(viewP, this));
            }
            BaseFeedLoader baseFeedLoader = u().f103191e;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader");
            AbstractCollection dataList = ((FinderFavFeedLoader) baseFeedLoader).getDataList();
            if (!dataList.isEmpty()) {
                dataList.clear();
                BaseFeedLoader baseFeedLoader2 = u().f103191e;
                BaseFinderFeedLoader baseFinderFeedLoader = baseFeedLoader2 instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader2 : null;
                if (baseFinderFeedLoader != null) {
                    baseFinderFeedLoader.onDataChanged();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean z(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return true;
    }
}
