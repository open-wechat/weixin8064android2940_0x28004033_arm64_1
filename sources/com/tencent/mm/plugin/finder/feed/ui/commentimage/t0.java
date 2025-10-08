package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes2.dex */
public final class t0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104141d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView.LayoutManager f104142e;

    /* renamed from: f */
    public final /* synthetic */ int f104143f;

    public t0(FinderCommentImageFlowUI finderCommentImageFlowUI, RecyclerView.LayoutManager layoutManager, int i16) {
        this.f104141d = finderCommentImageFlowUI;
        this.f104142e = layoutManager;
        this.f104143f = i16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104141d;
        RecyclerView recyclerView = finderCommentImageFlowUI.f104024r;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        View viewFindViewByPosition = this.f104142e.findViewByPosition(this.f104143f);
        if (viewFindViewByPosition != null) {
            Bundle bundle = finderCommentImageFlowUI.F;
            if (!finderCommentImageFlowUI.E) {
                finderCommentImageFlowUI.E = true;
                Rect rect = finderCommentImageFlowUI.f104022J;
                if (rect == null) {
                    m2.e("FinderCommentImageFlowUI", "currentCommentImageRect is null", null);
                    finderCommentImageFlowUI.finish();
                } else {
                    int i16 = rect.left;
                    int i17 = rect.top;
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    n3 n3Var = finderCommentImageFlowUI.C;
                    n3Var.e(i16, i17, iWidth, iHeight);
                    if (bundle == null) {
                        View viewFindViewById = viewFindViewByPosition.findViewById(R.id.tam);
                        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                        MMGestureGallery mMGestureGallery = (MMGestureGallery) viewFindViewById;
                        View viewFindViewById2 = viewFindViewByPosition.findViewById(R.id.sl7);
                        n3Var.c(mMGestureGallery, finderCommentImageFlowUI.f104029w, new m0(finderCommentImageFlowUI));
                        if (finderCommentImageFlowUI.L) {
                            mMGestureGallery.setGalleryScaleListener(new l0(mMGestureGallery, finderCommentImageFlowUI));
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.addUpdateListener(new n0(viewFindViewById2, finderCommentImageFlowUI));
                        valueAnimatorOfFloat.addListener(new o0(viewFindViewById2, finderCommentImageFlowUI));
                        valueAnimatorOfFloat.start();
                    }
                }
            }
        }
        return true;
    }
}
