package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class wr extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ js f105157d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr(js jsVar) {
        super(1);
        this.f105157d = jsVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View f200111x;
        View f200111x2;
        View f200111x3;
        TextView textView;
        View f200111x4;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        js jsVar = this.f105157d;
        if (jsVar.f().getDataListJustForAdapter().size() > 4) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutC = jsVar.i().c();
            View viewFindViewById = null;
            View f200111x5 = refreshLoadMoreLayoutC != null ? refreshLoadMoreLayoutC.getF200111x() : null;
            if (f200111x5 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x5, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x5.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x5, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC2 = jsVar.i().c();
            if (refreshLoadMoreLayoutC2 != null && (f200111x4 = refreshLoadMoreLayoutC2.getF200111x()) != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.f47781el3);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = jsVar.i().c();
            if (refreshLoadMoreLayoutC3 != null && (f200111x3 = refreshLoadMoreLayoutC3.getF200111x()) != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView.setTextColor(jsVar.f101258d.getResources().getColor(R.color.FG_2));
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC4 = jsVar.i().c();
            TextView textView3 = (refreshLoadMoreLayoutC4 == null || (f200111x2 = refreshLoadMoreLayoutC4.getF200111x()) == null) ? null : (TextView) f200111x2.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC5 = jsVar.i().c();
            if (refreshLoadMoreLayoutC5 != null && (f200111x = refreshLoadMoreLayoutC5.getF200111x()) != null) {
                viewFindViewById = f200111x.findViewById(R.id.ilg);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
