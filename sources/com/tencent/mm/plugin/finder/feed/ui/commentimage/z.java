package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(0);
        this.f104159d = finderCommentImageFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        View childAt;
        RecyclerView recyclerView = this.f104159d.f104024r;
        if (recyclerView == null || (childAt = recyclerView.getChildAt(0)) == null) {
            return null;
        }
        return (FinderCommentImageGalleryView) childAt.findViewById(R.id.tam);
    }
}
