package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u001b\u0010\u0015\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0006\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveMarqueeTextView;", "Landroid/widget/TextView;", "", "e", "I", "getRndDuration", "()I", "setRndDuration", "(I)V", "rndDuration", "i", "getScrollMode", "setScrollMode", "scrollMode", "m", "getScrollFirstDelay", "setScrollFirstDelay", "scrollFirstDelay", "o", "Loh5/g;", "getTextEdge", "textEdge", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderLiveMarqueeTextView extends TextView {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f109653q = 0;

    /* renamed from: d, reason: collision with root package name */
    public Scroller f109654d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int rndDuration;

    /* renamed from: f, reason: collision with root package name */
    public int f109656f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f109657g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f109658h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int scrollMode;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int scrollFirstDelay;

    /* renamed from: n, reason: collision with root package name */
    public final String f109661n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final oh5.g textEdge;

    /* renamed from: p, reason: collision with root package name */
    public int f109663p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final int getTextEdge() {
        return ((Number) ((oh5.n) this.textEdge).getValue()).intValue();
    }

    public final int a(String str) {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    public final void b() {
        Scroller scroller = this.f109654d;
        if (scroller == null || this.f109657g) {
            return;
        }
        this.f109657g = true;
        kotlin.jvm.internal.o.d(scroller);
        this.f109656f = scroller.getCurrX();
        Scroller scroller2 = this.f109654d;
        kotlin.jvm.internal.o.d(scroller2);
        scroller2.abortAnimation();
    }

    public final void c() {
        int width;
        if (this.f109657g) {
            setHorizontallyScrolling(true);
            if (this.f109654d == null) {
                Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
                this.f109654d = scroller;
                setScroller(scroller);
            }
            if (this.f109658h || this.f109656f > 0) {
                width = this.f109656f;
            } else {
                width = this.f109663p - getWidth();
                if (width < 0) {
                    width = 0;
                }
            }
            int i16 = width;
            int iA = a(getText().toString()) - getWidth();
            int i17 = iA - i16;
            int i18 = (int) (((this.rndDuration * i17) * 1.0d) / iA);
            if (this.f109658h) {
                new Handler(Looper.getMainLooper()).postDelayed(new t7(this, i16, i17, i18), this.scrollFirstDelay);
                return;
            }
            Scroller scroller2 = this.f109654d;
            kotlin.jvm.internal.o.d(scroller2);
            scroller2.startScroll(i16, 0, i17, 0, i18);
            invalidate();
            this.f109657g = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f109654d;
        if (scroller == null) {
            return;
        }
        kotlin.jvm.internal.o.d(scroller);
        if (!scroller.isFinished() || this.f109657g) {
            return;
        }
        if (this.scrollMode == 101) {
            f();
            return;
        }
        this.f109657g = true;
        this.f109656f = getWidth() * (-1);
        this.f109658h = false;
        c();
    }

    public final void d(String str, boolean z16) {
        kotlin.jvm.internal.o.g(str, "str");
        int width = getWidth();
        int iA = a(str) + getTextEdge();
        int i16 = iA <= width ? z16 ? 1 + ((int) (width / iA)) : 0 : 1;
        if (i16 <= 0) {
            this.f109663p = 0;
            setText(str);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append(str);
            sb6.append(this.f109661n);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f109663p = a(string);
        sb6.append(sb6.toString());
        setText(sb6.toString());
    }

    public final void e() {
        this.f109656f = 0;
        this.f109657g = true;
        this.f109658h = true;
        if (this.f109663p > 0) {
            c();
        } else {
            b();
        }
    }

    public final void f() {
        Scroller scroller = this.f109654d;
        if (scroller == null) {
            return;
        }
        this.f109657g = true;
        kotlin.jvm.internal.o.d(scroller);
        scroller.startScroll(0, 0, 0, 0, 0);
    }

    public final int getRndDuration() {
        return this.rndDuration;
    }

    public final int getScrollFirstDelay() {
        return this.scrollFirstDelay;
    }

    public final int getScrollMode() {
        return this.scrollMode;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    public final void setRndDuration(int i16) {
        this.rndDuration = i16;
    }

    public final void setScrollFirstDelay(int i16) {
        this.scrollFirstDelay = i16;
    }

    public final void setScrollMode(int i16) {
        this.scrollMode = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMarqueeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109657g = true;
        this.f109658h = true;
        this.f109661n = "  ";
        this.textEdge = oh5.h.a(new u7(this));
        this.rndDuration = 6000;
        this.scrollMode = 100;
        this.scrollFirstDelay = 1000;
        setSingleLine();
        setEllipsize(null);
    }
}
