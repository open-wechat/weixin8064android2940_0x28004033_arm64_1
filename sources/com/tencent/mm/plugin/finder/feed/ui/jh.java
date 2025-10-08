package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderRecommendReasonLoader;
import com.tencent.mm.plugin.finder.feed.yp;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class jh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRecommendReasonLoader f104455d;

    /* renamed from: e */
    public final /* synthetic */ FinderRecommendReasonTimelineUI f104456e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(FinderRecommendReasonLoader finderRecommendReasonLoader, FinderRecommendReasonTimelineUI finderRecommendReasonTimelineUI) {
        super(1);
        this.f104455d = finderRecommendReasonLoader;
        this.f104456e = finderRecommendReasonTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        com.tencent.mm.plugin.finder.feed.model.l7 it = (com.tencent.mm.plugin.finder.feed.model.l7) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!this.f104455d.f101761f) {
            FinderRecommendReasonTimelineUI finderRecommendReasonTimelineUI = this.f104456e;
            yp ypVar = finderRecommendReasonTimelineUI.f103748v;
            if (ypVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = ypVar.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            yp ypVar2 = finderRecommendReasonTimelineUI.f103748v;
            if (ypVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = ypVar2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderRecommendReasonTimelineUI.getResources().getColor(R.color.FG_2));
            }
            yp ypVar3 = finderRecommendReasonTimelineUI.f103748v;
            if (ypVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = ypVar3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            yp ypVar4 = finderRecommendReasonTimelineUI.f103748v;
            if (ypVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = ypVar4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRecommendReasonTimelineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderRecommendReasonTimelineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
