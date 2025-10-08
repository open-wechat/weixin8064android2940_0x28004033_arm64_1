package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMixAllFeedLoader f104421d;

    /* renamed from: e */
    public final /* synthetic */ FinderAllTimelineUI f104422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(FinderMixAllFeedLoader finderMixAllFeedLoader, FinderAllTimelineUI finderAllTimelineUI) {
        super(0);
        this.f104421d = finderMixAllFeedLoader;
        this.f104422e = finderAllTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        TextView textView2;
        if (!this.f104421d.f101668g) {
            FinderAllTimelineUI finderAllTimelineUI = this.f104422e;
            com.tencent.mm.plugin.finder.feed.m mVar = finderAllTimelineUI.f103358v;
            if (mVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = mVar.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.feed.m mVar2 = finderAllTimelineUI.f103358v;
            if (mVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = mVar2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderAllTimelineUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.m mVar3 = finderAllTimelineUI.f103358v;
            if (mVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = mVar3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.m mVar4 = finderAllTimelineUI.f103358v;
            if (mVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = mVar4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAllTimelineUI$createFeedLoader$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderAllTimelineUI$createFeedLoader$1$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
