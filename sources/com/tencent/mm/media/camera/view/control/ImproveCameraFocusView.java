package com.tencent.mm.media.camera.view.control;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import fm0.c;
import fm0.h;
import fm0.i;
import fm0.k;
import fm0.m;
import is4.a;
import kotlin.Metadata;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.l;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB%\b\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u00a2\u0006\u0004\b\u001b\u0010\u001eJ\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0016R\"\u0010\u0012\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/media/camera/view/control/ImproveCameraFocusView;", "Landroid/view/View;", "Lfm0/i;", "Loh5/l;", "", "getLineHeight", "", "color", "Loh5/f0;", "setFocusColor", "orientation", "setOrientation", "o", "I", "getViewWidth", "()I", "setViewWidth", "(I)V", "viewWidth", "p", "getViewHeight", "setViewHeight", "viewHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ImproveCameraFocusView extends View implements i {
    public ValueAnimator A;
    public boolean B;
    public int C;

    /* renamed from: d */
    public int f64904d;

    /* renamed from: e */
    public final Paint f64905e;

    /* renamed from: f */
    public boolean f64906f;

    /* renamed from: g */
    public boolean f64907g;

    /* renamed from: h */
    public boolean f64908h;

    /* renamed from: i */
    public boolean f64909i;

    /* renamed from: m */
    public long f64910m;

    /* renamed from: n */
    public long f64911n;

    /* renamed from: o, reason: from kotlin metadata */
    public int viewWidth;

    /* renamed from: p, reason: from kotlin metadata */
    public int viewHeight;

    /* renamed from: q */
    public int f64914q;

    /* renamed from: r */
    public int f64915r;

    /* renamed from: s */
    public int f64916s;

    /* renamed from: t */
    public boolean f64917t;

    /* renamed from: u */
    public float f64918u;

    /* renamed from: v */
    public float f64919v;

    /* renamed from: w */
    public boolean f64920w;

    /* renamed from: x */
    public boolean f64921x;

    /* renamed from: y */
    public final x0 f64922y;

    /* renamed from: z */
    public q2 f64923z;

    public ImproveCameraFocusView(Context context) {
        super(context);
        this.f64904d = Color.parseColor("#FFFFFFFF");
        this.f64905e = new Paint();
        this.f64922y = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
    }

    private final l getLineHeight() {
        int i16 = this.C;
        if (i16 == 90 || i16 == 270) {
            float f16 = this.f64918u;
            float f17 = this.f64919v;
            return new l(Float.valueOf(f16 - f17), Float.valueOf(f16 + f17));
        }
        float f18 = this.f64918u;
        float f19 = this.f64919v;
        return new l(Float.valueOf(f18 + f19), Float.valueOf(f18 - f19));
    }

    @Override // fm0.i
    public void a(float f16, h hVar) {
        m2.j("MicroMsg.ImproveCameraFocusView", "showExpoLine >> mStayPeriod: " + this.f64908h + ", " + f16 + ", " + this.f64919v + '\uff0c' + this.f64920w, null);
        if (!this.f64921x && this.f64908h) {
            if (f16 == 0.0f) {
                if (this.f64919v == 0.0f) {
                    d();
                    this.f64917t = true;
                    return;
                }
            }
        }
        if (this.f64908h) {
            if (!(f16 == this.f64919v) && !this.f64920w) {
                d();
                this.f64920w = true;
                this.f64917t = true;
                float f17 = this.f64919v;
                float f18 = f16 - f17;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.A = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration(50L);
                }
                ValueAnimator valueAnimator = this.A;
                if (valueAnimator != null) {
                    valueAnimator.setInterpolator(new AccelerateInterpolator());
                }
                ValueAnimator valueAnimator2 = this.A;
                if (valueAnimator2 != null) {
                    valueAnimator2.addUpdateListener(new fm0.l(this, f17, f18));
                }
                ValueAnimator valueAnimator3 = this.A;
                if (valueAnimator3 != null) {
                    valueAnimator3.addListener(new m(this, hVar));
                }
                ValueAnimator valueAnimator4 = this.A;
                if (valueAnimator4 != null) {
                    valueAnimator4.start();
                    return;
                }
                return;
            }
        }
        if (hVar != null) {
            ((c) hVar).a(false);
        }
    }

    @Override // fm0.i
    public void b(float f16, float f17, boolean z16) {
        m2.j("MicroMsg.ImproveCameraFocusView", "doAnimation >> " + f16 + ", " + f17 + ", " + z16, null);
        reset();
        this.B = z16;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            m2.e("MicroMsg.ImproveCameraFocusView", "LayoutParams is not MarginLayoutParams! use doAimation()", null);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = ((int) f16) - (this.viewWidth / 2);
        marginLayoutParams.topMargin = ((int) f17) - (this.viewHeight / 2);
        setLayoutParams(layoutParams);
        setVisibility(0);
        this.f64906f = true;
        this.f64907g = false;
        this.f64908h = false;
        this.f64909i = false;
        this.f64910m = System.currentTimeMillis();
        invalidate();
    }

    @Override // fm0.i
    public void c(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        this.viewWidth = i16;
        this.viewHeight = i17;
        this.f64914q = i16 / 2;
        int i18 = i17 / 2;
        this.f64915r = i18;
        this.f64918u = i18 / 2.0f;
        this.f64916s = a.b(getContext(), 1);
        int i19 = this.f64904d;
        Paint paint = this.f64905e;
        paint.setColor(i19);
        paint.setStrokeWidth(this.f64916s);
        setLayerType(1, null);
    }

    public final void d() {
        q2 q2Var = this.f64923z;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f64923z = null;
        this.f64923z = kotlinx.coroutines.l.d(this.f64922y, null, null, new k(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0460  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.media.camera.view.control.ImproveCameraFocusView.draw(android.graphics.Canvas):void");
    }

    public final int getViewHeight() {
        return this.viewHeight;
    }

    public final int getViewWidth() {
        return this.viewWidth;
    }

    @Override // fm0.i
    public void reset() {
        this.f64920w = false;
        this.f64917t = false;
        q2 q2Var = this.f64923z;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f64923z = null;
        this.f64919v = 0.0f;
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A = null;
        this.f64911n = 0L;
        this.f64921x = false;
    }

    @Override // fm0.i
    public void setFocusColor(int i16) {
        if (i16 != 0) {
            this.f64904d = i16;
            this.f64905e.setColor(i16);
        }
    }

    @Override // fm0.i
    public void setOrientation(int i16) {
        m2.j("MicroMsg.ImproveCameraFocusView", "setCurrentOrientation >> " + i16, null);
        if (this.C != i16) {
            this.C = i16;
        }
    }

    public final void setViewHeight(int i16) {
        this.viewHeight = i16;
    }

    public final void setViewWidth(int i16) {
        this.viewWidth = i16;
    }

    public ImproveCameraFocusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64904d = Color.parseColor("#FFFFFFFF");
        this.f64905e = new Paint();
        this.f64922y = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
    }

    public ImproveCameraFocusView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64904d = Color.parseColor("#FFFFFFFF");
        this.f64905e = new Paint();
        this.f64922y = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
    }
}
