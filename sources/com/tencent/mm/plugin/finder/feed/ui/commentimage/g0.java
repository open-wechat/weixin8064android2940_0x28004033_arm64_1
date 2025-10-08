package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.ui.tools.MMGestureGallery;

/* loaded from: classes2.dex */
public final /* synthetic */ class g0 extends kotlin.jvm.internal.m implements di5.l {
    public g0(Object obj) {
        super(1, obj, FinderCommentImageFlowUI.class, "runDragAnimation", "runDragAnimation(Lcom/tencent/mm/ui/tools/MMGestureGallery;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMGestureGallery p06 = (MMGestureGallery) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        FinderCommentImageFlowUI finderCommentImageFlowUI = (FinderCommentImageFlowUI) this.receiver;
        int i16 = FinderCommentImageFlowUI.R;
        if (finderCommentImageFlowUI.L) {
            p06.setGalleryScaleListener(new l0(p06, finderCommentImageFlowUI));
        }
        return oh5.f0.f319900a;
    }
}
