package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsStreamFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class z6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLbsStreamFeedUI f104954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(FinderLbsStreamFeedUI finderLbsStreamFeedUI) {
        super(1);
        this.f104954d = finderLbsStreamFeedUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderLbsStreamFeedUI finderLbsStreamFeedUI = this.f104954d;
        BaseFinderFeedLoader baseFinderFeedLoader = finderLbsStreamFeedUI.f103508s;
        if (baseFinderFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        if (((FinderLbsStreamFeedLoader) baseFinderFeedLoader).f101613f != 0) {
            com.tencent.mm.plugin.finder.feed.lc lcVar = finderLbsStreamFeedUI.f103507r;
            if (lcVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View view = lcVar.f101171s;
            TextView textView3 = view != null ? (TextView) view.findViewById(R.id.cu2) : null;
            if (textView3 != null) {
                Resources resources = finderLbsStreamFeedUI.getContext().getResources();
                BaseFinderFeedLoader baseFinderFeedLoader2 = finderLbsStreamFeedUI.f103508s;
                if (baseFinderFeedLoader2 == null) {
                    kotlin.jvm.internal.o.o("feedLoader");
                    throw null;
                }
                textView3.setText(resources.getString(R.string.cuu, Integer.valueOf(((FinderLbsStreamFeedLoader) baseFinderFeedLoader2).f101613f)));
            }
        }
        if (!((com.tencent.mm.plugin.finder.feed.model.j3) it).getHasMore()) {
            com.tencent.mm.plugin.finder.feed.lc lcVar2 = finderLbsStreamFeedUI.f103507r;
            if (lcVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = lcVar2.f101166n.getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.finder.feed.lc lcVar3 = finderLbsStreamFeedUI.f103507r;
            if (lcVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = lcVar3.f101166n.getF200111x();
            if (f200111x2 != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.feed.lc lcVar4 = finderLbsStreamFeedUI.f103507r;
            if (lcVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = lcVar4.f101166n.getF200111x();
            if (f200111x3 != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderLbsStreamFeedUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.lc lcVar5 = finderLbsStreamFeedUI.f103507r;
            if (lcVar5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = lcVar5.f101166n.getF200111x();
            TextView textView4 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.ili) : null;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.lc lcVar6 = finderLbsStreamFeedUI.f103507r;
            if (lcVar6 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x5 = lcVar6.f101166n.getF200111x();
            View viewFindViewById = f200111x5 != null ? f200111x5.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view2 = viewFindViewById;
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
