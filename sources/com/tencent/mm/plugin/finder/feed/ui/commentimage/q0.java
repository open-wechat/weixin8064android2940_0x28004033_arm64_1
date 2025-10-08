package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes2.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageGalleryView f104129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104130e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(FinderCommentImageGalleryView finderCommentImageGalleryView, FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(0);
        this.f104129d = finderCommentImageGalleryView;
        this.f104130e = finderCommentImageFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        View selectedView = this.f104129d.getSelectedView();
        if (selectedView instanceof MultiTouchImageView) {
            ((MultiTouchImageView) selectedView).i();
        }
        d15.x.e(this.f104130e.getWindow(), 0);
        return oh5.f0.f319900a;
    }
}
