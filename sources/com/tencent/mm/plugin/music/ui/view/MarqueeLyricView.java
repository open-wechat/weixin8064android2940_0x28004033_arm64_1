package com.tencent.mm.plugin.music.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import da3.h1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa3.a;
import oa3.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/view/MarqueeLyricView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lda3/h1;", "lyricObj", "Loh5/f0;", "setLyricObj", "", "currentTime", "setCurrentTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-music_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MarqueeLyricView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public final Scroller f141986g;

    /* renamed from: h, reason: collision with root package name */
    public final int f141987h;

    /* renamed from: i, reason: collision with root package name */
    public h1 f141988i;

    /* renamed from: m, reason: collision with root package name */
    public int f141989m;

    /* renamed from: n, reason: collision with root package name */
    public int f141990n;

    /* renamed from: o, reason: collision with root package name */
    public int f141991o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f141992p;

    /* renamed from: q, reason: collision with root package name */
    public long f141993q;

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f141994r;

    /* renamed from: s, reason: collision with root package name */
    public final Animation f141995s;

    /* renamed from: t, reason: collision with root package name */
    public final Animation f141996t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f141997u;

    /* renamed from: v, reason: collision with root package name */
    public int f141998v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarqueeLyricView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int a(String str) {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        if (rect.width() > 0) {
            return rect.width();
        }
        return 25;
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f141986g;
        if (scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), 0);
            invalidate();
        }
    }

    public final void f(int i16, String content) {
        o.g(content, "content");
        h1 h1Var = this.f141988i;
        if (h1Var != null) {
            setText(content);
            int i17 = i16 + 1;
            long j16 = i17 < h1Var.e() ? h1Var.d(i17).f209456a - h1Var.d(i16).f209456a : 5000L;
            boolean z16 = j16 > 1000;
            long j17 = (long) (j16 * 0.3d);
            if (200 <= j17) {
                j17 = 200;
            }
            this.f141993q = j17;
            int iA = a(content);
            getWidth();
            Runnable runnable = this.f141992p;
            removeCallbacks(runnable);
            this.f141986g.startScroll(0, 0, 0, 0, 0);
            if (this.f141997u) {
                long j18 = this.f141993q;
                Animation animation = this.f141995s;
                animation.setDuration(j18);
                startAnimation(animation);
                this.f141997u = false;
            }
            if (getWidth() >= iA || !z16) {
                return;
            }
            int iA2 = a(content);
            int i18 = this.f141987h;
            int i19 = iA2 - ((i18 * 3) / 4);
            if (i19 != 0) {
                this.f141991o = (int) (((i19 * 1.0f) / lk.a(getContext(), 25)) * 1000);
                this.f141989m = i18;
                this.f141990n = i19;
                postDelayed(runnable, 1000L);
            }
            if (h1Var.e() - 1 > i16) {
                postDelayed(this.f141994r, j16 - this.f141993q);
                this.f141997u = true;
            }
        }
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    public final void setCurrentTime(long j16) {
        int i16;
        h1 h1Var = this.f141988i;
        if (h1Var == null || h1Var.e() <= 2) {
            m2.j("MicroMsg.MarqueeLyricView", "getLyricLine, hasNoLyric", null);
            i16 = -2;
        } else if (-1 == this.f141998v) {
            this.f141998v = 0;
            h1 h1Var2 = this.f141988i;
            o.d(h1Var2);
            String content = h1Var2.d(this.f141998v).f209457b;
            o.f(content, "content");
            while (true) {
                int length = content.length() - 1;
                int i17 = 0;
                boolean z16 = false;
                while (i17 <= length) {
                    boolean z17 = o.i(content.charAt(!z16 ? i17 : length), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z17) {
                        i17++;
                    } else {
                        z16 = true;
                    }
                }
                if (!(content.subSequence(i17, length + 1).toString().length() == 0)) {
                    break;
                }
                this.f141998v++;
                h1 h1Var3 = this.f141988i;
                o.d(h1Var3);
                content = h1Var3.d(this.f141998v).f209457b;
                o.f(content, "content");
            }
            i16 = this.f141998v;
        } else {
            h1 h1Var4 = this.f141988i;
            o.d(h1Var4);
            int iE = h1Var4.e();
            int i18 = 0;
            int i19 = -1;
            while (i18 < iE) {
                h1 h1Var5 = this.f141988i;
                o.d(h1Var5);
                if (h1Var5.d(i18).f209456a >= j16) {
                    break;
                }
                h1 h1Var6 = this.f141988i;
                o.d(h1Var6);
                h1Var6.d(i18).getClass();
                int i26 = i18;
                i18++;
                i19 = i26;
            }
            if (-1 == i19) {
                m2.e("MicroMsg.MarqueeLyricView", "getLyricLine, can not found", null);
                i16 = -1;
            } else if (i19 == this.f141998v) {
                i16 = -3;
            } else {
                h1 h1Var7 = this.f141988i;
                o.d(h1Var7);
                if (i19 >= h1Var7.e()) {
                    Integer numValueOf = Integer.valueOf(i19);
                    h1 h1Var8 = this.f141988i;
                    o.d(h1Var8);
                    m2.e("MicroMsg.MarqueeLyricView", "getLyricLine, over range, tempHighLightIndex:%s, SentenceSize:%s", numValueOf, Integer.valueOf(h1Var8.e()));
                    i16 = -5;
                } else {
                    this.f141998v = i19;
                    h1 h1Var9 = this.f141988i;
                    o.d(h1Var9);
                    String content2 = h1Var9.d(i19).f209457b;
                    o.f(content2, "content");
                    int length2 = content2.length() - 1;
                    int i27 = 0;
                    boolean z18 = false;
                    while (i27 <= length2) {
                        boolean z19 = o.i(content2.charAt(!z18 ? i27 : length2), 32) <= 0;
                        if (z18) {
                            if (!z19) {
                                break;
                            } else {
                                length2--;
                            }
                        } else if (z19) {
                            i27++;
                        } else {
                            z18 = true;
                        }
                    }
                    i16 = content2.subSequence(i27, length2 + 1).toString().length() == 0 ? -6 : i19;
                }
            }
        }
        h1 h1Var10 = this.f141988i;
        if (h1Var10 == null || i16 < 0 || i16 >= h1Var10.e()) {
            return;
        }
        String str = h1Var10.d(i16).f209457b;
        o.d(str);
        f(i16, str);
    }

    public final void setLyricObj(h1 lyricObj) {
        o.g(lyricObj, "lyricObj");
        setText("");
        this.f141997u = false;
        removeCallbacks(this.f141994r);
        removeCallbacks(this.f141992p);
        this.f141986g.startScroll(0, 0, 0, 0, 0);
        this.f141988i = lyricObj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeLyricView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
        this.f141986g = scroller;
        this.f141987h = -getWidth();
        this.f141992p = new b(this);
        this.f141993q = 200L;
        this.f141994r = new a(this);
        this.f141995s = AnimationUtils.loadAnimation(getContext(), R.anim.f34630bc);
        this.f141996t = AnimationUtils.loadAnimation(getContext(), R.anim.f34631bd);
        this.f141998v = -1;
        setScroller(scroller);
        setHorizontallyScrolling(true);
    }
}
