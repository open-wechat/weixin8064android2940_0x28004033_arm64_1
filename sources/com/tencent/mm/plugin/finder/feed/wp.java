package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderRecommendReasonLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderRecommendReasonTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public abstract class wp extends j1 {

    /* renamed from: v */
    public final Fragment f105155v;

    /* renamed from: w */
    public View f105156w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(MMActivity context, int i16, int i17, boolean z16, Fragment fragment) {
        super(context, i16, i17, z16, 0, false, 48, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f105155v = fragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", "onGridItemClick", null);
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", sb6.toString(), null);
            Intent intent = new Intent();
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            BaseFeedLoader baseFeedLoader = u().f103191e;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderRecommendReasonLoader");
            FinderRecommendReasonLoader finderRecommendReasonLoader = (FinderRecommendReasonLoader) baseFeedLoader;
            intent.putExtra("KEY_BY_PASS", finderRecommendReasonLoader.f101759d);
            intent.putExtra("KEY_PREFETCH", finderRecommendReasonLoader.f101760e);
            com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
            fzVar.c(this.f101159d, intent);
            z22.x.e(intent, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            j0Var.getClass();
            intent.setClass(activity, FinderRecommendReasonTimelineUI.class);
            fzVar.c(activity, intent);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRecommendReasonTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRecommendReasonTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Fragment fragment = this.f105155v;
            kotlin.jvm.internal.o.g(fragment, "fragment");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            long itemId = j5Var.getItemId();
            RecyclerView recyclerView = this.f101166n.getRecyclerView();
            String string = ((BaseFinderFeed) j5Var).getUdfKv().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, itemId, recyclerView, 0, string, 0L, null, 104, null);
            fk2.i0.f230361a.b(al2VarJ3, j5Var, 18);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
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
        this.f101166n.setEnableRefresh(false);
        this.f101166n.setSuperNestedScroll(true);
        Fragment fragment = this.f105155v;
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
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", "getEmptyView", null);
        View viewG = g(R.id.dg3);
        if (viewG instanceof View) {
            return viewG;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View q() {
        MMActivity mMActivity = this.f101159d;
        View viewInflate = View.inflate(mMActivity, R.layout.bsd, null);
        this.f105156w = viewInflate;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$ViewCallback", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$ViewCallback", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view = this.f105156w;
        View viewFindViewById2 = view != null ? view.findViewById(R.id.ilh) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$ViewCallback", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$ViewCallback", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f101166n.setLoadMoreFooter(new ImageView(mMActivity));
        return this.f105156w;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", "getHeaderView", null);
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", "getItemDecoration", null);
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecommendReasonContract", "getLayoutManager", null);
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
