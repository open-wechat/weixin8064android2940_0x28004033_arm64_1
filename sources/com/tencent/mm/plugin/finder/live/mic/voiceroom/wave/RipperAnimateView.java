package com.tencent.mm.plugin.finder.live.mic.voiceroom.wave;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ua2.b;
import ua2.d;
import ua2.e;
import ua2.f;
import ua2.j;
import v52.j5;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0016\u000bB\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/voiceroom/wave/RipperAnimateView;", "Landroid/widget/FrameLayout;", "", "visible", "Loh5/f0;", "setRipperVisible", "color", "setColor", "", "radius", "setInitRadius", "Lua2/e;", "mode", "setAnimateMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ua2/d", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RipperAnimateView extends FrameLayout {

    /* renamed from: o */
    public static final /* synthetic */ int f105836o = 0;

    /* renamed from: d */
    public final LinkedList f105837d;

    /* renamed from: e */
    public final LinkedList f105838e;

    /* renamed from: f */
    public d f105839f;

    /* renamed from: g */
    public q2 f105840g;

    /* renamed from: h */
    public x0 f105841h;

    /* renamed from: i */
    public boolean f105842i;

    /* renamed from: m */
    public String f105843m;

    /* renamed from: n */
    public e f105844n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RipperAnimateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void setRipperVisible(int i16) {
        setVisibility(i16);
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/voiceroom/wave/RipperAnimateView", "setRipperVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(childAt, "com/tencent/mm/plugin/finder/live/mic/voiceroom/wave/RipperAnimateView", "setRipperVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void b(x0 x0Var) {
        if (x0Var == null) {
            Object objA = r3.a(null, 1, null);
            o0 o0Var = p1.f293214a;
            x0Var = y0.a(((b3) objA).plus(b0.f293133a));
        }
        this.f105841h = x0Var;
    }

    public final boolean c() {
        if (this.f105842i) {
            return true;
        }
        q2 q2Var = this.f105840g;
        return q2Var != null && q2Var.a();
    }

    public final void d() {
        if (c() || !isAttachedToWindow()) {
            return;
        }
        x0 x0Var = this.f105841h;
        this.f105840g = x0Var != null ? l.d(x0Var, null, null, new j(this, null), 3, null) : null;
    }

    public final void e(boolean z16) {
        this.f105842i = false;
        x0 x0Var = this.f105841h;
        if (x0Var != null) {
            l.d(x0Var, null, null, new ua2.l(this, null), 3, null);
        }
        if (z16) {
            for (ua2.a aVar : this.f105838e) {
                Object tag = aVar.getTag();
                ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
                if (valueAnimator != null) {
                    StringBuilder sb6 = new StringBuilder("stopAnimate anim cancel, ");
                    sb6.append(valueAnimator.isRunning());
                    sb6.append(" scope: ");
                    x0 x0Var2 = this.f105841h;
                    sb6.append(x0Var2 != null ? Boolean.valueOf(y0.h(x0Var2)) : null);
                    m2.j("RipperAnimateView", sb6.toString(), null);
                    valueAnimator.cancel();
                }
                aVar.setTag(null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e(true);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16 && o.b(this.f105843m, "auto")) {
            float fFloatValue = (i18 - i16) / 2.0f;
            Float fValueOf = Float.valueOf(fFloatValue - is4.a.b(getContext(), 8));
            if (!(fValueOf.floatValue() > 0.0f)) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            }
            setInitRadius(fFloatValue);
        }
    }

    public final void setAnimateMode(e mode) {
        o.g(mode, "mode");
        this.f105844n = mode;
        removeAllViews();
        int i16 = f.f371655a[mode.ordinal()];
        LinkedList linkedList = this.f105838e;
        if (i16 == 1) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            d dVar = this.f105839f;
            if (dVar == null) {
                o.o("initData");
                throw null;
            }
            b bVar = new b(context, dVar);
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            d dVar2 = this.f105839f;
            if (dVar2 == null) {
                o.o("initData");
                throw null;
            }
            b bVar2 = new b(context2, dVar2);
            Context context3 = getContext();
            o.f(context3, "getContext(...)");
            d dVar3 = this.f105839f;
            if (dVar3 == null) {
                o.o("initData");
                throw null;
            }
            b bVar3 = new b(context3, dVar3);
            linkedList.add(bVar);
            linkedList.add(bVar2);
            linkedList.add(bVar3);
            addView(bVar, new FrameLayout.LayoutParams(-1, -1));
            addView(bVar2, new FrameLayout.LayoutParams(-1, -1));
            addView(bVar3, new FrameLayout.LayoutParams(-1, -1));
            return;
        }
        Context context4 = getContext();
        o.f(context4, "getContext(...)");
        d dVar4 = this.f105839f;
        if (dVar4 == null) {
            o.o("initData");
            throw null;
        }
        ua2.c cVar = new ua2.c(context4, dVar4);
        Context context5 = getContext();
        o.f(context5, "getContext(...)");
        d dVar5 = this.f105839f;
        if (dVar5 == null) {
            o.o("initData");
            throw null;
        }
        ua2.c cVar2 = new ua2.c(context5, dVar5);
        Context context6 = getContext();
        o.f(context6, "getContext(...)");
        d dVar6 = this.f105839f;
        if (dVar6 == null) {
            o.o("initData");
            throw null;
        }
        ua2.c cVar3 = new ua2.c(context6, dVar6);
        linkedList.add(cVar);
        linkedList.add(cVar2);
        linkedList.add(cVar3);
        addView(cVar, new FrameLayout.LayoutParams(-1, -1));
        addView(cVar2, new FrameLayout.LayoutParams(-1, -1));
        addView(cVar3, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void setColor(int i16) {
        if (i16 != -1) {
            d dVar = this.f105839f;
            if (dVar == null) {
                o.o("initData");
                throw null;
            }
            dVar.f371648b = i16;
            if (c()) {
                return;
            }
            for (ua2.a aVar : this.f105837d) {
                d dVar2 = this.f105839f;
                if (dVar2 == null) {
                    o.o("initData");
                    throw null;
                }
                aVar.b(dVar2);
            }
        }
    }

    public final void setInitRadius(float f16) {
        e(false);
        d dVar = this.f105839f;
        if (dVar == null) {
            o.o("initData");
            throw null;
        }
        dVar.f371649c = f16;
        setAnimateMode(this.f105844n);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipperAnimateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105837d = new LinkedList();
        this.f105838e = new LinkedList();
        this.f105843m = "manual";
        this.f105844n = e.f371652d;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j5.f378534k);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(2);
        this.f105843m = string != null ? string : "manual";
        float dimension = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f105839f = new d(dimension2, color, dimension, 255, Paint.Style.STROKE);
    }
}
