package com.tencent.mm.ui.widget.cropview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;
import j55.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pt2.y0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB#\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\b\u001d\u0010!R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/ui/widget/cropview/BaseCropLayout;", "Lcom/tencent/mm/ui/widget/cropview/TouchEventLayout;", "", "n", "Z", "isHasBorder", "()Z", "setHasBorder", "(Z)V", "Landroid/view/View;", "o", "Landroid/view/View;", "getBorderView", "()Landroid/view/View;", "setBorderView", "(Landroid/view/View;)V", "borderView", "Lj55/a;", "p", "Lj55/a;", "getOnBorderVisibilityCallback", "()Lj55/a;", "setOnBorderVisibilityCallback", "(Lj55/a;)V", "onBorderVisibilityCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public abstract class BaseCropLayout extends TouchEventLayout {

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isHasBorder;

    /* renamed from: o, reason: from kotlin metadata */
    public View borderView;

    /* renamed from: p, reason: from kotlin metadata */
    public a onBorderVisibilityCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCropLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.isHasBorder = true;
        setOnTouchListener(this);
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout
    public void c(MotionEvent e16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        o.g(e16, "e1");
        boolean z16 = this.isHasBorder;
        if (z16 && z16) {
            a aVar = this.onBorderVisibilityCallback;
            if (aVar != null) {
                WxCropOperationLayout.d(((y0) aVar).f330715a.getOperationLayout(), 0, 0L, 2, null);
            }
            View view = this.borderView;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/cropview/BaseCropLayout", "dismissBorder", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/ui/widget/cropview/BaseCropLayout", "dismissBorder", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            View view2 = this.borderView;
            if (view2 == null || (viewPropertyAnimatorAnimate = view2.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (startDelay = duration.setStartDelay(1000L)) == null) {
                return;
            }
            startDelay.start();
        }
    }

    public final View getBorderView() {
        return this.borderView;
    }

    public final a getOnBorderVisibilityCallback() {
        return this.onBorderVisibilityCallback;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        o.g(e16, "e");
        boolean z16 = this.isHasBorder;
        if (!z16 || !z16) {
            return true;
        }
        a aVar = this.onBorderVisibilityCallback;
        if (aVar != null) {
            ((y0) aVar).f330715a.getOperationLayout().c(255, 0L);
        }
        View view = this.borderView;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (startDelay = duration.setStartDelay(0L)) == null) {
            return true;
        }
        startDelay.start();
        return true;
    }

    public final void setBorderView(View view) {
        this.borderView = view;
    }

    public final void setHasBorder(boolean z16) {
        this.isHasBorder = z16;
    }

    public final void setOnBorderVisibilityCallback(a aVar) {
        this.onBorderVisibilityCallback = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCropLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.isHasBorder = true;
        setOnTouchListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCropLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.isHasBorder = true;
        setOnTouchListener(this);
    }
}
