package com.tencent.mm.plugin.finder.profile.filter;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import java.util.ArrayList;
import s65.a1;

/* loaded from: classes2.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFilterView f116450d;

    public j(FinderTopicFilterView finderTopicFilterView) {
        this.f116450d = finderTopicFilterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        FinderTopicFilterView finderTopicFilterView = this.f116450d;
        h hVar = finderTopicFilterView.presenter;
        if (!((hVar == null || (arrayList2 = hVar.f116446e) == null || !(arrayList2.isEmpty() ^ true)) ? false : true)) {
            FlowLayoutManager flowLayoutManager = finderTopicFilterView.layoutManager;
            if (flowLayoutManager == null) {
                return;
            }
            flowLayoutManager.f116384q = false;
            return;
        }
        TextView textView = (TextView) finderTopicFilterView.findViewById(R.id.e4c);
        if (textView != null) {
            textView.setTextSize(1, is4.a.q(finderTopicFilterView.getContext()) * 14.0f);
            a1.h(textView, new k(finderTopicFilterView));
            FlowLayoutManager flowLayoutManager2 = finderTopicFilterView.layoutManager;
            if (flowLayoutManager2 != null) {
                h hVar2 = finderTopicFilterView.presenter;
                if (((hVar2 == null || (arrayList = hVar2.f116446e) == null) ? 0 : arrayList.size()) > flowLayoutManager2.o(0)) {
                    textView.setVisibility(0);
                }
            }
            textView.setOnClickListener(new l(finderTopicFilterView, textView));
        }
    }
}
