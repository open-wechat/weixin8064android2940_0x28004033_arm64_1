package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderAllPostFeedTimeLineUI f104167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderAllPostFeedTimeLineUI finderAllPostFeedTimeLineUI) {
        super(1);
        this.f104167d = finderAllPostFeedTimeLineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.getHasMore()) {
            FinderAllPostFeedTimeLineUI finderAllPostFeedTimeLineUI = this.f104167d;
            com.tencent.mm.plugin.finder.feed.g gVar = finderAllPostFeedTimeLineUI.f103345v;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = gVar.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.feed.g gVar2 = finderAllPostFeedTimeLineUI.f103345v;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = gVar2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderAllPostFeedTimeLineUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.g gVar3 = finderAllPostFeedTimeLineUI.f103345v;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = gVar3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.g gVar4 = finderAllPostFeedTimeLineUI.f103345v;
            if (gVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = gVar4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedTimeLineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedTimeLineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
