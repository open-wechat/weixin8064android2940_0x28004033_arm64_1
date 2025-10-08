package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.tools.i4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l0 implements i4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f104102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104103b;

    public l0(MMGestureGallery mMGestureGallery, FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104102a = mMGestureGallery;
        this.f104103b = finderCommentImageFlowUI;
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void a(float f16, float f17) {
        MMGestureGallery mMGestureGallery = this.f104102a;
        if (mMGestureGallery.getHeight() <= 0) {
            return;
        }
        float height = 1 - (f17 / mMGestureGallery.getHeight());
        if (height > 1.0f) {
            height = 1.0f;
        }
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104103b;
        finderCommentImageFlowUI.G = height;
        View selectedView = mMGestureGallery.getSelectedView();
        if (selectedView != null) {
            selectedView.setPivotX(mMGestureGallery.getWidth() / 2.0f);
            selectedView.setPivotY(mMGestureGallery.getHeight() / 2.0f);
            selectedView.setScaleX(height);
            selectedView.setScaleY(height);
            selectedView.setTranslationX(f16);
            selectedView.setTranslationY(f17);
            View view = finderCommentImageFlowUI.f104029w;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(height));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$runDragAnimation$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$runDragAnimation$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void b(float f16, float f17) {
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104103b;
        finderCommentImageFlowUI.H = (int) f16;
        finderCommentImageFlowUI.I = (int) f17;
    }
}
