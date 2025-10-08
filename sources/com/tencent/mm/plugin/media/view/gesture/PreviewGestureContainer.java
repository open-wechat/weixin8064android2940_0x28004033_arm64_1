package com.tencent.mm.plugin.media.view.gesture;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import j53.b;
import j53.c;
import j53.d;
import j53.f;
import j53.g;
import j53.h;
import j53.i;
import j53.l;
import j55.k;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import p43.a;
import qn3.t;
import qn3.w;
import tw4.s;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00100\u001a\u00020/\u00a2\u0006\u0004\b1\u00102J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u001a\u0010\u000f\u001a\u00020\u00038\u0014X\u0094D\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00038\u0014X\u0094D\u00a2\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/media/view/gesture/PreviewGestureContainer;", "Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "Lj53/b;", "", "isLongVertical", "Loh5/f0;", "setLongVertical", "", "getCurrentScaleRatio", "getMinScaleRatio", "getMaxScaleRatio", "p1", "Z", "getContentIsChild", "()Z", "contentIsChild", "q1", "getOnlyNotifyCallbackWhenUserTouch", "onlyNotifyCallbackWhenUserTouch", "Lj53/d;", "r1", "Lj53/d;", "getGestureListener", "()Lj53/d;", "setGestureListener", "(Lj53/d;)V", "gestureListener", "Lj53/l;", "s1", "Lj53/l;", "getScaleConfig", "()Lj53/l;", "setScaleConfig", "(Lj53/l;)V", "scaleConfig", "Lj53/f;", "t1", "Lj53/f;", "getOnScaleChangedListener", "()Lj53/f;", "setOnScaleChangedListener", "(Lj53/f;)V", "onScaleChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PreviewGestureContainer extends CropLayout implements b {

    /* renamed from: x1, reason: collision with root package name */
    public static final /* synthetic */ int f139813x1 = 0;

    /* renamed from: p1, reason: collision with root package name and from kotlin metadata */
    public final boolean contentIsChild;

    /* renamed from: q1, reason: collision with root package name and from kotlin metadata */
    public final boolean onlyNotifyCallbackWhenUserTouch;

    /* renamed from: r1, reason: collision with root package name and from kotlin metadata */
    public d gestureListener;

    /* renamed from: s1, reason: collision with root package name and from kotlin metadata */
    public l scaleConfig;

    /* renamed from: t1, reason: collision with root package name and from kotlin metadata */
    public f onScaleChangedListener;

    /* renamed from: u1, reason: collision with root package name */
    public float f139819u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f139820v1;

    /* renamed from: w1, reason: collision with root package name */
    public final c f139821w1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewGestureContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public void F(Animator.AnimatorListener animatorListener) {
        Animator flingAnimator = getFlingAnimator();
        if (flingAnimator != null && flingAnimator.isRunning()) {
            Animator flingAnimator2 = getFlingAnimator();
            if (flingAnimator2 != null) {
                flingAnimator2.cancel();
            }
            super.F(animatorListener);
            return;
        }
        Animator edgeAnimation = getEdgeAnimation();
        if (edgeAnimation != null && edgeAnimation.isRunning()) {
            return;
        }
        super.F(animatorListener);
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public void J(float f16, float f17, float f18) {
        f fVar;
        ym3.b bVar;
        float currentScaleRatio = getCurrentScaleRatio();
        super.J(f16, f17, f18);
        float currentScaleRatio2 = getCurrentScaleRatio();
        if ((currentScaleRatio2 == currentScaleRatio) || (fVar = this.onScaleChangedListener) == null || (bVar = ((a25.f) fVar).f824a) == null) {
            return;
        }
        m2.j("MicroMsg.ImageOCRZoomHelper", "alvinluo gesture ScaleChanged, oldScale " + currentScaleRatio + ", newScale: " + currentScaleRatio2, null);
        double d16 = (double) currentScaleRatio2;
        w wVar = ((t) bVar).f338280a;
        if (d16 >= 1.1d) {
            wVar.b(2);
        } else {
            wVar.b(1);
        }
    }

    public boolean L() {
        float fHeight;
        float f16 = getContentRectF().top;
        if (getViewScale() >= 1.0d) {
            fHeight = (float) (((getContentRectF().top + getContentRectF().bottom) * 0.5d) - ((getContentRectF().height() / getViewScale()) * 0.5d));
        } else {
            RectF rectFN = N();
            if (rectFN == null) {
                return false;
            }
            fHeight = rectFN.top;
        }
        return getVisibilityRect().top < fHeight || Math.abs(getVisibilityRect().top - fHeight) <= this.f139819u1;
    }

    public final void M(View container, float f16, float f17, boolean z16) {
        o.g(container, "container");
        if (!z16 && o.b(container, getContentView())) {
            if (f16 == getViewWidthScale()) {
                if (f17 == getViewScale()) {
                    return;
                }
            }
        }
        setViewWidthScale(f16);
        setViewScale(f17);
        D();
        setMinScaleFactor(1.0f);
        l lVar = this.scaleConfig;
        if (lVar != null) {
            setMinScaleValue(lVar.f277340b);
            setMaxScaleValue(lVar.f277341c);
        }
        this.f139819u1 = 0.0f;
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setScaleX(1.0f);
            contentView.setScaleY(1.0f);
            contentView.setTranslationX(0.0f);
            contentView.setTranslationY(0.0f);
        }
        if (getChildCount() != 1 || !o.b(container, getChildAt(0))) {
            throw new RuntimeException("container must be the only child of PreviewGestureContainer");
        }
        E(container, container.getWidth(), container.getHeight(), new Matrix(), k.f277378e, g.f277328d);
    }

    public final RectF N() {
        PointF translationValues;
        KeyEvent.Callback contentView = getContentView();
        a aVar = contentView instanceof a ? (a) contentView : null;
        if (aVar == null || (translationValues = aVar.getTranslationValues()) == null) {
            return null;
        }
        float f16 = getContentViewScale()[0];
        Matrix matrix = new Matrix(getMainMatrix());
        matrix.postTranslate(translationValues.x * f16, translationValues.y * f16);
        RectF rectF = new RectF();
        rectF.set(getContentBaseRect());
        matrix.mapRect(rectF);
        rectF.bottom = rectF.top + (rectF.height() / getViewScale());
        return rectF;
    }

    public final boolean O(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        PointF translationValues;
        KeyEvent.Callback contentView = getContentView();
        a aVar = contentView instanceof a ? (a) contentView : null;
        if (aVar == null || (translationValues = aVar.getTranslationValues()) == null) {
            return false;
        }
        float f18 = getContentViewScale()[0] / 1;
        Matrix matrix = new Matrix(getMainMatrix());
        Matrix matrix2 = new Matrix(getMainMatrix());
        float f19 = translationValues.x * f18;
        float f26 = translationValues.y * f18;
        matrix.postTranslate(f19, f26);
        matrix2.postTranslate(f19, f26);
        float f27 = -f17;
        matrix.postTranslate(-f16, f27);
        RectF rectF = new RectF(getContentBaseRect());
        matrix.mapRect(rectF);
        RectF rectF2 = new RectF(getContentBaseRect());
        matrix2.mapRect(rectF2);
        float f28 = rectF.top;
        float fHeight = (rectF.height() / getViewScale()) + f28;
        Objects.toString(getVisibilityRect());
        rectF2.toString();
        rectF.toString();
        float f29 = f27 / f18;
        if (getVisibilityRect().top < f28 && f17 < 0.0f) {
            this.f139819u1 = Math.abs(getVisibilityRect().top - rectF2.top);
            f29 = 0.0f;
        }
        if (getVisibilityRect().bottom > fHeight && f17 > 0.0f) {
            f29 = 0.0f;
        }
        aVar.a(0.0f, f29);
        super.onScroll(motionEvent, motionEvent2, f16, 0.0f);
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public boolean getContentIsChild() {
        return this.contentIsChild;
    }

    @Override // j53.b
    public float getCurrentScaleRatio() {
        return getContentViewScale()[0];
    }

    public d getGestureListener() {
        return this.gestureListener;
    }

    public float getMaxScaleRatio() {
        return getMaxScaleValue();
    }

    @Override // j53.b
    public float getMinScaleRatio() {
        return getMinScaleValue();
    }

    public final f getOnScaleChangedListener() {
        return this.onScaleChangedListener;
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public boolean getOnlyNotifyCallbackWhenUserTouch() {
        return this.onlyNotifyCallbackWhenUserTouch;
    }

    public final l getScaleConfig() {
        return this.scaleConfig;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        o.g(e16, "e");
        float fB = s.b(e16, 0);
        float fC = s.c(e16, 0);
        setMaxScaleValue(5.0f);
        if (getContentViewScale()[0] > 1.0f) {
            CropLayout.I(this, null, null, 3, null);
            KeyEvent.Callback contentView = getContentView();
            a aVar = contentView instanceof a ? (a) contentView : null;
            if (aVar == null) {
                return true;
            }
            aVar.c(getCurrentScaleRatio());
            return true;
        }
        e0 e0Var = new e0();
        e0Var.f292774d = fB;
        e0 e0Var2 = new e0();
        e0Var2.f292774d = fC;
        if (getViewScale() >= 1.0d) {
            RectF rectF = new RectF();
            rectF.top = ((getContentRect().top + getContentRect().bottom) * 0.5f) - ((getContentRect().height() / getViewScale()) * 0.5f);
            rectF.bottom = ((getContentRect().top + getContentRect().bottom) * 0.5f) + ((getContentRect().height() / getViewScale()) * 0.5f);
            rectF.left = ((getContentRect().left + getContentRect().right) * 0.5f) - ((getContentRect().width() / getViewWidthScale()) * 0.5f);
            rectF.right = ((getContentRect().left + getContentRect().right) * 0.5f) + ((getContentRect().width() / getViewWidthScale()) * 0.5f);
            if (!rectF.isEmpty() && !rectF.contains(fB, fC)) {
                float f16 = rectF.top;
                if (fC < f16 || fC > rectF.bottom) {
                    e0Var2.f292774d = (f16 + rectF.bottom) / 2;
                } else {
                    float f17 = rectF.left;
                    if (fB < f17 || fB > rectF.right) {
                        e0Var.f292774d = (f17 + rectF.right) / 2;
                    }
                }
            }
        }
        Objects.toString(getContentRectF());
        if (!getContentRectF().isEmpty()) {
            B(2.0f, getContentViewScale()[0], e0Var.f292774d, e0Var2.f292774d, null);
            return true;
        }
        requestLayout();
        post(new i(this, 2.0f, e0Var, e0Var2, null));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d7  */
    @Override // com.tencent.mm.ui.widget.cropview.CropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFling(android.view.MotionEvent r10, android.view.MotionEvent r11, float r12, float r13) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    @Override // com.tencent.mm.ui.widget.cropview.CropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    public void setGestureListener(d dVar) {
        this.gestureListener = dVar;
    }

    public final void setLongVertical(boolean z16) {
        this.f139820v1 = z16;
    }

    public final void setOnScaleChangedListener(f fVar) {
        this.onScaleChangedListener = fVar;
    }

    public final void setScaleConfig(l lVar) {
        this.scaleConfig = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewGestureContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.contentIsChild = true;
        this.onlyNotifyCallbackWhenUserTouch = true;
        this.f139819u1 = 5.0f;
        this.f139821w1 = new h(this);
    }
}
