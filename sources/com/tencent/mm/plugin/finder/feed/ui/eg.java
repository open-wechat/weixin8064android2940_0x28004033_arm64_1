package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class eg extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiTimelineLoader f104218d;

    /* renamed from: e */
    public final /* synthetic */ FinderPoiTimelineUI f104219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(FinderPoiTimelineLoader finderPoiTimelineLoader, FinderPoiTimelineUI finderPoiTimelineUI) {
        super(1);
        this.f104218d = finderPoiTimelineLoader;
        this.f104219e = finderPoiTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f104218d.getClass();
        FinderPoiTimelineUI finderPoiTimelineUI = this.f104219e;
        View view = finderPoiTimelineUI.f103717x;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPoiTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderPoiTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.finder.feed.en enVar = finderPoiTimelineUI.f103715v;
        if (enVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = enVar.l().getF200111x();
        if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        com.tencent.mm.plugin.finder.feed.en enVar2 = finderPoiTimelineUI.f103715v;
        if (enVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = enVar2.l().getF200111x();
        if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderPoiTimelineUI.getResources().getColor(R.color.FG_2));
        }
        com.tencent.mm.plugin.finder.feed.en enVar3 = finderPoiTimelineUI.f103715v;
        if (enVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x3 = enVar3.l().getF200111x();
        TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.feed.en enVar4 = finderPoiTimelineUI.f103715v;
        if (enVar4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x4 = enVar4.l().getF200111x();
        View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPoiTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderPoiTimelineUI$initOnCreate$1$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
