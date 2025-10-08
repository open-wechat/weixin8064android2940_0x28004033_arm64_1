package com.tencent.mm.wallet_core.keyboard;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import v95.x;
import v95.y;
import v95.z;

/* loaded from: classes10.dex */
public class WcPayKeyboardAnimationActionButton extends View {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public int E;
    public Paint F;
    public Paint G;
    public final RectF H;
    public final Rect I;

    /* renamed from: J, reason: collision with root package name */
    public ObjectAnimator f200466J;
    public ValueAnimator K;
    public ValueAnimator L;
    public AnimatorSet M;
    public ObjectAnimator N;
    public ValueAnimator P;
    public AnimatorSet Q;

    /* renamed from: d, reason: collision with root package name */
    public Context f200467d;

    /* renamed from: e, reason: collision with root package name */
    public final int f200468e;

    /* renamed from: f, reason: collision with root package name */
    public final int f200469f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f200470g;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f200471h;

    /* renamed from: i, reason: collision with root package name */
    public final int f200472i;

    /* renamed from: m, reason: collision with root package name */
    public int f200473m;

    /* renamed from: n, reason: collision with root package name */
    public int f200474n;

    /* renamed from: o, reason: collision with root package name */
    public int f200475o;

    /* renamed from: p, reason: collision with root package name */
    public int f200476p;

    /* renamed from: q, reason: collision with root package name */
    public int f200477q;

    /* renamed from: r, reason: collision with root package name */
    public int f200478r;

    /* renamed from: s, reason: collision with root package name */
    public int f200479s;

    /* renamed from: t, reason: collision with root package name */
    public int f200480t;

    /* renamed from: u, reason: collision with root package name */
    public final int f200481u;

    /* renamed from: v, reason: collision with root package name */
    public final int f200482v;

    /* renamed from: w, reason: collision with root package name */
    public String f200483w;

    /* renamed from: x, reason: collision with root package name */
    public float f200484x;

    /* renamed from: y, reason: collision with root package name */
    public float f200485y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f200486z;

    public WcPayKeyboardAnimationActionButton(Context context) {
        super(context);
        this.f200468e = getResources().getColor(R.color.aaq);
        this.f200469f = getResources().getColor(R.color.f36369ab3);
        this.f200472i = 17;
        this.f200481u = 300;
        this.f200482v = 300;
        this.f200483w = "";
        this.f200486z = true;
        this.A = false;
        this.H = new RectF();
        this.I = new Rect();
        this.M = new AnimatorSet();
        this.Q = new AnimatorSet();
        a();
    }

    public final void a() {
        Context context = a3.f181960a;
        this.f200467d = context;
        this.f200475o = a.b(context, 4);
        this.f200476p = a.b(this.f200467d, 16);
        this.f200477q = a.b(this.f200467d, 64);
        this.f200478r = a.b(this.f200467d, 96);
        this.f200470g = getResources().getColorStateList(R.color.aaq);
        this.f200471h = getResources().getColorStateList(R.color.f36369ab3);
        Paint paint = new Paint();
        this.F = paint;
        paint.setStrokeWidth(4.0f);
        this.F.setStyle(Paint.Style.FILL);
        this.F.setAntiAlias(true);
        this.F.setColor(this.f200468e);
        Paint paint2 = new Paint(1);
        this.G = paint2;
        paint2.setTextSize(a.b(this.f200467d, this.f200472i) * a.q(this.f200467d));
        this.G.setColor(this.f200469f);
        this.G.setTextAlign(Paint.Align.CENTER);
        this.G.setAntiAlias(true);
        this.G.setFakeBoldText(true);
    }

    public void b(int i16, int i17, int i18, int i19) {
        if (this.f200486z) {
            this.f200486z = false;
            this.B = i16;
            this.C = i17;
            this.D = i18;
            this.E = i19;
            float translationX = getTranslationX();
            this.f200485y = translationX;
            this.f200484x = translationX - this.f200476p;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i17;
        layoutParams.bottomMargin = i18;
        setLayoutParams(layoutParams);
        this.f200473m = i16;
        this.f200474n = i17;
        this.f200480t = i16;
        if (this.f200466J == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.f200485y, this.f200484x);
            this.f200466J = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(this.f200481u);
            this.f200466J.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        int i26 = this.f200474n;
        this.f200479s = i26;
        ValueAnimator valueAnimator = this.L;
        int i27 = this.f200482v;
        if (valueAnimator == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i26, this.f200477q);
            this.L = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(i27);
            this.L.addUpdateListener(new x(this));
            this.L.addListener(new y(this));
        }
        int i28 = this.f200473m;
        this.f200480t = i28;
        if (this.K == null) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i28, this.f200478r);
            this.K = valueAnimatorOfInt2;
            valueAnimatorOfInt2.setDuration(i27);
            this.K.addUpdateListener(new z(this));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.M = animatorSet;
        animatorSet.play(this.L).with(this.f200466J);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int[] drawableState = getDrawableState();
        int colorForState = this.f200471h.getColorForState(drawableState, this.f200469f);
        int colorForState2 = this.f200470g.getColorForState(drawableState, this.f200468e);
        this.G.setColor(colorForState);
        this.F.setColor(colorForState2);
        boolean z16 = this.A;
        RectF rectF = this.H;
        if (z16) {
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = this.f200480t;
            rectF.bottom = this.f200479s;
        } else {
            rectF.left = 0.0f;
            int i16 = this.f200474n;
            int i17 = this.f200479s;
            rectF.top = (i16 - i17) / 2;
            rectF.right = this.f200480t;
            rectF.bottom = (i16 + i17) / 2;
        }
        float f16 = rectF.left;
        float f17 = this.f200475o;
        canvas.drawRoundRect(rectF, f17, f17, this.F);
        boolean z17 = this.A;
        Rect rect = this.I;
        if (z17) {
            rect.left = 0;
            rect.top = 0;
            rect.right = this.f200480t;
            rect.bottom = this.f200477q;
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.right = this.f200480t;
            rect.bottom = this.f200474n;
        }
        Paint.FontMetricsInt fontMetricsInt = this.G.getFontMetricsInt();
        canvas.drawText(this.f200483w, rect.centerX(), (((rect.bottom + rect.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.G);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
    }

    public WcPayKeyboardAnimationActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200468e = getResources().getColor(R.color.aaq);
        this.f200469f = getResources().getColor(R.color.f36369ab3);
        this.f200472i = 17;
        this.f200481u = 300;
        this.f200482v = 300;
        this.f200483w = "";
        this.f200486z = true;
        this.A = false;
        this.H = new RectF();
        this.I = new Rect();
        this.M = new AnimatorSet();
        this.Q = new AnimatorSet();
        a();
    }

    public WcPayKeyboardAnimationActionButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f200468e = getResources().getColor(R.color.aaq);
        this.f200469f = getResources().getColor(R.color.f36369ab3);
        this.f200472i = 17;
        this.f200481u = 300;
        this.f200482v = 300;
        this.f200483w = "";
        this.f200486z = true;
        this.A = false;
        this.H = new RectF();
        this.I = new Rect();
        this.M = new AnimatorSet();
        this.Q = new AnimatorSet();
        a();
    }
}
