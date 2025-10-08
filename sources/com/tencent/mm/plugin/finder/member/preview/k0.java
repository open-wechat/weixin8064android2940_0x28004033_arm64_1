package com.tencent.mm.plugin.finder.member.preview;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class k0 implements bo2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f114329d;

    public k0(m0 m0Var) {
        this.f114329d = m0Var;
    }

    @Override // bo2.b
    public Rect O1(bo2.q drawer) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        FinderPreviewFeedListFragment finderPreviewFeedListFragment = this.f114329d.f114337e;
        if (finderPreviewFeedListFragment != null) {
            View view = finderPreviewFeedListFragment.f193371h;
            View viewFindViewById = view != null ? view.findViewById(R.id.f39970a25) : null;
            if (viewFindViewById != null) {
                viewFindViewById.getGlobalVisibleRect(rect);
            }
        }
        return rect;
    }
}
