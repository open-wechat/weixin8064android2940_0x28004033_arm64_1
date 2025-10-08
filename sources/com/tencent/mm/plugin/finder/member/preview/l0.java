package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f114331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var) {
        super(0);
        this.f114331d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView;
        FinderPreviewFeedListFragment finderPreviewFeedListFragment = this.f114331d.f114337e;
        boolean zCanScrollVertically = true;
        if (finderPreviewFeedListFragment != null && (view = finderPreviewFeedListFragment.f193371h) != null && (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) != null && (recyclerView = refreshLoadMoreLayout.getRecyclerView()) != null) {
            zCanScrollVertically = true ^ recyclerView.canScrollVertically(-1);
        }
        return Boolean.valueOf(zCanScrollVertically);
    }
}
