package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class z6 implements com.tencent.mm.ui.tools.i4 {

    /* renamed from: a */
    public final /* synthetic */ FinderImagePreviewUI f122308a;

    public z6(FinderImagePreviewUI finderImagePreviewUI) {
        this.f122308a = finderImagePreviewUI;
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void a(float f16, float f17) {
        float f18 = 1;
        FinderImagePreviewUI finderImagePreviewUI = this.f122308a;
        if (finderImagePreviewUI.f120910t == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        float height = f18 - (f17 / r2.getHeight());
        if (height > 1.0f) {
            height = 1.0f;
        }
        String str = finderImagePreviewUI.f120908r;
        MMGestureGallery mMGestureGallery = finderImagePreviewUI.f120910t;
        if (mMGestureGallery == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        View selectedView = mMGestureGallery.getSelectedView();
        kotlin.jvm.internal.o.e(selectedView, "null cannot be cast to non-null type com.tencent.mm.ui.base.MultiTouchImageView");
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) selectedView;
        if (finderImagePreviewUI.f120910t == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        multiTouchImageView.setPivotX(r5.getWidth() / 2);
        if (finderImagePreviewUI.f120910t == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        multiTouchImageView.setPivotY(r5.getHeight() / 2);
        multiTouchImageView.setScaleX(height);
        multiTouchImageView.setScaleY(height);
        multiTouchImageView.setTranslationX(f16);
        multiTouchImageView.setTranslationY(f17);
        View view = finderImagePreviewUI.f120909s;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(height));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderImagePreviewUI$initDragGallery$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderImagePreviewUI$initDragGallery$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void b(float f16, float f17) {
    }
}
