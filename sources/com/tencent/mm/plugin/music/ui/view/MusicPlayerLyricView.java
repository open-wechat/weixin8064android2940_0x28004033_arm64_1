package com.tencent.mm.plugin.music.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import da3.f1;
import da3.h1;
import ie0.a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import oa3.l;
import oa3.m;
import oa3.n;
import oa3.o;
import oa3.p;
import t93.i;

/* loaded from: classes12.dex */
public class MusicPlayerLyricView extends AppCompatTextView {
    public ValueAnimator A;
    public GestureDetector B;
    public Scroller C;
    public float D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f142006J;
    public int K;
    public boolean L;
    public final int M;
    public final int N;
    public int P;
    public int Q;
    public final GestureDetector.SimpleOnGestureListener R;
    public final Runnable S;

    /* renamed from: g, reason: collision with root package name */
    public h1 f142007g;

    /* renamed from: h, reason: collision with root package name */
    public final List f142008h;

    /* renamed from: i, reason: collision with root package name */
    public final TextPaint f142009i;

    /* renamed from: m, reason: collision with root package name */
    public final TextPaint f142010m;

    /* renamed from: n, reason: collision with root package name */
    public Paint.FontMetrics f142011n;

    /* renamed from: o, reason: collision with root package name */
    public long f142012o;

    /* renamed from: p, reason: collision with root package name */
    public int f142013p;

    /* renamed from: q, reason: collision with root package name */
    public float f142014q;

    /* renamed from: r, reason: collision with root package name */
    public final int f142015r;

    /* renamed from: s, reason: collision with root package name */
    public int f142016s;

    /* renamed from: t, reason: collision with root package name */
    public float f142017t;

    /* renamed from: u, reason: collision with root package name */
    public final int f142018u;

    /* renamed from: v, reason: collision with root package name */
    public int f142019v;

    /* renamed from: w, reason: collision with root package name */
    public final int f142020w;

    /* renamed from: x, reason: collision with root package name */
    public int f142021x;

    /* renamed from: y, reason: collision with root package name */
    public int f142022y;

    /* renamed from: z, reason: collision with root package name */
    public String f142023z;

