package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.ui.lk;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0016\u0010\b\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/GameRoundContainerView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDismissListener", "", "delegate", "setCanCragDelegate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GameRoundContainerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f131067d;

    /* renamed from: e, reason: collision with root package name */
    public Path f131068e;

    /* renamed from: f, reason: collision with root package name */
    public float f131069f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f131070g;

    /* renamed from: h, reason: collision with root package name */
    public final int f131071h;

    /* renamed from: i, reason: collision with root package name */
    public final int f131072i;

    /* renamed from: m, reason: collision with root package name */
    public final VelocityTracker f131073m;

    /* renamed from: n, reason: collision with root package name */
    public float f131074n;

    /* renamed from: o, reason: collision with root package name */
    public di5.a f131075o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f131076p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameRoundContainerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f131067d = lk.a(context, 12);
        this.f131071h = 300;
        this.f131072i = 1000;
        this.f131073m = VelocityTracker.obtain();
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Path path = this.f131068e;
        if (path == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f131073m.recycle();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev5);
        if (zOnInterceptTouchEvent) {
            return zOnInterceptTouchEvent;
        }
        int action = ev5.getAction();
        if (action == 0) {
            this.f131069f = ev5.getRawY();
            this.f131074n = ev5.getRawY();
            this.f131070g = false;
        } else if (action == 2) {
            float rawY = ev5.getRawY() - this.f131074n;
            di5.a aVar = this.f131076p;
            if ((aVar != null ? ((Boolean) aVar.invoke()).booleanValue() : false) && rawY > 0.0f) {
                this.f131070g = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Path path = new Path();
        this.f131068e = path;
        int i26 = this.f131067d;
        path.addArc(0.0f, 0.0f, i26 * 2.0f, i26 * 2.0f, 180.0f, 90.0f);
        Path path2 = this.f131068e;
        if (path2 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        float f16 = i16;
        path2.lineTo(f16 - i26, 0.0f);
        Path path3 = this.f131068e;
        if (path3 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        path3.addArc(f16 - (i26 * 2.0f), 0.0f, f16, i26 * 2.0f, 270.0f, 90.0f);
        Path path4 = this.f131068e;
        if (path4 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        float f17 = i17;
        path4.lineTo(f16, f17);
        Path path5 = this.f131068e;
        if (path5 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        path5.lineTo(0.0f, f17);
        Path path6 = this.f131068e;
        if (path6 != null) {
            path6.lineTo(0.0f, i26);
        } else {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            android.view.VelocityTracker r0 = r5.f131073m
            r0.addMovement(r6)
            int r1 = r6.getAction()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L37
            r4 = 2
            if (r1 == r4) goto L19
            r6 = 3
            if (r1 == r6) goto L37
            goto L73
        L19:
            boolean r0 = r5.f131070g
            if (r0 == 0) goto L73
            float r0 = r6.getRawY()
            float r1 = r5.f131069f
            float r0 = r0 - r1
            float r1 = r5.getTranslationY()
            float r1 = r1 + r0
            float r0 = java.lang.Math.max(r1, r2)
            r5.setTranslationY(r0)
            float r6 = r6.getRawY()
            r5.f131069f = r6
            goto L73
        L37:
            boolean r6 = r5.f131070g
            if (r6 == 0) goto L73
            r6 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r6)
            float r6 = r0.getYVelocity()
            float r0 = r5.getTranslationY()
            int r1 = r5.f131071h
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L69
            int r0 = r5.f131072i
            float r0 = (float) r0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L57
            goto L69
        L57:
            android.view.ViewPropertyAnimator r6 = r5.animate()
            android.view.ViewPropertyAnimator r6 = r6.translationY(r2)
            r0 = 300(0x12c, double:1.48E-321)
            android.view.ViewPropertyAnimator r6 = r6.setDuration(r0)
            r6.start()
            goto L70
        L69:
            di5.a r6 = r5.f131075o
            if (r6 == 0) goto L70
            r6.invoke()
        L70:
            r6 = 0
            r5.f131070g = r6
        L73:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.GameRoundContainerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCanCragDelegate(di5.a aVar) {
        this.f131076p = aVar;
    }

    public final void setOnDismissListener(di5.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f131075o = listener;
    }
}
