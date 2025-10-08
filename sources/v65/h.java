package v65;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import qq4.n;
import qq4.q;
import uj.o;

/* loaded from: classes13.dex */
public class h extends f {
    public long G;
    public final o H;
    public final PointF I;

    /* renamed from: J */
    public float f379557J;
    public float K;
    public boolean L;
    public boolean M;

    public h(Context context, q qVar) {
        super(context, qVar);
        this.G = -1L;
        this.H = new o(this);
        this.I = new PointF();
        this.f379557J = 0.0f;
        this.K = 0.0f;
        this.L = false;
        this.M = false;
    }

    @Override // v65.f
    public boolean e() {
        return true;
    }

    @Override // v65.f
    public boolean f() {
        return ((float) getRawImageRect().width()) / ((float) getRawImageRect().height()) < ((float) getBoardRect().width()) / ((float) getBoardRect().height());
    }

    @Override // v65.f
    public float getMinScale() {
        if (((n) getPresenter()).f().m() != gk.a.CROP_PHOTO) {
            return super.getMinScale();
        }
        float fWidth = getBoardRect().width() / getCurImageRect().width();
        float fHeight = getBoardRect().height() / getCurImageRect().height();
        if (fWidth <= fHeight) {
            fWidth = fHeight;
        }
        return fWidth * getCurScale();
    }

    @Override // v65.f
    public void h(MotionEvent motionEvent) {
        float x16 = motionEvent.getX(motionEvent.getPointerCount() - 1);
        float y16 = motionEvent.getY(motionEvent.getPointerCount() - 1);
        if (((n) getPresenter()).f339136h) {
            int actionMasked = motionEvent.getActionMasked();
            PointF pointF = this.I;
            o oVar = this.H;
            if (actionMasked == 0) {
                pointF.set(x16, y16);
                this.f379557J = 0.0f;
                this.K = getCurScale();
                ValueAnimator valueAnimator = oVar.f373386d;
                if (valueAnimator != null && (valueAnimator.isRunning() || oVar.f373386d.isStarted())) {
                    oVar.f373386d.cancel();
                }
                this.M = false;
            } else if (actionMasked == 1) {
                this.f379557J = 0.0f;
                if (this.M) {
                    oVar.a();
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f379557J = 0.0f;
                    this.K = getCurScale();
                } else if (actionMasked == 6) {
                    this.f379557J = 0.0f;
                    this.L = true;
                }
            } else {
                if (this.L) {
                    this.L = false;
                    return;
                }
                if (motionEvent.getPointerCount() == 2) {
                    if (!this.M) {
                        ((n) getPresenter()).f339145q++;
                    }
                    this.M = true;
                    float x17 = motionEvent.getX(0) - motionEvent.getX(1);
                    float y17 = motionEvent.getY(0) - motionEvent.getY(1);
                    float fSqrt = (float) Math.sqrt((x17 * x17) + (y17 * y17));
                    float f16 = this.f379557J;
                    if (f16 == 0.0f) {
                        this.f379557J = fSqrt;
                    } else {
                        float f17 = (fSqrt / f16) * this.K;
                        if (this.f379553x * 0.5f <= f17) {
                            float f18 = this.f379552w;
                            if (f17 > f18) {
                                f17 = ((f17 - f18) * 0.2f) + f18;
                            }
                            boolean z16 = ((float) (System.currentTimeMillis() - this.G)) >= 100.0f;
                            if (f.F != 1.0f && Math.abs(1.0f - f17) <= 0.005d && z16) {
                                this.G = System.currentTimeMillis();
                                performHapticFeedback(0, 3);
                            }
                            getMainMatrix().postScale(f17 / getCurScale(), f17 / getCurScale(), x16, y16);
                        }
                        oVar.f373358a = true;
                        k(x16, y16);
                        postInvalidate();
                    }
                    if (((n) getPresenter()).f().m() == gk.a.CROP_PHOTO && ((n) getPresenter()).f339153y != null) {
                        ((n) getPresenter()).f339153y.L3();
                    }
                } else if (motionEvent.getPointerCount() == 1 && this.f379554y) {
                    this.M = true;
                    oVar.f373358a = true;
                    k(x16, y16);
                    postInvalidate();
                }
            }
            pointF.x = x16;
            pointF.y = y16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(float r7, float r8) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v65.h.k(float, float):void");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(-16777216);
        Matrix matrix = this.f379539g;
        if (matrix != null) {
            this.f379537e.set(matrix);
            canvas.setMatrix(this.f379539g);
        } else {
            canvas.setMatrix(getMainMatrix());
        }
        canvas.save();
        canvas.clipRect(getAliveRect());
        Bitmap bitmap = ((n) getPresenter()).f339134f;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        canvas.restore();
        ((n) getPresenter()).p(canvas);
    }

    @Override // v65.f, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            o oVar = this.H;
            oVar.f373358a = true;
            oVar.a();
        }
    }
}
