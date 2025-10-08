package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.eq;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class nh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRelatedTimelineUI f104568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh(FinderRelatedTimelineUI finderRelatedTimelineUI) {
        super(1);
        this.f104568d = finderRelatedTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderRelatedTimelineUI finderRelatedTimelineUI = this.f104568d;
        eq eqVar = finderRelatedTimelineUI.f103761w;
        if (eqVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = eqVar.l().getF200111x();
        if (f200111x != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRelatedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderRelatedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        eq eqVar2 = finderRelatedTimelineUI.f103761w;
        if (eqVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = eqVar2.l().getF200111x();
        if (f200111x2 != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        eq eqVar3 = finderRelatedTimelineUI.f103761w;
        if (eqVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x3 = eqVar3.l().getF200111x();
        if (f200111x3 != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderRelatedTimelineUI.getResources().getColor(R.color.FG_2));
        }
        eq eqVar4 = finderRelatedTimelineUI.f103761w;
        if (eqVar4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x4 = eqVar4.l().getF200111x();
        TextView textView3 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        eq eqVar5 = finderRelatedTimelineUI.f103761w;
        if (eqVar5 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x5 = eqVar5.l().getF200111x();
        View viewFindViewById = f200111x5 != null ? f200111x5.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRelatedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderRelatedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
