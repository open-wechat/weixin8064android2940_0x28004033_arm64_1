package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import com.tencent.mm.R;
import hj3.w1;
import hj3.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\t\u00a2\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/MusicLrcView;", "Landroid/widget/TextView;", "", "d", "Z", "isRunningShow", "()Z", "setRunningShow", "(Z)V", "", "f", "I", "getRndDuration", "()I", "setRndDuration", "(I)V", "rndDuration", "g", "getDefaultXPaused", "setDefaultXPaused", "defaultXPaused", "m", "getScrollFirstDelay", "setScrollFirstDelay", "scrollFirstDelay", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hj3/w1", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicLrcView extends TextView {

    /* renamed from: o, reason: collision with root package name */
    public static final w1 f146811o = new w1(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isRunningShow;

    /* renamed from: e, reason: collision with root package name */
    public Scroller f146813e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int rndDuration;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int defaultXPaused;

    /* renamed from: h, reason: collision with root package name */
    public int f146816h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f146817i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int scrollFirstDelay;

    /* renamed from: n, reason: collision with root package name */
    public final int f146819n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicLrcView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int a() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String string = getText().toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        return rect.width() > 0 ? rect.width() : getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.ArrayList r5, java.lang.String r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L76
            boolean r0 = r5.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L76
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r2 = r5.iterator()
        L13:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r2.next()
            ii3.h r3 = (ii3.h) r3
            java.lang.String r3 = r3.f270351a
            r0.append(r3)
            java.lang.String r3 = "  "
            r0.append(r3)
            goto L13
        L2a:
            if (r6 == 0) goto L56
            int r2 = r6.length()
            r3 = 0
            if (r2 <= 0) goto L34
            goto L35
        L34:
            r1 = r3
        L35:
            if (r1 == 0) goto L56
            java.lang.String r1 = r0.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            boolean r1 = wk5.n0.y(r1, r6, r3)
            if (r1 == 0) goto L56
            hj3.w1 r1 = com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView.f146811o
            java.lang.String r0 = r0.toString()
            kotlin.jvm.internal.o.f(r0, r2)
            int r2 = r4.f146819n
            java.lang.CharSequence r6 = r1.a(r0, r6, r2)
            goto L5a
        L56:
            java.lang.String r6 = r0.toString()
        L5a:
            r4.setText(r6)
            java.lang.Object r6 = ph5.n0.g0(r5)
            ii3.h r6 = (ii3.h) r6
            int r6 = r6.f270353c
            java.lang.Object r5 = ph5.n0.V(r5)
            ii3.h r5 = (ii3.h) r5
            int r5 = r5.f270352b
            int r6 = r6 - r5
            r4.rndDuration = r6
            if (r6 > 0) goto L76
            r5 = 10000(0x2710, float:1.4013E-41)
            r4.rndDuration = r5
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView.b(java.util.ArrayList, java.lang.String):void");
    }

    public final void c() {
        if (this.isRunningShow) {
            setHorizontallyScrolling(true);
            if (this.f146813e == null) {
                Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
                this.f146813e = scroller;
                setScroller(scroller);
            }
            int iA = a();
            int i16 = iA - ((this.f146816h * 3) / 4);
            if (i16 != 0) {
                int i17 = this.rndDuration;
                int i18 = (i16 * i17) / iA;
                int i19 = i18 > 0 ? i18 : i17;
                if (this.f146817i) {
                    postDelayed(new x1(this, i16, i19), this.scrollFirstDelay);
                    return;
                }
                Scroller scroller2 = this.f146813e;
                o.d(scroller2);
                scroller2.startScroll(this.f146816h, 0, i16, 0, i19);
                invalidate();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f146813e;
        if (scroller == null) {
            return;
        }
        o.d(scroller);
        if (scroller.isFinished()) {
            this.f146816h = this.defaultXPaused;
            this.f146817i = false;
            c();
        }
    }

    public final void d(boolean z16, int i16) {
        this.isRunningShow = z16;
        if (!z16) {
            Scroller scroller = this.f146813e;
            if (scroller == null) {
                return;
            }
            scroller.startScroll(0, 0, 0, 0, 0);
            return;
        }
        if (z16) {
            if (i16 == -1) {
                i16 = getWidth();
            }
            this.f146816h = i16;
            this.f146817i = true;
            c();
        }
    }

    public final int getDefaultXPaused() {
        return this.defaultXPaused;
    }

    public final int getRndDuration() {
        return this.rndDuration;
    }

    public final int getScrollFirstDelay() {
        return this.scrollFirstDelay;
    }

    public final void setDefaultXPaused(int i16) {
        this.defaultXPaused = i16;
    }

    public final void setRndDuration(int i16) {
        this.rndDuration = i16;
    }

    public final void setRunningShow(boolean z16) {
        this.isRunningShow = z16;
    }

    public final void setScrollFirstDelay(int i16) {
        this.scrollFirstDelay = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicLrcView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.rndDuration = 10000;
        int i17 = -getWidth();
        this.defaultXPaused = i17;
        this.f146816h = i17;
        this.f146817i = true;
        this.f146819n = is4.a.d(context, R.color.a9x);
    }
}
