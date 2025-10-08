package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import di5.l;
import di5.q;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import y45.a0;
import y45.b0;
import y45.c0;
import y45.d0;
import y45.e0;
import y45.f0;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010E\u001a\u00020D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u00a2\u0006\u0004\bH\u0010IJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001f\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010!\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\"\u0010&\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R<\u00107\u001a\u001c\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u0010\u000e\u001a\u0004\b9\u0010\u0010\"\u0004\b:\u0010\u0012R,\u0010C\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B\u00a8\u0006J"}, d2 = {"Lcom/tencent/mm/ui/widget/LiveBottomSheetPanel;", "Landroid/widget/RelativeLayout;", "Landroid/view/View;", "contentView", "Loh5/f0;", "setContentView", "Landroid/graphics/drawable/Drawable;", "background", "setContentBg", "Landroid/graphics/Rect;", "rect", "setInterceptTouchRect", "", "d", "Z", "getUseCenterLandScapeStyle", "()Z", "setUseCenterLandScapeStyle", "(Z)V", "useCenterLandScapeStyle", "", "f", "I", "getTotalConsumed", "()I", "setTotalConsumed", "(I)V", "totalConsumed", "h", "getDirection", "setDirection", TencentLocation.EXTRA_DIRECTION, "i", "isShowing", "setShowing", "m", "getHasShown", "setHasShown", "hasShown", "Lkotlin/Function1;", "n", "Ldi5/l;", "getOnVisibilityListener", "()Ldi5/l;", "setOnVisibilityListener", "(Ldi5/l;)V", "onVisibilityListener", "Lkotlin/Function3;", "", "o", "Ldi5/q;", "getOnTranslateYChangeListener", "()Ldi5/q;", "setOnTranslateYChangeListener", "(Ldi5/q;)V", "onTranslateYChangeListener", "p", "getForbidNestScroll", "setForbidNestScroll", "forbidNestScroll", "Lkotlin/Function0;", "q", "Ldi5/a;", "getOnShownListener", "()Ldi5/a;", "setOnShownListener", "(Ldi5/a;)V", "onShownListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveBottomSheetPanel extends RelativeLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean useCenterLandScapeStyle;

    /* renamed from: e */
    public final String f197897e;

    /* renamed from: f, reason: from kotlin metadata */
    public int totalConsumed;

    /* renamed from: g */
    public boolean f197899g;

    /* renamed from: h, reason: from kotlin metadata */
    public int com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isShowing;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hasShown;

    /* renamed from: n, reason: from kotlin metadata */
    public l onVisibilityListener;

    /* renamed from: o, reason: from kotlin metadata */
    public q onTranslateYChangeListener;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean forbidNestScroll;

    /* renamed from: q, reason: from kotlin metadata */
    public di5.a onShownListener;

    /* renamed from: r */
    public Rect f197907r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBottomSheetPanel(Context context, AttributeSet attributeSet, int i16, boolean z16, int i17, i iVar) {
        super(context, attributeSet, i16);
        z16 = (i17 & 8) != 0 ? false : z16;
        o.g(context, "context");
        this.useCenterLandScapeStyle = z16;
        this.f197897e = "MicroMsg.LiveBottomSheetPanel";
        this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261581k);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
        View.inflate(context, R.layout.bqm, this);
        setWillNotDraw(false);
    }

    public static /* synthetic */ void b(LiveBottomSheetPanel liveBottomSheetPanel, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hide");
        }
        if ((i16 & 1) != 0) {
            aVar = null;
        }
        liveBottomSheetPanel.a(aVar);
    }

    public void a(di5.a aVar) {
        this.hasShown = false;
        if (this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String != 0 || this.useCenterLandScapeStyle) {
            animate().translationY(nk.b(getContext()).y).setUpdateListener(new b0(this)).setListener(new c0(this, aVar)).start();
        } else {
            animate().translationX(nk.b(getContext()).x).setListener(new a0(this, aVar)).start();
        }
    }

    public final void c(int i16, int i17) {
        float f16;
        if (this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String != 0 || this.useCenterLandScapeStyle) {
            this.totalConsumed += i17;
            float f17 = nk.b(getContext()).y;
            float translationY = getTranslationY() - i17;
            f16 = 0.0f < translationY ? translationY : 0.0f;
            if (f17 > f16) {
                f17 = f16;
            }
            setTranslationY(f17);
        } else {
            this.totalConsumed += i16;
            float f18 = nk.b(getContext()).x;
            float translationX = getTranslationX() - i16;
            f16 = 0.0f < translationX ? translationX : 0.0f;
            if (f18 > f16) {
                f18 = f16;
            }
            setTranslationX(f18);
        }
        e(getTranslationY(), false, true);
    }

    public final void d() {
        int i16;
        if (!this.f197899g && (i16 = this.totalConsumed) != 0) {
            if (i16 <= 0 && Math.abs(i16) > getHeight() / 5) {
                b(this, null, 1, null);
            } else {
                f();
            }
        }
        this.totalConsumed = 0;
        this.f197899g = false;
    }

    public void e(float f16, boolean z16, boolean z17) {
        q qVar = this.onTranslateYChangeListener;
        if (qVar != null) {
            qVar.invoke(Float.valueOf(f16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        }
    }

    public void f() {
        l lVar;
        boolean z16 = this.isShowing;
        this.isShowing = true;
        if (!z16 && (lVar = this.onVisibilityListener) != null) {
            lVar.invoke(Boolean.TRUE);
        }
        if (this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String != 0 || this.useCenterLandScapeStyle) {
            animate().setListener(null).translationY(0.0f).setUpdateListener(new e0(this)).setListener(new f0(this)).start();
        } else {
            animate().setListener(new d0(this)).translationX(0.0f).start();
        }
    }

    /* renamed from: getDirection, reason: from getter */
    public final int getCom.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String() {
        return this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String;
    }

    public final boolean getForbidNestScroll() {
        return this.forbidNestScroll;
    }

    public final boolean getHasShown() {
        return this.hasShown;
    }

    public final di5.a getOnShownListener() {
        return this.onShownListener;
    }

    public final q getOnTranslateYChangeListener() {
        return this.onTranslateYChangeListener;
    }

    public final l getOnVisibilityListener() {
        return this.onVisibilityListener;
    }

    public final int getTotalConsumed() {
        return this.totalConsumed;
    }

    public final boolean getUseCenterLandScapeStyle() {
        return this.useCenterLandScapeStyle;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent == null) {
            return false;
        }
        Rect rect = this.f197907r;
        if (rect != null && rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            z16 = true;
        }
        if (!z16) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        m2.j(this.f197897e, "touch event in intercept rect", null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        ViewConfiguration.getMinimumFlingVelocity();
        if (f17 > 0.0f) {
            this.f197899g = true;
            f();
        } else if (f17 > 0.0f) {
            this.f197899g = true;
            b(this, null, 1, null);
        }
        return super.onNestedFling(target, f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        target.toString();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        o.g(target, "target");
        target.toString();
        if (this.forbidNestScroll) {
            return;
        }
        c(i18, i19);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        target.toString();
        this.totalConsumed = 0;
        this.f197899g = false;
        return (i16 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View child) {
        o.g(child, "child");
        child.toString();
        d();
    }

    public final void setContentBg(Drawable drawable) {
        setBackground(drawable);
    }

    public final void setContentView(View contentView) {
        o.g(contentView, "contentView");
        addView(contentView);
    }

    public final void setDirection(int i16) {
        this.com.tencent.map.geolocation.sapp.TencentLocation.EXTRA_DIRECTION java.lang.String = i16;
    }

    public final void setForbidNestScroll(boolean z16) {
        this.forbidNestScroll = z16;
    }

    public final void setHasShown(boolean z16) {
        this.hasShown = z16;
    }

    public final void setInterceptTouchRect(Rect rect) {
        m2.j(this.f197897e, "Can intercept touch event rect " + rect, null);
        this.f197907r = rect;
    }

    public final void setOnShownListener(di5.a aVar) {
        this.onShownListener = aVar;
    }

    public final void setOnTranslateYChangeListener(q qVar) {
        this.onTranslateYChangeListener = qVar;
    }

    public final void setOnVisibilityListener(l lVar) {
        this.onVisibilityListener = lVar;
    }

    public final void setShowing(boolean z16) {
        this.isShowing = z16;
    }

    public final void setTotalConsumed(int i16) {
        this.totalConsumed = i16;
    }

    public final void setUseCenterLandScapeStyle(boolean z16) {
        this.useCenterLandScapeStyle = z16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveBottomSheetPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 8, null);
        o.g(context, "context");
    }
}
