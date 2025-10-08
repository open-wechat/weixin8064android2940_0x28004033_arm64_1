package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y1 implements p4 {

    /* renamed from: a */
    public final /* synthetic */ FinderFeedSearchUI f118543a;

    public y1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118543a = finderFeedSearchUI;
    }

    @Override // com.tencent.mm.plugin.finder.search.p4
    public void a(int i16) {
        FinderFeedSearchUI finderFeedSearchUI = this.f118543a;
        if (i16 != 0) {
            FTSSearchView fTSSearchView = finderFeedSearchUI.f118099q;
            if (fTSSearchView == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            if (x8.K0(fTSSearchView.getFtsEditText().getEditText().getText().toString())) {
                return;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderFeedSearchUI.K;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
        }
        View view = finderFeedSearchUI.N;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = finderFeedSearchUI.M;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderFeedSearchUI.K;
        if (refreshLoadMoreLayout2 != null) {
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }
}
