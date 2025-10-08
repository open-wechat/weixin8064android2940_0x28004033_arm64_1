package com.tencent.mm.ui.widget.cropview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001b\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/ui/widget/cropview/DragExitCropLayout;", "Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "", "p1", "Z", "isEnableDragExit", "()Z", "setEnableDragExit", "(Z)V", "Landroid/view/View;", "s1", "Landroid/view/View;", "getBgView", "()Landroid/view/View;", "setBgView", "(Landroid/view/View;)V", "bgView", "", "t1", "F", "getDoubleTapScale", "()F", "doubleTapScale", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class DragExitCropLayout extends CropLayout {

    /* renamed from: p1, reason: from kotlin metadata */
    public boolean isEnableDragExit;

    /* renamed from: q1 */
    public boolean f198271q1;

    /* renamed from: r1 */
    public float f198272r1;

    /* renamed from: s1, reason: from kotlin metadata */
    public View bgView;

    /* renamed from: t1, reason: from kotlin metadata */
    public final float doubleTapScale;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragExitCropLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f198272r1 = 1.0f;
        this.doubleTapScale = 2.0f;
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout, com.tencent.mm.ui.widget.cropview.BaseCropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout
    public void c(MotionEvent e16) {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        o.g(e16, "e1");
        super.c(e16);
        if (this.f198271q1 && (view = this.bgView) != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(200L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
            viewPropertyAnimatorAlpha.start();
        }
        this.f198271q1 = false;
    }

    public final View getBgView() {
        return this.bgView;
    }

    public final float getDoubleTapScale() {
        return this.doubleTapScale;
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        boolean z16;
        o.g(e26, "e2");
        if (this.isEnableDragExit && !this.isFirstCancelOrUp && !v()) {
            if ((motionEvent != null && motionEvent.getPointerCount() == 1) && e26.getPointerCount() == 1 && ((z16 = this.f198271q1) || f17 < 0.0f)) {
                if (!z16) {
                    this.f198272r1 = getContentViewScale()[0];
                }
                this.f198271q1 = true;
                float fExactCenterY = (getContentRect().exactCenterY() - getVisibilityRect().centerY()) / (getVisibilityRect().height() / 2);
                z((this.f198272r1 * (1.0f - (0.6f * fExactCenterY))) / getContentViewScale()[0], getContentRect().exactCenterX(), getContentRect().exactCenterY());
                View view = this.bgView;
                if (view != null) {
                    float f18 = 1.0f - fExactCenterY;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Float.valueOf(f18));
                    Collections.reverse(arrayList);
                    a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/cropview/DragExitCropLayout", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    a.f(view, "com/tencent/mm/ui/widget/cropview/DragExitCropLayout", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        super.onScroll(motionEvent, e26, f16, f17);
        return true;
    }

    public final void setBgView(View view) {
        this.bgView = view;
    }

    public final void setEnableDragExit(boolean z16) {
        this.isEnableDragExit = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragExitCropLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198272r1 = 1.0f;
        this.doubleTapScale = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragExitCropLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198272r1 = 1.0f;
        this.doubleTapScale = 2.0f;
    }
}
