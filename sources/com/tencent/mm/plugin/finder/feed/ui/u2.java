package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedRelatedTimelineUI f104771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI) {
        super(1);
        this.f104771d = finderFeedRelatedTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI = this.f104771d;
        View view = finderFeedRelatedTimelineUI.E;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.finder.feed.m9 m9Var = finderFeedRelatedTimelineUI.f103410w;
        if (m9Var == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x = m9Var.l().getF200111x();
        if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        com.tencent.mm.plugin.finder.feed.m9 m9Var2 = finderFeedRelatedTimelineUI.f103410w;
        if (m9Var2 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x2 = m9Var2.l().getF200111x();
        if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderFeedRelatedTimelineUI.getResources().getColor(R.color.FG_2));
        }
        com.tencent.mm.plugin.finder.feed.m9 m9Var3 = finderFeedRelatedTimelineUI.f103410w;
        if (m9Var3 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x3 = m9Var3.l().getF200111x();
        TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.feed.m9 m9Var4 = finderFeedRelatedTimelineUI.f103410w;
        if (m9Var4 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x4 = m9Var4.l().getF200111x();
        View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
