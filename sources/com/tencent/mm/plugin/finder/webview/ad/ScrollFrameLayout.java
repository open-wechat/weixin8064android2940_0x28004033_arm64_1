package com.tencent.mm.plugin.finder.webview.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import ep2.m;
import ep2.q;
import ep2.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010F\u001a\u0004\u0018\u00010E\u00a2\u0006\u0004\bG\u0010HB#\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010F\u001a\u0004\u0018\u00010E\u0012\u0006\u0010J\u001a\u00020I\u00a2\u0006\u0004\bG\u0010KR\"\u0010\t\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0019\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\"\u0010\u001d\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\"\u0010!\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\"\u00101\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\bR\"\u00105\u001a\u0002028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010;\u001a\u0002022\u0006\u00109\u001a\u0002028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R*\u0010>\u001a\u0002022\u0006\u00109\u001a\u0002028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u00104\u001a\u0004\b>\u00106\"\u0004\b?\u00108R\"\u0010A\u001a\u0002028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u00104\u001a\u0004\bA\u00106\"\u0004\bB\u00108\u00a8\u0006L"}, d2 = {"Lcom/tencent/mm/plugin/finder/webview/ad/ScrollFrameLayout;", "Lcom/tencent/mm/ui/widget/RoundedCornerFrameLayout;", "", "g", "F", "getMPointerTranslateY", "()F", "setMPointerTranslateY", "(F)V", "mPointerTranslateY", "Landroid/view/VelocityTracker;", "h", "Landroid/view/VelocityTracker;", "getMVelocityTracker", "()Landroid/view/VelocityTracker;", "setMVelocityTracker", "(Landroid/view/VelocityTracker;)V", "mVelocityTracker", "i", "getMInterceptX", "setMInterceptX", "mInterceptX", "m", "getMInterceptY", "setMInterceptY", "mInterceptY", "n", "getMDownX", "setMDownX", "mDownX", "o", "getMDownY", "setMDownY", "mDownY", "Lep2/m;", "p", "Lep2/m;", "getDialog", "()Lep2/m;", "setDialog", "(Lep2/m;)V", "dialog", "q", "getScrollDownLimit", "setScrollDownLimit", "scrollDownLimit", "r", "getScrollUpLimit", "setScrollUpLimit", "scrollUpLimit", "", "s", "Z", "isAnimating", "()Z", "setAnimating", "(Z)V", "value", "t", "isAllowVerticalIntercept", "setAllowVerticalIntercept", "u", "isAllowHorizontalIntercept", "setAllowHorizontalIntercept", BaseSwitches.V, "isForceHandleEvent", "setForceHandleEvent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class ScrollFrameLayout extends RoundedCornerFrameLayout {

    /* renamed from: w */
    public static float f128630w;

    /* renamed from: x */
    public static float f128631x;

    /* renamed from: g, reason: from kotlin metadata */
    public float mPointerTranslateY;

    /* renamed from: h, reason: from kotlin metadata */
    public VelocityTracker mVelocityTracker;

    /* renamed from: i, reason: from kotlin metadata */
    public float mInterceptX;

    /* renamed from: m, reason: from kotlin metadata */
    public float mInterceptY;

    /* renamed from: n, reason: from kotlin metadata */
    public float mDownX;

    /* renamed from: o, reason: from kotlin metadata */
    public float mDownY;

    /* renamed from: p, reason: from kotlin metadata */
    public m dialog;

    /* renamed from: q, reason: from kotlin metadata */
    public float scrollDownLimit;

    /* renamed from: r, reason: from kotlin metadata */
    public float scrollUpLimit;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isAnimating;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isAllowVerticalIntercept;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isAllowHorizontalIntercept;

    /* renamed from: v */
    public boolean isForceHandleEvent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static /* synthetic */ void d(ScrollFrameLayout scrollFrameLayout, float f16, boolean z16, int i16, Runnable runnable, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animatePosition");
        }
        if ((i17 & 1) != 0) {
            f16 = 0.0f;
        }
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        if ((i17 & 4) != 0) {
            i16 = 200;
        }
        if ((i17 & 8) != 0) {
            runnable = null;
        }
        scrollFrameLayout.c(f16, z16, i16, runnable);
    }

    public void c(float f16, boolean z16, int i16, Runnable runnable) {
        if ((this.mPointerTranslateY == 0.0f) && z16) {
            return;
        }
        m2.j("Finder.WebViewFrameLayout", "animatePosition  toTranslationY:" + f16 + " isIntercept:" + z16, null);
        animate().cancel();
        animate().translationY(f16).setDuration((long) i16).setInterpolator(new DecelerateInterpolator()).setListener(new q(this, runnable)).setUpdateListener(new r(this)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        return super.dispatchTouchEvent(ev5);
    }

    public void e() {
    }

    public void f() {
    }

    public void g(float f16) {
    }

    public final m getDialog() {
        return this.dialog;
    }

    public final float getMDownX() {
        return this.mDownX;
    }

    public final float getMDownY() {
        return this.mDownY;
    }

    public final float getMInterceptX() {
        return this.mInterceptX;
    }

    public final float getMInterceptY() {
        return this.mInterceptY;
    }

    public final float getMPointerTranslateY() {
        return this.mPointerTranslateY;
    }

    public final VelocityTracker getMVelocityTracker() {
        return this.mVelocityTracker;
    }

    public final float getScrollDownLimit() {
        return this.scrollDownLimit;
    }

    public final float getScrollUpLimit() {
        return this.scrollUpLimit;
    }

    public void h() {
        this.mInterceptX = 0.0f;
        this.mInterceptY = 0.0f;
        this.mDownX = 0.0f;
        this.mDownY = 0.0f;
        setAllowVerticalIntercept(false);
        setAllowHorizontalIntercept(false);
        this.mPointerTranslateY = 0.0f;
    }

    public boolean i(float f16, float f17, int i16, int i17) {
        return f17 >= 10.0f && Math.abs(f17) >= 10.0f && Math.abs(i17) > Math.abs(i16) && Math.abs(f17) > Math.abs(f16) && f17 >= 0.0f;
    }

    public void j() {
        d(this, 0.0f, false, 0, null, 15, null);
        h();
    }

    public void k() {
        d(this, 0.0f, false, 0, null, 15, null);
        h();
    }

    public abstract void l(float f16);

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d8  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x006f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAllowHorizontalIntercept(boolean z16) {
        m2.j("Finder.WebViewFrameLayout", "isAllowHorizontalIntercept :" + z16, null);
        this.isAllowHorizontalIntercept = z16;
    }

    public final void setAllowVerticalIntercept(boolean z16) {
        m2.j("Finder.WebViewFrameLayout", "isAllowVerticalIntercept :" + z16, null);
        this.isAllowVerticalIntercept = z16;
    }

    public final void setAnimating(boolean z16) {
        this.isAnimating = z16;
    }

    public final void setDialog(m mVar) {
        this.dialog = mVar;
    }

    public final void setForceHandleEvent(boolean z16) {
        this.isForceHandleEvent = z16;
    }

    public final void setMDownX(float f16) {
        this.mDownX = f16;
    }

    public final void setMDownY(float f16) {
        this.mDownY = f16;
    }

    public final void setMInterceptX(float f16) {
        this.mInterceptX = f16;
    }

    public final void setMInterceptY(float f16) {
        this.mInterceptY = f16;
    }

    public final void setMPointerTranslateY(float f16) {
        this.mPointerTranslateY = f16;
    }

    public final void setMVelocityTracker(VelocityTracker velocityTracker) {
        this.mVelocityTracker = velocityTracker;
    }

    public final void setScrollDownLimit(float f16) {
        this.scrollDownLimit = f16;
    }

    public final void setScrollUpLimit(float f16) {
        this.scrollUpLimit = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.scrollDownLimit = context.getResources().getDimension(R.dimen.bo);
    }
}
