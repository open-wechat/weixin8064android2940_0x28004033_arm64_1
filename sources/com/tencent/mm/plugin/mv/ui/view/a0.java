package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class a0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: v, reason: collision with root package name */
    public static final float f142944v = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final float f142945w = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 28);

    /* renamed from: x, reason: collision with root package name */
    public static final String f142946x = "MicroMsg.LyricItemDecoration";

    /* renamed from: d, reason: collision with root package name */
    public final Context f142947d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f142948e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f142949f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f142950g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f142951h;

    /* renamed from: i, reason: collision with root package name */
    public int f142952i;

    /* renamed from: m, reason: collision with root package name */
    public int f142953m;

    /* renamed from: n, reason: collision with root package name */
    public float f142954n;

    /* renamed from: o, reason: collision with root package name */
    public float f142955o;

    /* renamed from: p, reason: collision with root package name */
    public int f142956p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f142957q;

    /* renamed from: r, reason: collision with root package name */
    public long f142958r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f142959s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f142960t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f142961u;

    public a0(Context ctx, RecyclerView lyricRv) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(lyricRv, "lyricRv");
        this.f142947d = ctx;
        this.f142948e = lyricRv;
        Paint paint = new Paint(1);
        this.f142949f = paint;
        Paint paint2 = new Paint(1);
        this.f142950g = paint2;
        Paint paint3 = new Paint(1);
        this.f142951h = paint3;
        this.f142952i = 2;
        this.f142953m = 1;
        float f16 = f142944v;
        this.f142954n = f16;
        this.f142955o = f16;
        this.f142956p = 2;
        this.f142959s = oh5.h.a(t.f143130d);
        this.f142960t = oh5.h.a(u.f143136d);
        this.f142961u = oh5.h.a(s.f143125d);
        Object obj = u3.j.f369215a;
        paint.setColor(u3.f.a(ctx, R.color.BW_100_Alpha_0_8));
        paint2.setColor(u3.f.a(ctx, R.color.BW_100_Alpha_0_8));
        paint3.setColor(u3.f.a(ctx, R.color.BW_100_Alpha_0_8));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        if (iT0 == -1) {
            return;
        }
        androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (iT0 == 0) {
            int i16 = MusicMvLyricView.I;
            outRect.top = MusicMvLyricView.f142868J;
        } else if (iT0 != itemCount - 1) {
            int i17 = MusicMvLyricView.I;
            outRect.top = MusicMvLyricView.I;
        } else {
            int i18 = MusicMvLyricView.I;
            outRect.top = MusicMvLyricView.I;
            outRect.bottom = MusicMvLyricView.f142868J;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (this.f142957q && parent.getChildCount() > 0) {
            View childAt = parent.getChildAt(0);
            if (parent.t0(childAt) != 0) {
                return;
            }
            float f16 = f142944v;
            float top = childAt.getTop();
            float f17 = f142945w;
            canvas.drawCircle((f16 * 0.2f) + f16, top - f17, i(0), this.f142949f);
            canvas.drawCircle((4 * f16) + (f16 * 0.2f), childAt.getTop() - f17, i(1), this.f142950g);
            canvas.drawCircle((7 * f16) + (f16 * 0.2f), childAt.getTop() - f17, i(2), this.f142951h);
        }
    }

    public final ValueAnimator h() {
        return (ValueAnimator) ((oh5.n) this.f142961u).getValue();
    }

    public final float i(int i16) {
        return i16 == this.f142953m ? this.f142955o : i16 == this.f142952i ? this.f142954n : f142944v;
    }

    public final void j(long j16) {
        float f16 = f142944v;
        this.f142955o = f16;
        this.f142954n = f16;
        this.f142948e.invalidate();
        if (j16 > 5000) {
            j16 = 3000;
        }
        int i16 = (int) j16;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var3 = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.o.d(valueAnimatorOfInt);
        valueAnimatorOfInt.setDuration(i16);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addListener(new v(this));
        valueAnimatorOfInt.addUpdateListener(new w(i16, this, c0Var3, c0Var2, c0Var));
        valueAnimatorOfInt.cancel();
        valueAnimatorOfInt.start();
        h().addUpdateListener(new x(this));
    }

    public final void k(long j16) {
        boolean z16 = this.f142957q;
        String str = f142946x;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startAnim " + hashCode() + "\uff0c has startAnim", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "startAnim", null);
        this.f142957q = true;
        this.f142952i = 2;
        this.f142953m = 1;
        float f16 = f142944v;
        this.f142954n = f16;
        this.f142955o = f16;
        this.f142956p = 2;
        Paint paint = this.f142949f;
        Object obj = u3.j.f369215a;
        Context context = this.f142947d;
        paint.setColor(u3.f.a(context, R.color.BW_100_Alpha_0_8));
        this.f142950g.setColor(u3.f.a(context, R.color.BW_100_Alpha_0_8));
        this.f142951h.setColor(u3.f.a(context, R.color.BW_100_Alpha_0_8));
        long j17 = this.f142958r - j16;
        if (j17 <= 5000) {
            if (j17 >= 3000) {
                j(j17);
                return;
            } else {
                this.f142957q = false;
                return;
            }
        }
        oh5.g gVar = this.f142959s;
        ((ValueAnimator) ((oh5.n) gVar).getValue()).addUpdateListener(new y(j17, this));
        oh5.g gVar2 = this.f142960t;
        ((ValueAnimator) ((oh5.n) gVar2).getValue()).addUpdateListener(new z(j17, this));
        ((ValueAnimator) ((oh5.n) gVar).getValue()).cancel();
        ((ValueAnimator) ((oh5.n) gVar).getValue()).start();
        ((ValueAnimator) ((oh5.n) gVar2).getValue()).cancel();
        ((ValueAnimator) ((oh5.n) gVar2).getValue()).start();
    }
}
