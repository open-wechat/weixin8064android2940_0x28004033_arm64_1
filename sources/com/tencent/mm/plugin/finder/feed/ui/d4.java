package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d4 implements com.tencent.mm.plugin.finder.search.p4 {

    /* renamed from: a */
    public final /* synthetic */ FinderGallerySearchUI f104172a;

    public d4(FinderGallerySearchUI finderGallerySearchUI) {
        this.f104172a = finderGallerySearchUI;
    }

    @Override // com.tencent.mm.plugin.finder.search.p4
    public void a(int i16) {
        FinderGallerySearchUI finderGallerySearchUI = this.f104172a;
        if (i16 != 0) {
            FTSSearchView fTSSearchView = finderGallerySearchUI.f103443s;
            if (fTSSearchView == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(fTSSearchView.getFtsEditText().getEditText().getText().toString())) {
                return;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderGallerySearchUI.B;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
        }
        View view = finderGallerySearchUI.E;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = finderGallerySearchUI.D;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderGallerySearchUI.B;
        if (refreshLoadMoreLayout2 != null) {
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }
}
