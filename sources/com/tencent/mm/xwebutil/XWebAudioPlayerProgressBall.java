package com.tencent.mm.xwebutil;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class XWebAudioPlayerProgressBall extends View {

    /* renamed from: d */
    public int f201439d;

    /* renamed from: e */
    public float f201440e;

    /* renamed from: f */
    public float f201441f;

    /* renamed from: g */
    public float f201442g;

    /* renamed from: h */
    public boolean f201443h;

    /* renamed from: i */
    public final int[] f201444i;

    /* renamed from: m */
    public final Paint f201445m;

    /* renamed from: n */
    public y f201446n;

    public XWebAudioPlayerProgressBall(Context context, AttributeSet attributeSet) {
        Resources resources;
        DisplayMetrics displayMetrics;
        super(context, attributeSet);
        this.f201439d = 0;
        this.f201440e = 0.0f;
        this.f201441f = 0.0f;
        this.f201442g = 0.0f;
        this.f201443h = false;
        this.f201444i = new int[2];
        Paint paint = new Paint();
        this.f201445m = paint;
        this.f201446n = null;
        Context context2 = getContext();
        int iApplyDimension = 8;
        if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            iApplyDimension = (int) TypedValue.applyDimension(1, 8, displayMetrics);
        }
        this.f201441f = iApplyDimension;
        paint.setAntiAlias(true);
        paint.setColor(-1);
    }

    public boolean a(float f16, boolean z16) {
        y yVar;
        long width = this.f201439d - getWidth();
        if (width <= 0) {
            return false;
        }
        if (this.f201443h && !z16) {
            return false;
        }
        if (f16 < 0.0f) {
            this.f201440e = 0.0f;
        } else if (f16 > 1.0f) {
            this.f201440e = 1.0f;
        } else {
            this.f201440e = f16;
        }
        setTranslationX(this.f201440e * width);
        if (!z16 || (yVar = this.f201446n) == null) {
            return true;
        }
        XWebAudioPlayerProgress xWebAudioPlayerProgress = (XWebAudioPlayerProgress) yVar;
        xWebAudioPlayerProgress.f201432f.setText(xWebAudioPlayerProgress.a((long) (this.f201440e * xWebAudioPlayerProgress.f201431e)));
        return true;
    }

    public int getTotalLength() {
        return this.f201439d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f201441f, this.f201445m);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xwebutil.XWebAudioPlayerProgressBall.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOperationCallback(y yVar) {
        this.f201446n = yVar;
    }

    public void setTotalLength(int i16) {
        if (this.f201439d != i16) {
            m2.j("XFilesAudioPlayerProgressBall", "setTotalLength " + i16, null);
            this.f201439d = i16;
            a(this.f201440e, false);
        }
    }

    public XWebAudioPlayerProgressBall(Context context, AttributeSet attributeSet, int i16) {
        Resources resources;
        DisplayMetrics displayMetrics;
        super(context, attributeSet, i16);
        this.f201439d = 0;
        this.f201440e = 0.0f;
        this.f201441f = 0.0f;
        this.f201442g = 0.0f;
        this.f201443h = false;
        this.f201444i = new int[2];
        Paint paint = new Paint();
        this.f201445m = paint;
        this.f201446n = null;
        Context context2 = getContext();
        int iApplyDimension = 8;
        if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            iApplyDimension = (int) TypedValue.applyDimension(1, 8, displayMetrics);
        }
        this.f201441f = iApplyDimension;
        paint.setAntiAlias(true);
        paint.setColor(-1);
    }
}
