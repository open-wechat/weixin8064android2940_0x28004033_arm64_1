package com.tencent.mm.plugin.finder.feed.ui;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.jr;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class oj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileFeedLoader f104601d;

    /* renamed from: e */
    public final /* synthetic */ FinderSnsGridFeedUI f104602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(FinderProfileFeedLoader finderProfileFeedLoader, FinderSnsGridFeedUI finderSnsGridFeedUI) {
        super(1);
        this.f104601d = finderProfileFeedLoader;
        this.f104602e = finderSnsGridFeedUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View viewFindViewById;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!((FinderProfileFeedLoader.ProfileResponse) it).getHasMore() && this.f104601d.getDataListJustForAdapter().size() != 0) {
            FinderSnsGridFeedUI finderSnsGridFeedUI = this.f104602e;
            jr jrVar = finderSnsGridFeedUI.f103809r;
            if (jrVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = jrVar.f101166n.getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            jr jrVar2 = finderSnsGridFeedUI.f103809r;
            if (jrVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = jrVar2.f101166n.getF200111x();
            TextView textView = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            jr jrVar3 = finderSnsGridFeedUI.f103809r;
            if (jrVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = jrVar3.f101166n.getF200111x();
            if (f200111x3 != null && (viewFindViewById = f200111x3.findViewById(R.id.ilg)) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iArgb = Color.argb(13, 255, 255, 255);
                viewFindViewById.findViewById(R.id.bdv).setBackground(finderSnsGridFeedUI.getDrawable(R.drawable.yq));
                viewFindViewById.findViewById(R.id.i0a).setBackgroundColor(iArgb);
                viewFindViewById.findViewById(R.id.m3v).setBackgroundColor(iArgb);
            }
        }
        return oh5.f0.f319900a;
    }
}
