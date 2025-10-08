package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderSnsGridFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class jr extends j1 {

    /* renamed from: v */
    public final String f101257v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr(MMActivity context, int i16, int i17, boolean z16) {
        super(context, i16, i17, z16, 0, false, 48, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101257v = "Finder.FinderSnsPostUIContract.ViewCallback";
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.e_e);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN2 = holder.n(R.id.fuv);
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN3 = holder.n(R.id.a85);
        if (viewN3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN4 = holder.n(R.id.eig);
        if (viewN4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) holder.n(R.id.ebv);
        if (textView != null && textView.getVisibility() == 8) {
            View viewN5 = holder.n(R.id.fs4);
            if (viewN5 == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN6 = holder.n(R.id.fs4);
        if (viewN6 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setBackgroundColor(holder.f20431e.getResources().getColor(R.color.w));
        }
        TextView textView2 = (TextView) holder.n(R.id.ebv);
        if (textView2 != null) {
            textView2.setTextColor(-1);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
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
            com.tencent.mm.sdk.platformtools.m2.j(this.f101257v, sb6.toString(), null);
            boolean zIsPostFinish = baseFinderFeed.getFeedObject().isPostFinish();
            MMActivity activity = this.f101159d;
            if (!zIsPostFinish) {
                tw4.u7.makeText(activity, R.string.cwz, 0).show();
                return;
            }
            com.tencent.mm.plugin.finder.assist.r7.G(com.tencent.mm.plugin.finder.assist.r7.f97042a, this.f101159d, baseFinderFeed, null, 5, 0, 20, null);
            FinderSnsGridFeedUI finderSnsGridFeedUI = activity instanceof FinderSnsGridFeedUI ? (FinderSnsGridFeedUI) activity : null;
            if (finderSnsGridFeedUI != null) {
                finderSnsGridFeedUI.f103810s = true;
            }
            fk2.e4 e4Var = fk2.e4.f230297a;
            kotlin.jvm.internal.o.g(activity, "activity");
            String str = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).f126833p;
            if (str == null) {
                str = "";
            }
            fk2.e4.a(e4Var, str, 3, null, false, false, baseFinderFeed.getFeedObject().getId(), 28, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void O() {
        super.O();
        View viewP = p();
        View viewFindViewById = viewP != null ? viewP.findViewById(R.id.dfl) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.findViewById(R.id.df5).setOnClickListener(new ir(this));
            View viewFindViewById2 = this.f101159d.findViewById(R.id.ek);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderSnsPostUIContract$ViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return "";
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public /* bridge */ /* synthetic */ View r() {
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
        return "";
    }
}
