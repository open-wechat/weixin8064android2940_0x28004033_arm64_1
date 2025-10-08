package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class ug extends c75.r {
    public ug() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.bp);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.xo);
    }

    @Override // c75.r
    public int e() {
        return R.layout.j;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        holder.n(R.id.jto).setOnClickListener(new tg(holder));
    }

    @Override // c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, sf2.r item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_IS_BUBBLE_BOOLEAN_SYNC, true);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedMsgNotifyConvert", "item count = " + item.f355549d + ",item avatar = " + item.f355553h + ", isEnableBubble:" + zO, null);
        if (item.f355549d <= 0 || !zO) {
            View viewN = holder.n(R.id.jto);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = holder.n(R.id.jto);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.sdk.platformtools.x8.K0(item.f355553h)) {
            View viewN3 = holder.n(R.id.jsx);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN4 = holder.n(R.id.jsx);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FeedHeaderMsgNotifyData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarL = p1Var.l();
            oe2.z3 z3Var = new oe2.z3(item.f355553h, f40.f119622f);
            View viewN5 = holder.n(R.id.jsx);
            kotlin.jvm.internal.o.f(viewN5, "getView(...)");
            dVarL.c(z3Var, (ImageView) viewN5, p1Var.h(oe2.o1.f319033o));
        }
        TextView textView = (TextView) holder.n(R.id.jib);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.plugin.finder.feed.ru ruVar = yx.E1;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(ruVar.d(context, item.f355552g, item.f355550e, item.f355551f, item.f355549d));
        int iC = ruVar.c();
        ViewGroup.LayoutParams layoutParams = holder.n(R.id.jto).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2.width != iC) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedMsgNotifyConvert", "change layoutParam calcWidth: " + iC + " width:" + layoutParams2.width, null);
            layoutParams2.width = iC;
            holder.n(R.id.jto).setLayoutParams(layoutParams2);
        }
    }
}
