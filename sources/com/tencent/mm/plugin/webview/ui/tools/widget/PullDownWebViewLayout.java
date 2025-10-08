package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/widget/PullDownWebViewLayout;", "Landroid/widget/RelativeLayout;", "", "s", "Z", "isSupportHorizontalDrag", "()Z", "setSupportHorizontalDrag", "(Z)V", "t", "isJustPassTouch", "setJustPassTouch", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "webview-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class PullDownWebViewLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public float f176900d;

    /* renamed from: e, reason: collision with root package name */
    public float f176901e;

    /* renamed from: f, reason: collision with root package name */
    public float f176902f;

    /* renamed from: g, reason: collision with root package name */
    public float f176903g;

    /* renamed from: h, reason: collision with root package name */
    public float f176904h;

    /* renamed from: i, reason: collision with root package name */
    public float f176905i;

    /* renamed from: m, reason: collision with root package name */
    public VelocityTracker f176906m;

    /* renamed from: n, reason: collision with root package name */
    public View f176907n;

    /* renamed from: o, reason: collision with root package name */
    public MMWebView f176908o;

    /* renamed from: p, reason: collision with root package name */
    public r05.j f176909p;

    /* renamed from: q, reason: collision with root package name */
    public int f176910q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f176911r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean isSupportHorizontalDrag;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean isJustPassTouch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullDownWebViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (zOnInterceptTouchEvent) {
            return zOnInterceptTouchEvent;
        }
        if (!this.f176911r || motionEvent == null) {
            return false;
        }
        if (this.f176906m == null) {
            this.f176906m = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f176906m;
        kotlin.jvm.internal.o.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.f176906m;
        kotlin.jvm.internal.o.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = this.f176906m;
        kotlin.jvm.internal.o.d(velocityTracker3);
        int xVelocity = (int) velocityTracker3.getXVelocity();
        VelocityTracker velocityTracker4 = this.f176906m;
        kotlin.jvm.internal.o.d(velocityTracker4);
        int yVelocity = (int) velocityTracker4.getYVelocity();
        this.isJustPassTouch = false;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f176904h = motionEvent.getRawX();
            this.f176905i = motionEvent.getRawY();
            this.f176901e = motionEvent.getRawY();
            this.f176900d = motionEvent.getRawX();
            return false;
        }
        if (action == 1 || action != 2) {
            return false;
        }
        float rawX = motionEvent.getRawX() - this.f176904h;
        float rawY = motionEvent.getRawY() - this.f176905i;
        if (this.isSupportHorizontalDrag) {
            MMWebView mMWebView = this.f176908o;
            if (mMWebView == null) {
                kotlin.jvm.internal.o.o("webView");
                throw null;
            }
            if (mMWebView.y() && rawY > 0.0f) {
                this.isJustPassTouch = true;
            } else if (Math.abs(rawX) < 5.0f || Math.abs(rawY) > 250.0f || Math.abs(xVelocity) <= Math.abs(yVelocity) || Math.abs(xVelocity) <= 0 || Math.abs(rawX) <= Math.abs(rawY)) {
                return false;
            }
        } else {
            if (Math.abs(rawY) < 5.0f || Math.abs(rawX) > 250.0f || Math.abs(yVelocity) <= Math.abs(xVelocity) || Math.abs(yVelocity) <= 0 || Math.abs(rawY) <= Math.abs(rawX)) {
                return false;
            }
            MMWebView mMWebView2 = this.f176908o;
            if (mMWebView2 == null) {
                kotlin.jvm.internal.o.o("webView");
                throw null;
            }
            if (!mMWebView2.y() || rawY < 0.0f) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f16;
        if (motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (!this.f176911r || this.isJustPassTouch) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                r05.j jVar = this.f176909p;
                if (jVar == null) {
                    kotlin.jvm.internal.o.o("dragHelper");
                    throw null;
                }
                View view = this.f176907n;
                if (view == null) {
                    kotlin.jvm.internal.o.o("toDragView");
                    throw null;
                }
                jVar.b(view, this.f176910q);
                this.f176901e = 0.0f;
                this.f176900d = 0.0f;
            } else if (action == 2) {
                this.f176902f = motionEvent.getRawY();
                float rawX = motionEvent.getRawX();
                this.f176903g = rawX;
                float f17 = this.f176902f - this.f176901e;
                float f18 = rawX - this.f176900d;
                if (this.isSupportHorizontalDrag) {
                    r05.j jVar2 = this.f176909p;
                    if (jVar2 == null) {
                        kotlin.jvm.internal.o.o("dragHelper");
                        throw null;
                    }
                    float f19 = jVar2.f341359g;
                    float f26 = f18 + f19;
                    f16 = f26 >= 0.0f ? f26 : 0.0f;
                    if (jVar2 == null) {
                        kotlin.jvm.internal.o.o("dragHelper");
                        throw null;
                    }
                    if (!(f16 == f19)) {
                        if (jVar2 == null) {
                            kotlin.jvm.internal.o.o("dragHelper");
                            throw null;
                        }
                        jVar2.f341359g = f16;
                        View view2 = this.f176907n;
                        if (view2 == null) {
                            kotlin.jvm.internal.o.o("toDragView");
                            throw null;
                        }
                        view2.setTranslationX(f16);
                    }
                } else {
                    r05.j jVar3 = this.f176909p;
                    if (jVar3 == null) {
                        kotlin.jvm.internal.o.o("dragHelper");
                        throw null;
                    }
                    float f27 = jVar3.f341358f;
                    float f28 = f17 + f27;
                    f16 = f28 >= 0.0f ? f28 : 0.0f;
                    if (jVar3 == null) {
                        kotlin.jvm.internal.o.o("dragHelper");
                        throw null;
                    }
                    if (!(f16 == f27)) {
                        if (jVar3 == null) {
                            kotlin.jvm.internal.o.o("dragHelper");
                            throw null;
                        }
                        jVar3.f341358f = f16;
                        View view3 = this.f176907n;
                        if (view3 == null) {
                            kotlin.jvm.internal.o.o("toDragView");
                            throw null;
                        }
                        view3.setTranslationY(f16);
                    }
                }
                this.f176901e = this.f176902f;
                this.f176900d = this.f176903g;
            }
        } else {
            this.f176901e = motionEvent.getRawY();
            this.f176900d = motionEvent.getRawX();
        }
        return true;
    }

    public final void setJustPassTouch(boolean z16) {
        this.isJustPassTouch = z16;
    }

    public final void setSupportHorizontalDrag(boolean z16) {
        this.isSupportHorizontalDrag = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullDownWebViewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
