package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedRelatedTimelineUI f104806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI) {
        super(1);
        this.f104806d = finderFeedRelatedTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI = this.f104806d;
        View view = finderFeedRelatedTimelineUI.E;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$4", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$4", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (it instanceof com.tencent.mm.plugin.finder.feed.model.n1) {
            String str = ((com.tencent.mm.plugin.finder.feed.model.n1) it).f102330a;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                finderFeedRelatedTimelineUI.B = str;
                finderFeedRelatedTimelineUI.setMMTitle(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
