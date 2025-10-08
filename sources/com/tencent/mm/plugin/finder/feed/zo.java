package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class zo extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f105462d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo(gp gpVar) {
        super(1);
        this.f105462d = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        tp tpVar = this.f105462d.f100977u;
        if (tpVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x = refreshLoadMoreLayout.getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.f47781el3);
            }
            View f200111x2 = refreshLoadMoreLayout.getF200111x();
            TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View f200111x3 = refreshLoadMoreLayout.getF200111x();
            View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
