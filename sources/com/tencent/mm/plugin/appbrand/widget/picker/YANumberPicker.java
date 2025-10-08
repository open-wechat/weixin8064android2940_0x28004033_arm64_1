package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.widget.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import ke1.d0;
import ke1.e0;
import ke1.f;
import ke1.f0;
import ke1.g0;
import ke1.h0;
import ke1.i0;
import yc.a;

/* loaded from: classes12.dex */
public class YANumberPicker extends View {
    public int A;
    public int A1;
    public int B;
    public float B1;
    public int C;
    public float C1;
    public int D;
    public float D1;
    public int E;
    public boolean E1;
    public int F;
    public int F1;
    public int G;
    public int G1;
    public int H;
    public int H1;
    public String I;
    public float I1;

    /* renamed from: J, reason: collision with root package name */
    public String f86561J;
    public float J1;
    public String K;
    public float K1;
    public String L;
    public int L1;
    public float M;
    public int M1;
    public float N;
    public int N1;
    public int O1;
    public float P;
    public int P1;
    public float Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: d, reason: collision with root package name */
    public int f86562d;

    /* renamed from: e, reason: collision with root package name */
    public int f86563e;

    /* renamed from: f, reason: collision with root package name */
    public int f86564f;

    /* renamed from: g, reason: collision with root package name */
    public int f86565g;

    /* renamed from: h, reason: collision with root package name */
    public int f86566h;

    /* renamed from: i, reason: collision with root package name */
    public int f86567i;

    /* renamed from: l1, reason: collision with root package name */
    public VelocityTracker f86568l1;

    /* renamed from: m, reason: collision with root package name */
    public int f86569m;

    /* renamed from: n, reason: collision with root package name */
    public int f86570n;

    /* renamed from: o, reason: collision with root package name */
    public int f86571o;

    /* renamed from: p, reason: collision with root package name */
    public int f86572p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f86573p0;

    /* renamed from: p1, reason: collision with root package name */
    public final Paint f86574p1;

    /* renamed from: q, reason: collision with root package name */
    public int f86575q;

    /* renamed from: q1, reason: collision with root package name */
    public final TextPaint f86576q1;

    /* renamed from: r, reason: collision with root package name */
    public int f86577r;

    /* renamed from: r1, reason: collision with root package name */
    public final Paint f86578r1;

    /* renamed from: s, reason: collision with root package name */
    public int f86579s;

    /* renamed from: s1, reason: collision with root package name */
    public String[] f86580s1;

    /* renamed from: t, reason: collision with root package name */
    public int f86581t;

    /* renamed from: t1, reason: collision with root package name */
    public CharSequence[] f86582t1;

    /* renamed from: u, reason: collision with root package name */
    public int f86583u;

    /* renamed from: u1, reason: collision with root package name */
    public CharSequence[] f86584u1;

    /* renamed from: v, reason: collision with root package name */
    public int f86585v;

    /* renamed from: v1, reason: collision with root package name */
    public q3 f86586v1;

    /* renamed from: w, reason: collision with root package name */
    public int f86587w;

    /* renamed from: w1, reason: collision with root package name */
    public Handler f86588w1;

    /* renamed from: x, reason: collision with root package name */
    public int f86589x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f86590x0;

    /* renamed from: x1, reason: collision with root package name */
    public g0 f86591x1;

    /* renamed from: y, reason: collision with root package name */
    public int f86592y;

    /* renamed from: y0, reason: collision with root package name */
    public s f86593y0;

    /* renamed from: y1, reason: collision with root package name */
    public int f86594y1;

    /* renamed from: z, reason: collision with root package name */
    public int f86595z;

    /* renamed from: z1, reason: collision with root package name */
    public int f86596z1;

