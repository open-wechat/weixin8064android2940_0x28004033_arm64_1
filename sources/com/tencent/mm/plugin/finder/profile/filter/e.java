package com.tencent.mm.plugin.finder.profile.filter;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCollectionFilterView f116438d;

    public e(FinderCollectionFilterView finderCollectionFilterView) {
        this.f116438d = finderCollectionFilterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCollectionFilterView finderCollectionFilterView = this.f116438d;
        FlowLayoutManager flowLayoutManager = finderCollectionFilterView.f116421f;
        if (flowLayoutManager == null) {
            kotlin.jvm.internal.o.o("layoutManager");
            throw null;
        }
        int i16 = flowLayoutManager.f100884p;
        b bVar = finderCollectionFilterView.f116419d;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        int iB = bVar.f116433b.b();
        m2.j("Finder.FinderCollectionFilterView", "refreshArrow: " + i16 + ", " + iB, null);
        TextView textView = finderCollectionFilterView.f116422g;
        if (textView != null) {
            textView.setVisibility(i16 >= iB ? 8 : 0);
        } else {
            kotlin.jvm.internal.o.o("moreArrow");
            throw null;
        }
    }
}
