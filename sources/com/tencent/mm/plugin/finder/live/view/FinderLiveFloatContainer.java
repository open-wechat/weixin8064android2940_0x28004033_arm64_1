package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00025\u0003B!\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u00101\u001a\u00020!\u00a2\u0006\u0004\b2\u00103B\u001b\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b2\u00104J\u001e\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004R2\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u000b\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000f\u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveFloatContainer;", "Lcom/tencent/mm/ui/widget/RoundCornerRelativeLayout;", "Ljava/util/ArrayList;", "Lcom/tencent/mm/plugin/finder/live/view/p6;", "Lkotlin/collections/ArrayList;", "rectList", "Loh5/f0;", "setForbidAreaList", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "C", "Ldi5/l;", "getOnTouchCallback", "()Ldi5/l;", "setOnTouchCallback", "(Ldi5/l;)V", "onTouchCallback", "Lkotlin/Function0;", "D", "Ldi5/a;", "getOnAnimCallback", "()Ldi5/a;", "setOnAnimCallback", "(Ldi5/a;)V", "onAnimCallback", "", ExifInterface.LONGITUDE_EAST, "Z", "getNeedInterceptTouchEvent", "()Z", "setNeedInterceptTouchEvent", "(Z)V", "needInterceptTouchEvent", "", "F", "I", "getDefaultTranslationY", "()I", "setDefaultTranslationY", "(I)V", "defaultTranslationY", "Landroid/view/View;", "getOnClick", "setOnClick", "onClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/live/view/o6", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFloatContainer extends RoundCornerRelativeLayout {

    /* renamed from: J */
    public static final /* synthetic */ int f109511J = 0;
    public final Drawable A;
    public final Drawable B;

    /* renamed from: C, reason: from kotlin metadata */
    public di5.l onTouchCallback;

    /* renamed from: D, reason: from kotlin metadata */
    public di5.a onAnimCallback;

    /* renamed from: E */
    public boolean needInterceptTouchEvent;

    /* renamed from: F, reason: from kotlin metadata */
    public int defaultTranslationY;
    public final q6 G;
    public final ValueAnimator.AnimatorUpdateListener H;

    /* renamed from: I, reason: from kotlin metadata */
    public di5.l onClick;

    /* renamed from: f */
    public final String f109512f;

    /* renamed from: g */
    public final int f109513g;

    /* renamed from: h */
    public final int f109514h;

    /* renamed from: i */
    public int f109515i;

    /* renamed from: m */
    public int f109516m;

    /* renamed from: n */
    public int f109517n;

    /* renamed from: o */
    public int f109518o;

    /* renamed from: p */
    public float f109519p;

    /* renamed from: q */
    public float f109520q;

    /* renamed from: r */
    public int f109521r;

    /* renamed from: s */
    public int f109522s;

    /* renamed from: t */
    public long f109523t;

    /* renamed from: u */
    public int f109524u;

    /* renamed from: v */
    public int f109525v;

    /* renamed from: w */
    public int f109526w;

    /* renamed from: x */
    public int f109527x;

    /* renamed from: y */
    public final ArrayList f109528y;

    /* renamed from: z */
    public final Drawable f109529z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFloatContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109512f = "Finder.FinderLiveLinkMicStateContainer";
        this.f109513g = nk.b(context).x;
        this.f109514h = 1;
        this.f109521r = 0;
        this.f109528y = new ArrayList();
        this.defaultTranslationY = lk.a(context, 116);
        this.G = new q6(this);
        this.H = new r6(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v52.j5.f378525b);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f109529z = typedArrayObtainStyledAttributes.getDrawable(0);
            this.A = typedArrayObtainStyledAttributes.getDrawable(1);
            this.B = typedArrayObtainStyledAttributes.getDrawable(2);
            typedArrayObtainStyledAttributes.recycle();
        }
        setNestedScrollingEnabled(true);
        setActivated(true);
        setClickable(true);
        setTranslationX(this.f109521r == 0 ? nk.b(context).x / 2 : -(nk.b(context).x / 2));
    }

    public final void d() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int marginEnd = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        int i16 = this.f109521r == 0 ? this.f109515i : this.f109516m;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i17 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        int width = (nk.b(getContext()).x - i16) - getWidth();
        Rect rect = new Rect(width, i17, getWidth() + width, getHeight() + i17);
        ArrayList arrayList = this.f109528y;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p6 p6Var = (p6) it.next();
                if (rect.intersect(p6Var.f110210a)) {
                    StringBuilder sb6 = new StringBuilder("animToEdge reset top margin: ");
                    Rect rect2 = p6Var.f110210a;
                    sb6.append(rect2);
                    com.tencent.mm.sdk.platformtools.m2.j(this.f109512f, sb6.toString(), null);
                    int iOrdinal = p6Var.f110211b.ordinal();
                    if (iOrdinal == 0) {
                        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = rect2.bottom;
                    } else if (iOrdinal == 1) {
                        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = rect2.top;
                    }
                }
            }
        }
        int i18 = this.f109521r;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.H;
        q6 q6Var = this.G;
        if (i18 == 0) {
            ValueAnimator duration = ValueAnimator.ofInt(marginEnd, this.f109515i).setDuration(100L);
            duration.addListener(q6Var);
            duration.addUpdateListener(animatorUpdateListener);
            duration.start();
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofInt(marginEnd, this.f109516m).setDuration(100L);
        duration2.addListener(q6Var);
        duration2.addUpdateListener(animatorUpdateListener);
        duration2.start();
    }

    public final void e(di5.a aVar) {
        if (this.f109521r == 0) {
            animate().translationX(getMeasuredWidth()).setDuration(500L).setListener(new s6(aVar, this)).start();
        } else {
            animate().translationX(this.f109515i - getMeasuredWidth()).setDuration(500L).setListener(new t6(this)).start();
        }
    }

    public final void f() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.defaultTranslationY;
    }

    public final void g(di5.a aVar) {
        animate().translationX(0.0f).setListener(new u6(this, aVar)).setDuration(500L).start();
    }

    public final int getDefaultTranslationY() {
        return this.defaultTranslationY;
    }

    public final boolean getNeedInterceptTouchEvent() {
        return this.needInterceptTouchEvent;
    }

    public final di5.a getOnAnimCallback() {
        return this.onAnimCallback;
    }

    public final di5.l getOnClick() {
        return this.onClick;
    }

    public final di5.l getOnTouchCallback() {
        return this.onTouchCallback;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        di5.l lVar;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        boolean z16 = false;
        if (accessibilityEvent != null && (accessibilityEvent.getEventType() & 1) == 1) {
            z16 = true;
        }
        if (z16 && AccUtil.INSTANCE.isAccessibilityEnabled() && (lVar = this.onClick) != null) {
            lVar.invoke(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.needInterceptTouchEvent) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        di5.l lVar;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f109519p = motionEvent.getRawX() - getLeft();
            this.f109520q = motionEvent.getRawY() - getTop();
            this.f109517n = this.f109524u;
            this.f109518o = (nk.b(getContext()).y - getMeasuredHeight()) - this.f109525v;
            this.f109515i = this.f109526w;
            int measuredWidth = (nk.b(getContext()).x - getMeasuredWidth()) - this.f109527x;
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f109516m = measuredWidth - (k4Var.Z1(context) ? is4.a.h(getContext(), R.dimen.aig) * 2 : 0);
            this.f109522s = nk.b(getContext()).x / 2;
            this.f109523t = System.currentTimeMillis();
            setBackground(this.f109529z);
            startNestedScroll(2);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f109512f, "x:" + motionEvent.getX() + " y:" + motionEvent.getY() + " rawx:" + motionEvent.getRawX() + " rawy:" + motionEvent.getRawY(), null);
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float f16 = (float) 0;
            float f17 = (float) this.f109513g;
            float left = ((float) getLeft()) + (((float) getMeasuredWidth()) / 2.0f);
            if (f17 > left) {
                f17 = left;
            }
            if (f16 < f17) {
                f16 = f17;
            }
            if (f16 > this.f109522s) {
                this.f109521r = 0;
            } else {
                this.f109521r = this.f109514h;
            }
            float f18 = this.f109515i;
            float f19 = this.f109516m;
            float f26 = (nk.b(getContext()).x - rawX) - this.f109519p;
            if (f19 > f26) {
                f19 = f26;
            }
            if (f18 < f19) {
                f18 = f19;
            }
            float f27 = this.f109517n;
            float f28 = this.f109518o;
            float f29 = rawY - this.f109520q;
            if (f28 > f29) {
                f28 = f29;
            }
            if (f27 < f28) {
                f27 = f28;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd((int) f18);
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) f27;
            requestLayout();
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            d();
            this.f109523t = 0L;
            this.f109522s = 0;
            stopNestedScroll();
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (System.currentTimeMillis() - this.f109523t < ViewConfiguration.getTapTimeout() && (lVar = this.onClick) != null) {
                lVar.invoke(this);
            }
            d();
            this.f109523t = 0L;
            this.f109522s = 0;
            stopNestedScroll();
        }
        di5.l lVar2 = this.onTouchCallback;
        if (lVar2 != null) {
            lVar2.invoke(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setDefaultTranslationY(int i16) {
        this.defaultTranslationY = i16;
    }

    public final void setForbidAreaList(ArrayList<p6> rectList) {
        kotlin.jvm.internal.o.g(rectList, "rectList");
        ArrayList arrayList = this.f109528y;
        arrayList.clear();
        arrayList.addAll(rectList);
    }

    public final void setNeedInterceptTouchEvent(boolean z16) {
        this.needInterceptTouchEvent = z16;
    }

    public final void setOnAnimCallback(di5.a aVar) {
        this.onAnimCallback = aVar;
    }

    public final void setOnClick(di5.l lVar) {
        this.onClick = lVar;
    }

    public final void setOnTouchCallback(di5.l lVar) {
        this.onTouchCallback = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveFloatContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
