package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.k;
import tw4.l;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u001d\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/ui/base/DragDownContainer;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", "d", "Landroid/view/View;", "getGalleryBg", "()Landroid/view/View;", "setGalleryBg", "(Landroid/view/View;)V", "galleryBg", "Ltw4/k;", "scaleListener", "Ltw4/k;", "getScaleListener", "()Ltw4/k;", "setScaleListener", "(Ltw4/k;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class DragDownContainer extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public View galleryBg;

    /* renamed from: e, reason: collision with root package name */
    public float f185634e;

    /* renamed from: f, reason: collision with root package name */
    public float f185635f;

    /* renamed from: g, reason: collision with root package name */
    public VelocityTracker f185636g;

    /* renamed from: h, reason: collision with root package name */
    public float f185637h;

    /* renamed from: i, reason: collision with root package name */
    public VelocityTracker f185638i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f185639m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f185640n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragDownContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setOnTouchListener(new l(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(float r7, float r8) {
        /*
            r6 = this;
            r0 = 1
            float r1 = (float) r0
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r2 = r8 / r2
            float r1 = r1 - r2
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L11
            r1 = r2
        L11:
            r2 = 0
            android.view.View r3 = r6.getChildAt(r2)
            if (r3 == 0) goto L5b
            r4 = 0
            int r5 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r5 != 0) goto L1f
            r5 = r0
            goto L20
        L1f:
            r5 = r2
        L20:
            if (r5 == 0) goto L2b
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L27
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2b
            goto L3b
        L2b:
            float r0 = java.lang.Math.abs(r7)
            r2 = 1092616192(0x41200000, float:10.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L3b
            float r0 = java.lang.Math.abs(r8)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
        L3b:
            int r0 = r6.getWidth()
            int r0 = r0 / 2
            float r0 = (float) r0
            r3.setPivotX(r0)
            int r0 = r6.getHeight()
            int r0 = r0 / 2
            float r0 = (float) r0
            r3.setPivotY(r0)
            r3.setScaleX(r1)
            r3.setScaleY(r1)
            r3.setTranslationX(r7)
            r3.setTranslationY(r8)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.DragDownContainer.a(float, float):void");
    }

    public final View getGalleryBg() {
        return this.galleryBg;
    }

    public final k getScaleListener() {
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        boolean z16 = true;
        if (super.onInterceptTouchEvent(ev5)) {
            return true;
        }
        VelocityTracker velocityTrackerObtain = this.f185636g;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.f185636g = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(ev5);
        velocityTrackerObtain.computeCurrentVelocity(1000);
        int xVelocity = (int) velocityTrackerObtain.getXVelocity();
        int yVelocity = (int) velocityTrackerObtain.getYVelocity();
        int action = ev5.getAction() & 255;
        boolean z17 = false;
        if (action == 0) {
            this.f185637h = ev5.getRawX();
            ev5.getRawY();
        } else if (action != 1 && action == 2) {
            float rawX = ev5.getRawX() - this.f185637h;
            ev5.getRawY();
            if (Math.abs(rawX) > 250.0f || Math.abs(yVelocity) <= Math.abs(xVelocity) || Math.abs(yVelocity) <= 0) {
                z16 = false;
            } else {
                m2.j("DragDownContainer", "onInterceptTouchEvent action: %d", Integer.valueOf(ev5.getAction()));
            }
            z17 = z16;
        }
        if (z17) {
            this.f185634e = ev5.getRawX();
            this.f185635f = ev5.getRawY();
        }
        return z17;
    }

    public final void setGalleryBg(View view) {
        this.galleryBg = view;
    }

    public final void setScaleListener(k kVar) {
    }
}
