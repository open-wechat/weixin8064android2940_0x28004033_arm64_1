package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ji implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderSelfHistoryContentFragment f104457a;

    public ji(FinderSelfHistoryContentFragment finderSelfHistoryContentFragment) {
        this.f104457a = finderSelfHistoryContentFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderSelfHistoryContentFragment finderSelfHistoryContentFragment = this.f104457a;
        FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = finderSelfHistoryContentFragment.f103792w;
        if (playHistoryViewCallback == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = playHistoryViewCallback.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback2 = finderSelfHistoryContentFragment.f103792w;
            if (playHistoryViewCallback2 != null) {
                playHistoryViewCallback2.getRecyclerView().setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }
}
