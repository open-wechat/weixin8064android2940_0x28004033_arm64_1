package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ki extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfHistoryContentFragment f104484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(FinderSelfHistoryContentFragment finderSelfHistoryContentFragment) {
        super(1);
        this.f104484d = finderSelfHistoryContentFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.feed.model.z7 it = (com.tencent.mm.plugin.finder.feed.model.z7) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderSelfHistoryContentFragment finderSelfHistoryContentFragment = this.f104484d;
        if (finderSelfHistoryContentFragment.isAdded()) {
            FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = finderSelfHistoryContentFragment.f103792w;
            if (playHistoryViewCallback == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = playHistoryViewCallback.f101166n.getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback2 = finderSelfHistoryContentFragment.f103792w;
            if (playHistoryViewCallback2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = playHistoryViewCallback2.f101166n.getF200111x();
            TextView textView = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback3 = finderSelfHistoryContentFragment.f103792w;
            if (playHistoryViewCallback3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = playHistoryViewCallback3.f101166n.getF200111x();
            View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderSelfHistoryLoader$SelfHistoryResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback4 = finderSelfHistoryContentFragment.f103792w;
            if (playHistoryViewCallback4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = playHistoryViewCallback4.f101166n.getF200111x();
            TextView textView2 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.q0e) : null;
            if (textView2 != null) {
                textView2.setText(finderSelfHistoryContentFragment.getResources().getString(R.string.man, String.valueOf(it.f102637a)));
            }
        }
        return oh5.f0.f319900a;
    }
}