    public MusicPlayerLyricView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        this(context, attributeSet, 0);
        h(null);
    }

    private int getCenterLine() {
        float fAbs = Float.MAX_VALUE;
        int i16 = 0;
        for (int i17 = 0; i17 < ((ArrayList) this.f142008h).size(); i17++) {
            if (Math.abs(this.D - f(i17)) < fAbs) {
                fAbs = Math.abs(this.D - f(i17));
                i16 = i17;
            }
        }
        return i16;
    }

    private float getLrcWidth() {
        return this.Q - 0.0f;
    }

    public final void a() {
        j(getCenterLine(), 100L);
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        if (this.C.computeScrollOffset()) {
            this.D = this.C.getCurrY();
            invalidate();
        }
        if (this.H && this.C.isFinished()) {
            this.H = false;
            if (!g() || this.G) {
                return;
            }
            a();
            postDelayed(this.S, 1000L);
        }
    }

    public final float f(int i16) {
        ArrayList arrayList = (ArrayList) this.f142008h;
        if (((p) arrayList.get(i16)).f317540f == Float.MIN_VALUE) {
            float f16 = this.N;
            for (int i17 = 1; i17 <= i16; i17++) {
                StaticLayout staticLayout = ((p) arrayList.get(i17 - 1)).f317539e;
                int height = 0;
                int height2 = staticLayout == null ? 0 : staticLayout.getHeight();
                StaticLayout staticLayout2 = ((p) arrayList.get(i17)).f317539e;
                if (staticLayout2 != null) {
                    height = staticLayout2.getHeight();
                }
                f16 -= ((height2 + height) >> 1) + this.K;
            }
            ((p) arrayList.get(i16)).f317540f = f16;
        }
        return ((p) arrayList.get(i16)).f317540f;
    }

    public boolean g() {
        return !this.f142008h.isEmpty();
    }

    public final void h(AttributeSet attributeSet) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f362753a);
        this.f142017t = typedArrayObtainStyledAttributes.getDimension(9, getResources().getDimension(R.dimen.a4d));
        float dimension = typedArrayObtainStyledAttributes.getDimension(5, getResources().getDimension(R.dimen.a4d));
        this.f142014q = dimension;
        if (dimension == 0.0f) {
            this.f142014q = this.f142017t;
        }
        this.K = this.M;
        int integer = getResources().getInteger(R.integer.f43918o);
        long j16 = typedArrayObtainStyledAttributes.getInt(0, integer);
        this.f142012o = j16;
        if (j16 < 0) {
            j16 = integer;
        }
        this.f142012o = j16;
        this.f142013p = typedArrayObtainStyledAttributes.getColor(4, getResources().getColor(R.color.f36161wo));
        this.f142016s = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.f36160wn));
        this.f142019v = typedArrayObtainStyledAttributes.getColor(14, getResources().getColor(R.color.f36164wr));
        String string = typedArrayObtainStyledAttributes.getString(3);
        this.f142023z = string;
        this.f142023z = TextUtils.isEmpty(string) ? getContext().getString(R.string.f48244gj1) : this.f142023z;
        typedArrayObtainStyledAttributes.getColor(12, getResources().getColor(R.color.f36163wq));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(13, getResources().getDimension(R.dimen.a4g));
        this.f142021x = typedArrayObtainStyledAttributes.getColor(10, getResources().getColor(R.color.f36162wp));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(11, getResources().getDimension(R.dimen.a4e));
        this.I = typedArrayObtainStyledAttributes.getInteger(8, 1);
        typedArrayObtainStyledAttributes.recycle();
        this.f142022y = (int) getResources().getDimension(R.dimen.a4f);
        TextPaint textPaint = this.f142009i;
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.f142006J);
        textPaint.setTextAlign(Paint.Align.LEFT);
        TextPaint textPaint2 = this.f142010m;
        textPaint2.setAntiAlias(true);
        textPaint2.setTextSize(dimension3);
        textPaint2.setTextAlign(Paint.Align.CENTER);
        textPaint2.setStrokeWidth(dimension2);
        textPaint2.setStrokeCap(Paint.Cap.ROUND);
        this.f142011n = textPaint2.getFontMetrics();
        GestureDetector gestureDetector = new GestureDetector(getContext(), this.R);
        this.B = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.C = new Scroller(getContext());
        i();
    }

    public final void i() {
        if (g() || this.Q == 0 || this.L) {
            return;
        }
        if (this.f142007g == null) {
            m2.e("MicroMsg.Music.MusicPlayerLyricView", "null == lyricObj, maybe you not setLyricObj, check \uff01\uff01\uff01", null);
            return;
        }
        for (int i16 = 0; i16 < this.f142007g.e(); i16++) {
            f1 f1VarD = this.f142007g.d(i16);
            if (!f1VarD.a()) {
                long j16 = f1VarD.f209456a;
                String str = f1VarD.f209457b;
                p pVar = new p(this, j16, str);
                TextPaint textPaint = this.f142009i;
                int lrcWidth = (int) getLrcWidth();
                int i17 = this.I;
                Layout.Alignment alignment = i17 != 1 ? i17 != 2 ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                if (!TextUtils.isEmpty(null)) {
                    str = str + "\nnull";
                }
                pVar.f317539e = new StaticLayout(str, textPaint, lrcWidth, alignment, 0.0f, 0.0f, false);
                pVar.f317540f = Float.MIN_VALUE;
                this.f142008h.add(pVar);
            }
        }
        this.D = this.N;
        this.L = true;
    }

    public final void j(int i16, long j16) {
        float f16 = f(i16);
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.A.end();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.D, f16);
        this.A = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j16);
        this.A.setInterpolator(new LinearInterpolator());
        this.A.addUpdateListener(new o(this));
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
            declaredField.setAccessible(true);
            declaredField.setFloat(null, 1.0f);
        } catch (Exception unused) {
        }
        this.A.start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.S);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.P == 0 || this.Q == 0) {
            this.P = getMeasuredHeight();
            this.Q = getMeasuredWidth();
        }
        h1 h1Var = this.f142007g;
        TextPaint textPaint = this.f142009i;
        int i16 = this.N;
        if (h1Var == null) {
            textPaint.setColor(this.f142016s);
            StaticLayout staticLayout = new StaticLayout(this.f142023z, textPaint, (int) getLrcWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            canvas.save();
            canvas.translate(0.0f, i16 - (staticLayout.getHeight() >> 1));
            staticLayout.draw(canvas);
            canvas.restore();
            return;
        }
        i();
        int centerLine = getCenterLine();
        boolean z16 = this.F;
        List list = this.f142008h;
        if (z16) {
            TextPaint textPaint2 = this.f142010m;
            textPaint2.setColor(this.f142021x);
            long j16 = ((p) ((ArrayList) list).get(centerLine)).f317538d;
            String str = String.format(Locale.getDefault(), "%02d", Integer.valueOf((int) (j16 / 60000))) + ":" + String.format(Locale.getDefault(), "%02d", Integer.valueOf((int) ((j16 / 1000) % 60)));
            float f16 = this.Q - this.f142022y;
            Paint.FontMetrics fontMetrics = this.f142011n;
            canvas.drawText(str, f16, i16 - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f), textPaint2);
        }
        canvas.translate(0.0f, this.D);
        int i17 = 0;
        float height = 0.0f;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i17 >= arrayList.size()) {
                return;
            }
            if (i17 > 0) {
                StaticLayout staticLayout2 = ((p) arrayList.get(i17 - 1)).f317539e;
                int height2 = staticLayout2 == null ? 0 : staticLayout2.getHeight();
                height += ((height2 + (((p) arrayList.get(i17)).f317539e == null ? 0 : r8.getHeight())) >> 1) + this.K;
            }
            if (i17 == this.E) {
                textPaint.setTextSize(this.f142017t);
                textPaint.setColor(this.f142016s);
                textPaint.setFakeBoldText(true);
                textPaint.setAlpha(this.f142018u);
            } else if (this.F && i17 == centerLine) {
                textPaint.setShader(null);
                textPaint.setColor(this.f142019v);
                textPaint.setAlpha(this.f142020w);
            } else {
                textPaint.setShader(null);
                textPaint.setFakeBoldText(false);
                textPaint.setTextSize(this.f142014q);
                textPaint.setColor(this.f142013p);
                textPaint.setAlpha(this.f142015r);
            }
            StaticLayout staticLayout3 = ((p) arrayList.get(i17)).f317539e;
            canvas.save();
            canvas.translate(0.0f, height - (staticLayout3.getHeight() >> 1));
            staticLayout3.draw(canvas);
            canvas.restore();
            i17++;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            i();
            if (g()) {
                j(this.E, 0L);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.P = i17;
        this.Q = i16;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.G = false;
            if (g() && !this.H) {
                a();
                postDelayed(this.S, 1000L);
            }
        }
        GestureDetector gestureDetector = this.B;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }

    public void setCurrentTextSize(float f16) {
        this.f142017t = f16;
    }

    public void setCurrentTime(long j16) {
        l lVar = new l(this, j16);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            lVar.run();
        } else {
            post(lVar);
        }
    }

    public void setLyricObj(h1 h1Var) {
        this.f142007g = h1Var;
        invalidate();
    }

    public void setNormalTextSize(float f16) {
        this.f142014q = f16;
    }

    public void setTimeTextColor(int i16) {
        this.f142021x = i16;
        postInvalidate();
    }

    public MusicPlayerLyricView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f142008h = new ArrayList();
        this.f142009i = new TextPaint();
        this.f142010m = new TextPaint();
        this.f142015r = 256;
        this.f142018u = 256;
        this.f142020w = 256;
        this.f142006J = (int) this.f142014q;
        this.K = 0;
        this.L = false;
        this.M = is4.a.b(a3.f181960a, 24);
        this.N = is4.a.b(a3.f181960a, 52);
        this.R = new m(this);
        this.S = new n(this);
        h(attributeSet);
    }
}