    public YANumberPicker(Context context) {
        super(context);
        this.f86562d = -13421773;
        this.f86563e = -695533;
        this.f86564f = -695533;
        this.f86565g = 0;
        this.f86566h = 0;
        this.f86567i = 0;
        this.f86569m = 0;
        this.f86570n = 0;
        this.f86571o = 0;
        this.f86572p = 0;
        this.f86575q = 0;
        this.f86577r = 0;
        this.f86579s = -695533;
        this.f86581t = 2;
        this.f86583u = 0;
        this.f86585v = 0;
        this.f86587w = 3;
        this.f86589x = -1;
        this.f86592y = -1;
        this.f86595z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 150;
        this.H = 8;
        this.M = 1.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.R = true;
        this.S = true;
        this.T = false;
        this.U = false;
        this.V = true;
        this.W = false;
        this.f86573p0 = false;
        this.f86590x0 = true;
        this.f86574p1 = new Paint();
        this.f86576q1 = new TextPaint();
        this.f86578r1 = new Paint();
        this.f86594y1 = 0;
        this.B1 = 0.0f;
        this.C1 = 0.0f;
        this.D1 = 0.0f;
        this.E1 = false;
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = 0;
        this.P1 = 0;
        k(context);
    }

    public static void a(YANumberPicker yANumberPicker, int i16, int i17, Object obj) {
        g0 g0Var;
        yANumberPicker.n(0);
        if (i16 != i17 && ((obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) && (g0Var = yANumberPicker.f86591x1) != null)) {
            int i18 = yANumberPicker.f86595z;
            ((f) g0Var).a(yANumberPicker, i16 + i18, i18 + i17);
        }
        yANumberPicker.F = i17;
        if (yANumberPicker.W) {
            yANumberPicker.W = false;
            yANumberPicker.c(yANumberPicker.getPickedIndexRelativeToRaw() - yANumberPicker.f86589x, false);
            yANumberPicker.S = false;
            yANumberPicker.postInvalidate();
        }
    }

    private TextUtils.TruncateAt getEllipsizeType() {
        String str = this.f86561J;
        str.getClass();
        switch (str) {
            case "middle":
                return TextUtils.TruncateAt.MIDDLE;
            case "end":
                return TextUtils.TruncateAt.END;
            case "start":
                return TextUtils.TruncateAt.START;
            default:
                throw new IllegalArgumentException("Illegal text ellipsize type.");
        }
    }

    public final void b() {
        int iFloor = (int) Math.floor(this.N1 / this.H1);
        this.L1 = iFloor;
        this.M1 = -(this.N1 - (iFloor * this.H1));
    }

