package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class d1 implements com.tencent.mm.ui.tools.i4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f94989a;

    public d1(h1 h1Var) {
        this.f94989a = h1Var;
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void a(float f16, float f17) {
        h1 h1Var = this.f94989a;
        MMGestureGallery mMGestureGallery = h1Var.f95476b;
        if (mMGestureGallery == null || h1Var.f95479e == null) {
            return;
        }
        float height = mMGestureGallery.getHeight() != 0 ? 1.0f - (f17 / h1Var.f95476b.getHeight()) : 1.0f;
        float f18 = height <= 1.0f ? height : 1.0f;
        MultiTouchImageView multiTouchImageViewW = h1Var.f95479e.W();
        if (multiTouchImageViewW != null) {
            multiTouchImageViewW.setPivotX(h1Var.f95476b.getWidth() / 2);
            multiTouchImageViewW.setPivotY(h1Var.f95476b.getHeight() / 2);
            multiTouchImageViewW.setScaleX(f18);
            multiTouchImageViewW.setScaleY(f18);
            multiTouchImageViewW.setTranslationX(f16);
            multiTouchImageViewW.setTranslationY(f17);
            View view = h1Var.f95477c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f18));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavDragLogic$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavDragLogic$1", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void b(float f16, float f17) {
    }
}
