package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.EllipsizedTextView;
import com.tencent.mm.plugin.finder.view.FadeOutLinearLayout;
import com.tencent.mm.plugin.finder.view.FinderAuthorAreaLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ug {
    public ug(kotlin.jvm.internal.i iVar) {
    }

    public final void a(c75.s0 holder, FrameLayout feedHeaderBar, long j16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(feedHeaderBar, "feedHeaderBar");
        View viewFindViewById = feedHeaderBar.findViewById(R.id.gae);
        if (viewFindViewById.getVisibility() != 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$Companion", "resetHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/widget/FrameLayout;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$Companion", "resetHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/widget/FrameLayout;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) feedHeaderBar.findViewById(R.id.gag);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            textView.setText(R.string.jze);
            textView.setTextColor(holder.f20431e.getResources().getColor(R.color.f35393an));
            View viewFindViewById2 = feedHeaderBar.findViewById(R.id.gac);
            viewFindViewById2.setBackground(feedHeaderBar.getContext().getDrawable(R.drawable.abg));
            viewFindViewById2.setPadding(viewFindViewById2.getResources().getDimensionPixelOffset(R.dimen.f36464bn), viewFindViewById2.getPaddingTop(), viewFindViewById2.getResources().getDimensionPixelOffset(R.dimen.f36464bn), viewFindViewById2.getPaddingBottom());
        }
        View viewFindViewById3 = feedHeaderBar.findViewById(R.id.gac);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$Companion", "resetHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/widget/FrameLayout;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$Companion", "resetHeaderLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/widget/FrameLayout;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setOnClickListener(null);
        EllipsizedTextView ellipsizedTextView = (EllipsizedTextView) feedHeaderBar.findViewById(R.id.a8p);
        if (ellipsizedTextView != null) {
            ellipsizedTextView.setTextSize(0, ellipsizedTextView.a() ? feedHeaderBar.getContext().getResources().getDimension(R.dimen.f36600f9) : feedHeaderBar.getContext().getResources().getDimension(R.dimen.f36662gz));
        }
        boolean z16 = feedHeaderBar instanceof FinderAuthorAreaLayout;
        FinderAuthorAreaLayout finderAuthorAreaLayout = z16 ? (FinderAuthorAreaLayout) feedHeaderBar : null;
        if (finderAuthorAreaLayout != null) {
            finderAuthorAreaLayout.setShrinkText(false);
        }
        FinderAuthorAreaLayout finderAuthorAreaLayout2 = z16 ? (FinderAuthorAreaLayout) feedHeaderBar : null;
        if (finderAuthorAreaLayout2 != null) {
            finderAuthorAreaLayout2.setFeed((BaseFinderFeed) holder.f20435i);
        }
        ((TextView) feedHeaderBar.findViewById(R.id.gag)).setTextSize(0, feedHeaderBar.getContext().getResources().getDimension(R.dimen.f36600f9));
        View viewFindViewById4 = feedHeaderBar.findViewById(R.id.che);
        FadeOutLinearLayout fadeOutLinearLayout = viewFindViewById4 instanceof FadeOutLinearLayout ? (FadeOutLinearLayout) viewFindViewById4 : null;
        if (fadeOutLinearLayout != null) {
            int i16 = FadeOutLinearLayout.f123073n;
            fadeOutLinearLayout.b(0, j16, 0);
        }
    }
}