    public final void c(int i16, boolean z16) {
        int i17 = i16 - ((this.f86587w - 1) / 2);
        this.L1 = i17;
        int oneRecycleSize = getOneRecycleSize();
        if (oneRecycleSize <= 0) {
            i17 = 0;
        } else if (z16 && (i17 = i17 % oneRecycleSize) < 0) {
            i17 += oneRecycleSize;
        }
        this.L1 = i17;
        int i18 = this.H1;
        if (i18 == 0) {
            this.T = true;
            return;
        }
        this.N1 = i18 * i17;
        if ((i17 + (this.f86587w / 2)) % getOneRecycleSize() < 0) {
            getOneRecycleSize();
        }
        b();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.H1 != 0 && this.f86593y0.f6779a.computeScrollOffset()) {
            this.N1 = this.f86593y0.b();
            b();
            postInvalidate();
        }
    }

    public final int d(Context context, float f16) {
        return (int) ((f16 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int e(float f16, int i16, int i17) {
        int i18 = (i16 & (-16777216)) >>> 24;
        int i19 = (i16 & 16711680) >>> 16;
        int i26 = (i16 & 65280) >>> 8;
        return ((int) (((i16 & 255) >>> 0) + ((((i17 & 255) >>> 0) - r9) * f16))) | (((int) (i18 + (((((-16777216) & i17) >>> 24) - i18) * f16))) << 24) | (((int) (i19 + ((((16711680 & i17) >>> 16) - i19) * f16))) << 16) | (((int) (i26 + ((((65280 & i17) >>> 8) - i26) * f16))) << 8);
    }

    public final int f(CharSequence[] charSequenceArr, Paint paint) {
        if (charSequenceArr == null) {
            return 0;
        }
        int iMax = 0;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence != null) {
                iMax = Math.max(i(charSequence, paint), iMax);
            }
        }
        return iMax;
    }

    public final Message g(int i16, int i17, int i18, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i16;
        messageObtain.arg1 = i17;
        messageObtain.arg2 = i18;
        messageObtain.obj = obj;
        return messageObtain;
    }

    public String getContentByCurrValue() {
        return this.f86580s1[getValue() - this.f86595z];
    }

    public String[] getDisplayedValues() {
        return this.f86580s1;
    }

    public int getMaxValue() {
        return this.A;
    }

    public int getMinValue() {
        return this.f86595z;
    }

    public int getOneRecycleSize() {
        return (this.f86592y - this.f86589x) + 1;
    }

    public int getPickedIndexRelativeToRaw() {
        int i16 = this.M1;
        if (i16 == 0) {
            return j(this.N1);
        }
        int i17 = this.H1;
        return i16 < (-i17) / 2 ? j(this.N1 + i17 + i16) : j(this.N1 + i16);
    }

    public int getRawContentSize() {
        String[] strArr = this.f86580s1;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public int getValue() {
        return getPickedIndexRelativeToRaw() + this.f86595z;
    }

    public boolean getWrapSelectorWheel() {
        return this.S;
    }

    public boolean getWrapSelectorWheelAbsolutely() {
        return this.S && this.V;
    }

    public final float h(Paint.FontMetrics fontMetrics) {
        if (fontMetrics == null) {
            return 0.0f;
        }
        return Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
    }

    public final int i(CharSequence charSequence, Paint paint) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        return (int) (paint.measureText(charSequence.toString()) + 0.5f);
    }

    public final int j(int i16) {
        int i17 = this.H1;
        int i18 = 0;
        if (i17 == 0) {
            return 0;
        }
        int i19 = (i16 / i17) + (this.f86587w / 2);
        int oneRecycleSize = getOneRecycleSize();
        boolean z16 = this.S && this.V;
        if (oneRecycleSize > 0) {
            if (z16 && (i19 = i19 % oneRecycleSize) < 0) {
                i19 += oneRecycleSize;
            }
            i18 = i19;
        }
        if (i18 >= 0 && i18 < getOneRecycleSize()) {
            return i18 + this.f86589x;
        }
        throw new IllegalArgumentException("getWillPickIndexByGlobalY illegal index : " + i18 + " getOneRecycleSize() : " + getOneRecycleSize() + " mWrapSelectorWheel : " + this.S);
    }

    public final void k(Context context) {
        this.f86593y0 = new s(context, null);
        this.G = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.H = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.f86565g == 0) {
            this.f86565g = p(context, 13.0f);
        }
        if (this.f86566h == 0) {
            this.f86566h = p(context, 15.0f);
        }
        if (this.f86567i == 0) {
            this.f86567i = p(context, 14.0f);
        }
        if (this.f86571o == 0) {
            this.f86571o = d(context, 8.0f);
        }
        if (this.f86572p == 0) {
            this.f86572p = d(context, 8.0f);
        }
        int i16 = this.f86579s;
        Paint paint = this.f86574p1;
        paint.setColor(i16);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f86581t);
        int i17 = this.f86562d;
        TextPaint textPaint = this.f86576q1;
        textPaint.setColor(i17);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i18 = this.f86564f;
        Paint paint2 = this.f86578r1;
        paint2.setColor(i18);
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(this.f86567i);
        int i19 = this.f86587w;
        if (i19 % 2 == 0) {
            this.f86587w = i19 + 1;
        }
        int i26 = this.f86589x;
        if (i26 == -1 || this.f86592y == -1) {
            if (this.f86580s1 == null) {
                this.f86580s1 = new String[]{"0"};
            }
            String[] strArr = this.f86580s1;
            this.V = strArr.length > this.f86587w;
            if (i26 == -1) {
                this.f86589x = 0;
            }
            if (this.f86592y == -1) {
                this.f86592y = strArr.length - 1;
            }
            o(this.f86589x, this.f86592y, false);
        }
        this.f86586v1 = new d0(this, "HandlerThread-For-Refreshing");
        this.f86588w1 = new e0(this);
    }

    public final void l(Context context, AttributeSet attributeSet) {
        String[] strArr;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f433690a);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i16 = 0; i16 < indexCount; i16++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i16);
            if (index == 17) {
                this.f86587w = typedArrayObtainStyledAttributes.getInt(index, 3);
            } else if (index == 3) {
                this.f86579s = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == 4) {
                this.f86581t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 2);
            } else if (index == 5) {
                this.f86583u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == 6) {
                this.f86585v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == 19) {
                CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(index);
                if (textArray == null) {
                    strArr = null;
                } else {
                    String[] strArr2 = new String[textArray.length];
                    for (int i17 = 0; i17 < textArray.length; i17++) {
                        strArr2[i17] = textArray[i17].toString();
                    }
                    strArr = strArr2;
                }
                this.f86580s1 = strArr;
            } else if (index == 21) {
                this.f86562d = typedArrayObtainStyledAttributes.getColor(index, -13421773);
            } else if (index == 22) {
                this.f86563e = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == 20) {
                this.f86564f = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == 25) {
                this.f86565g = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, p(context, 13.0f));
            } else if (index == 26) {
                this.f86566h = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, p(context, 15.0f));
            } else if (index == 24) {
                this.f86567i = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, p(context, 14.0f));
            } else if (index == 14) {
                this.f86589x = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 13) {
                this.f86592y = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 27) {
                this.S = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 18) {
                this.R = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 8) {
                this.I = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == 0) {
                this.L = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == 7) {
                this.K = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == 12) {
                this.f86571o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, d(context, 8.0f));
            } else if (index == 11) {
                this.f86572p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, d(context, 8.0f));
            } else if (index == 10) {
                this.f86575q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, d(context, 2.0f));
            } else if (index == 9) {
                this.f86577r = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, d(context, 5.0f));
            } else if (index == 1) {
                this.f86582t1 = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == 2) {
                this.f86584u1 = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == 16) {
                this.f86573p0 = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == 15) {
                this.f86590x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 23) {
                this.f86561J = typedArrayObtainStyledAttributes.getString(index);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int m(int i16) {
        if (this.S && this.V) {
            return i16;
        }
        int i17 = this.A1;
        return (i16 >= i17 && i16 <= (i17 = this.f86596z1)) ? i16 : i17;
    }

    public final void n(int i16) {
        if (this.f86594y1 == i16) {
            return;
        }
        this.f86594y1 = i16;
    }

    public void o(int i16, int i17, boolean z16) {
        if (i16 > i17) {
            throw new IllegalArgumentException("minShowIndex should be less than maxShowIndex, minShowIndex is " + i16 + ", maxShowIndex is " + i17 + ".");
        }
        String[] strArr = this.f86580s1;
        if (strArr == null) {
            throw new IllegalArgumentException("mDisplayedValues should not be null, you need to set mDisplayedValues first.");
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("minShowIndex should not be less than 0, now minShowIndex is " + i16);
        }
        if (i16 > strArr.length - 1) {
            throw new IllegalArgumentException("minShowIndex should not be greater than (mDisplayedValues.length - 1), now (mDisplayedValues.length - 1) is " + (this.f86580s1.length - 1) + " minShowIndex is " + i16);
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("maxShowIndex should not be less than 0, now maxShowIndex is " + i17);
        }
        if (i17 > strArr.length - 1) {
            throw new IllegalArgumentException("maxShowIndex should not be greater than (mDisplayedValues.length - 1), now (mDisplayedValues.length - 1) is " + (this.f86580s1.length - 1) + " maxShowIndex is " + i17);
        }
        this.f86589x = i16;
        this.f86592y = i17;
        if (z16) {
            this.F = i16 + 0;
            c(0, this.S && this.V);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f86586v1 == null) {
            this.f86586v1 = new d0(this, "HandlerThread-For-Refreshing");
            this.f86588w1 = new e0(this);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f86586v1.quit();
        this.f86588w1 = null;
        if (this.H1 == 0) {
            return;
        }
        if (!this.f86593y0.c()) {
            this.f86593y0.a();
            this.N1 = this.f86593y0.b();
            b();
            int i16 = this.M1;
            if (i16 != 0) {
                int i17 = this.H1;
                if (i16 < (-i17) / 2) {
                    this.N1 = this.N1 + i17 + i16;
                } else {
                    this.N1 += i16;
                }
                b();
            }
            n(0);
        }
        int iJ = j(this.N1);
        int i18 = this.F;
        if (iJ != i18 && this.f86573p0) {
            try {
                g0 g0Var = this.f86591x1;
                if (g0Var != null) {
                    int i19 = this.f86595z;
                    ((f) g0Var).a(this, i18 + i19, i19 + iJ);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.YANumberPicker", e16, "", new Object[0]);
            }
        }
        this.F = iJ;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f16;
        float f17;
        float f18;
        int iE;
        super.onDraw(canvas);
        float f19 = 0.0f;
        int i16 = 0;
        while (true) {
            if (i16 >= this.f86587w + 1) {
                break;
            }
            float f26 = this.M1 + (this.H1 * i16);
            int i17 = this.L1 + i16;
            int oneRecycleSize = getOneRecycleSize();
            boolean z16 = this.S && this.V;
            if (oneRecycleSize <= 0) {
                i17 = 0;
            } else if (z16 && (i17 = i17 % oneRecycleSize) < 0) {
                i17 += oneRecycleSize;
            }
            int i18 = this.f86587w / 2;
            if (i16 == i18) {
                f18 = (this.M1 + r0) / this.H1;
                iE = e(f18, this.f86562d, this.f86563e);
                float f27 = this.f86565g;
                f16 = f27 + ((this.f86566h - f27) * f18);
                float f28 = this.N;
                f17 = f28 + ((this.P - f28) * f18);
            } else if (i16 == i18 + 1) {
                float f29 = 1.0f - f19;
                int iE2 = e(f29, this.f86562d, this.f86563e);
                float f36 = this.f86565g;
                float f37 = f36 + ((this.f86566h - f36) * f29);
                float f38 = this.N;
                float f39 = f38 + ((this.P - f38) * f29);
                f18 = f19;
                iE = iE2;
                f16 = f37;
                f17 = f39;
            } else {
                int i19 = this.f86562d;
                f16 = this.f86565g;
                f17 = this.N;
                f18 = f19;
                iE = i19;
            }
            TextPaint textPaint = this.f86576q1;
            textPaint.setColor(iE);
            textPaint.setTextSize(f16);
            if (i17 >= 0 && i17 < getOneRecycleSize()) {
                CharSequence charSequenceEllipsize = this.f86580s1[i17 + this.f86589x];
                if (this.f86561J != null) {
                    charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, getWidth() - (this.f86577r * 2), getEllipsizeType());
                }
                canvas.drawText(charSequenceEllipsize.toString(), this.K1, f26 + (this.H1 / 2) + f17, textPaint);
            } else if (!TextUtils.isEmpty(this.K)) {
                canvas.drawText(this.K, this.K1, f26 + (this.H1 / 2) + f17, textPaint);
            }
            i16++;
            f19 = f18;
        }
        if (this.R) {
            float paddingLeft = getPaddingLeft() + this.f86583u;
            float f46 = this.I1;
            float paddingRight = (this.F1 - getPaddingRight()) - this.f86585v;
            float f47 = this.I1;
            Paint paint = this.f86574p1;
            canvas.drawLine(paddingLeft, f46, paddingRight, f47, paint);
            canvas.drawLine(getPaddingLeft() + this.f86583u, this.J1, (this.F1 - getPaddingRight()) - this.f86585v, this.J1, paint);
        }
        if (TextUtils.isEmpty(this.I)) {
            return;
        }
        canvas.drawText(this.I, this.K1 + ((this.B + this.f86569m) / 2) + this.f86571o, ((this.I1 + this.J1) / 2.0f) + this.Q, this.f86578r1);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        r(false);
        int mode = View.MeasureSpec.getMode(i16);
        this.O1 = mode;
        int size = View.MeasureSpec.getSize(i16);
        if (mode != 1073741824) {
            int paddingLeft = getPaddingLeft() + getPaddingRight() + Math.max(this.D, Math.max(this.B, this.E) + (((Math.max(this.f86569m, this.f86570n) != 0 ? this.f86571o : 0) + Math.max(this.f86569m, this.f86570n) + (Math.max(this.f86569m, this.f86570n) == 0 ? 0 : this.f86572p) + (this.f86577r * 2)) * 2));
            size = mode == Integer.MIN_VALUE ? Math.min(paddingLeft, size) : paddingLeft;
        }
        int mode2 = View.MeasureSpec.getMode(i17);
        this.P1 = mode2;
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode2 != 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom() + (this.f86587w * (this.C + (this.f86575q * 2)));
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(paddingTop, size2) : paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSizeChanged(int r3, int r4, int r5, int r6) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.picker.YANumberPicker.onSizeChanged(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.picker.YANumberPicker.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final int p(Context context, float f16) {
        return (int) ((f16 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.view.View
    public void postInvalidate() {
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            super.postInvalidate();
        }
    }

    public void q() {
        s sVar = this.f86593y0;
        if (sVar == null || sVar.c()) {
            return;
        }
        s sVar2 = this.f86593y0;
        sVar2.d(0, sVar2.b(), 0, 0, 1);
        this.f86593y0.a();
        postInvalidate();
    }

    public final void r(boolean z16) {
        TextPaint textPaint = this.f86576q1;
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(this.f86566h);
        this.B = f(this.f86580s1, textPaint);
        this.D = f(this.f86582t1, textPaint);
        this.E = f(this.f86584u1, textPaint);
        textPaint.setTextSize(this.f86567i);
        this.f86570n = i(this.L, textPaint);
        textPaint.setTextSize(textSize);
        float textSize2 = textPaint.getTextSize();
        textPaint.setTextSize(this.f86566h);
        this.C = (int) ((textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) + 0.5d);
        textPaint.setTextSize(textSize2);
        if (z16) {
            if (this.O1 == Integer.MIN_VALUE || this.P1 == Integer.MIN_VALUE) {
                this.f86588w1.sendEmptyMessage(3);
            }
        }
    }

    public final void s() {
        this.f86596z1 = 0;
        this.A1 = (-this.f86587w) * this.H1;
        if (this.f86580s1 != null) {
            int oneRecycleSize = getOneRecycleSize();
            int i16 = this.f86587w;
            int i17 = this.H1;
            this.f86596z1 = ((oneRecycleSize - (i16 / 2)) - 1) * i17;
            this.A1 = (-(i16 / 2)) * i17;
        }
    }

    public void setContentTextTypeface(Typeface typeface) {
        this.f86576q1.setTypeface(typeface);
    }

    public void setDisplayedValues(String[] strArr) {
        q3 q3Var = this.f86586v1;
        if (q3Var != null) {
            q3Var.removeMessages(1);
        }
        q();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        if ((this.A - this.f86595z) + 1 > strArr.length) {
            throw new IllegalArgumentException("mMaxValue - mMinValue + 1 should not be greater than mDisplayedValues.length, now ((mMaxValue - mMinValue + 1) is " + ((this.A - this.f86595z) + 1) + " newDisplayedValues.length is " + strArr.length + ", you need to set MaxValue and MinValue before setDisplayedValues(String[])");
        }
        this.f86580s1 = strArr;
        this.V = strArr.length > this.f86587w;
        r(true);
        this.F = this.f86589x + 0;
        c(0, this.S && this.V);
        postInvalidate();
        this.f86588w1.sendEmptyMessage(3);
    }

    public void setDividerColor(int i16) {
        if (this.f86579s == i16) {
            return;
        }
        this.f86579s = i16;
        this.f86574p1.setColor(i16);
        postInvalidate();
    }

    public void setDividerHeight(int i16) {
        if (i16 == this.f86581t) {
            return;
        }
        this.f86581t = i16;
        this.f86574p1.setStrokeWidth(i16);
        postInvalidate();
    }

    public void setEllipsizeType(String str) {
        String[] strArr = {"end", "middle", "start"};
        for (int i16 = 0; i16 < 3; i16++) {
            if (strArr[i16].equals(str)) {
                this.f86561J = str;
                return;
            }
        }
        this.f86561J = "end";
    }

    public void setFriction(float f16) {
        if (f16 > 0.0f) {
            ViewConfiguration.get(getContext());
            this.M = ViewConfiguration.getScrollFriction() / f16;
        } else {
            throw new IllegalArgumentException("you should set a a positive float friction, now friction is " + f16);
        }
    }

    public void setHintText(String str) {
        String str2 = this.I;
        if (str2 == null ? str == null : str2.equals(str)) {
            return;
        }
        this.I = str;
        Paint paint = this.f86578r1;
        this.Q = h(paint.getFontMetrics());
        this.f86569m = i(this.I, paint);
        this.f86588w1.sendEmptyMessage(3);
    }

    public void setHintTextColor(int i16) {
        if (this.f86564f == i16) {
            return;
        }
        this.f86564f = i16;
        this.f86578r1.setColor(i16);
        postInvalidate();
    }

    public void setHintTextTypeface(Typeface typeface) {
        this.f86578r1.setTypeface(typeface);
    }

    public void setItemPaddingVertical(int i16) {
        if (this.f86575q == i16) {
            return;
        }
        this.f86575q = i16;
        postInvalidate();
    }

    public void setMaxValue(int i16) {
        String[] strArr = this.f86580s1;
        if (strArr == null) {
            throw new NullPointerException("mDisplayedValues should not be null");
        }
        int i17 = this.f86595z;
        if ((i16 - i17) + 1 > strArr.length) {
            throw new IllegalArgumentException("(maxValue - mMinValue + 1) should not be greater than mDisplayedValues.length now  (maxValue - mMinValue + 1) is " + ((i16 - this.f86595z) + 1) + " and mDisplayedValues.length is " + this.f86580s1.length);
        }
        this.A = i16;
        int i18 = this.f86589x;
        int i19 = (i16 - i17) + i18;
        this.f86592y = i19;
        o(i18, i19, true);
        s();
    }

    public void setMinValue(int i16) {
        this.f86595z = i16;
        this.f86589x = 0;
        s();
    }

    public void setNormalTextColor(int i16) {
        if (this.f86562d == i16) {
            return;
        }
        this.f86562d = i16;
        postInvalidate();
    }

    public void setOnScrollListener(f0 f0Var) {
    }

    public void setOnValueChangeListenerInScrolling(h0 h0Var) {
    }

    public void setOnValueChangedListener(g0 g0Var) {
        this.f86591x1 = g0Var;
    }

    public void setOnValueChangedListenerRelativeToRaw(i0 i0Var) {
    }

    public void setPickedIndexRelativeToMin(int i16) {
        if (i16 < 0 || i16 >= getOneRecycleSize()) {
            return;
        }
        this.F = this.f86589x + i16;
        c(i16, this.S && this.V);
        postInvalidate();
    }

    public void setPickedIndexRelativeToRaw(int i16) {
        int i17 = this.f86589x;
        if (i17 <= -1 || i17 > i16 || i16 > this.f86592y) {
            return;
        }
        this.F = i16;
        c(i16 - i17, this.S && this.V);
        postInvalidate();
    }

    public void setSelectedTextColor(int i16) {
        if (this.f86563e == i16) {
            return;
        }
        this.f86563e = i16;
        postInvalidate();
    }

    public void setValue(int i16) {
        int i17 = this.f86595z;
        if (i16 < i17) {
            throw new IllegalArgumentException("should not set a value less than mMinValue, value is " + i16);
        }
        if (i16 <= this.A) {
            setPickedIndexRelativeToRaw(i16 - i17);
        } else {
            throw new IllegalArgumentException("should not set a value greater than mMaxValue, value is " + i16);
        }
    }

    public void setWrapSelectorWheel(boolean z16) {
        if (this.S != z16) {
            if (z16) {
                this.S = z16;
                this.V = this.f86580s1.length > this.f86587w;
                postInvalidate();
            } else {
                if (this.f86594y1 != 0) {
                    this.W = true;
                    return;
                }
                c(getPickedIndexRelativeToRaw() - this.f86589x, false);
                this.S = false;
                postInvalidate();
            }
        }
    }

    public YANumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86562d = -13421773;
        this.f86563e = -695533;
        this.f86564f = -695533;
        this.f86565g = 0;
        this.f86566h = 0;
        this.f86567i = 0;
        this.f86569m = 0;
        this.f86570n = 0;
        this.f86571o = 0;
        this.f86572p = 0;
        this.f86575q = 0;
        this.f86577r = 0;
        this.f86579s = -695533;
        this.f86581t = 2;
        this.f86583u = 0;
        this.f86585v = 0;
        this.f86587w = 3;
        this.f86589x = -1;
        this.f86592y = -1;
        this.f86595z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 150;
        this.H = 8;
        this.M = 1.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.R = true;
        this.S = true;
        this.T = false;
        this.U = false;
        this.V = true;
        this.W = false;
        this.f86573p0 = false;
        this.f86590x0 = true;
        this.f86574p1 = new Paint();
        this.f86576q1 = new TextPaint();
        this.f86578r1 = new Paint();
        this.f86594y1 = 0;
        this.B1 = 0.0f;
        this.C1 = 0.0f;
        this.D1 = 0.0f;
        this.E1 = false;
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = 0;
        this.P1 = 0;
        l(context, attributeSet);
        k(context);
    }

    public YANumberPicker(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86562d = -13421773;
        this.f86563e = -695533;
        this.f86564f = -695533;
        this.f86565g = 0;
        this.f86566h = 0;
        this.f86567i = 0;
        this.f86569m = 0;
        this.f86570n = 0;
        this.f86571o = 0;
        this.f86572p = 0;
        this.f86575q = 0;
        this.f86577r = 0;
        this.f86579s = -695533;
        this.f86581t = 2;
        this.f86583u = 0;
        this.f86585v = 0;
        this.f86587w = 3;
        this.f86589x = -1;
        this.f86592y = -1;
        this.f86595z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 150;
        this.H = 8;
        this.M = 1.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.R = true;
        this.S = true;
        this.T = false;
        this.U = false;
        this.V = true;
        this.W = false;
        this.f86573p0 = false;
        this.f86590x0 = true;
        this.f86574p1 = new Paint();
        this.f86576q1 = new TextPaint();
        this.f86578r1 = new Paint();
        this.f86594y1 = 0;
        this.B1 = 0.0f;
        this.C1 = 0.0f;
        this.D1 = 0.0f;
        this.E1 = false;
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = 0;
        this.P1 = 0;
        l(context, attributeSet);
        k(context);
    }
}
