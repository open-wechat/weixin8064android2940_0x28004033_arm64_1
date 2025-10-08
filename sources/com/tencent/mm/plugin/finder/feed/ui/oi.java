package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.fr;
import com.tencent.mm.plugin.finder.feed.model.FinderSelfHistoryLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class oi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfHistoryLoader f104599d;

    /* renamed from: e */
    public final /* synthetic */ FinderSelfHistoryTimeLineUI f104600e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(FinderSelfHistoryLoader finderSelfHistoryLoader, FinderSelfHistoryTimeLineUI finderSelfHistoryTimeLineUI) {
        super(1);
        this.f104599d = finderSelfHistoryLoader;
        this.f104600e = finderSelfHistoryTimeLineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        com.tencent.mm.plugin.finder.feed.model.z7 it = (com.tencent.mm.plugin.finder.feed.model.z7) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!this.f104599d.f101774f) {
            FinderSelfHistoryTimeLineUI finderSelfHistoryTimeLineUI = this.f104600e;
            fr frVar = finderSelfHistoryTimeLineUI.f103795v;
            if (frVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = frVar.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            fr frVar2 = finderSelfHistoryTimeLineUI.f103795v;
            if (frVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = frVar2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderSelfHistoryTimeLineUI.getResources().getColor(R.color.FG_2));
            }
            fr frVar3 = finderSelfHistoryTimeLineUI.f103795v;
            if (frVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = frVar3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            fr frVar4 = finderSelfHistoryTimeLineUI.f103795v;
            if (frVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = frVar4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryTimeLineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryTimeLineUI$createFeedLoader$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
