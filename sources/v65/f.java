package v65;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.m2;
import qq4.n;
import qq4.q;
import vj.n9;

/* loaded from: classes13.dex */
public abstract class f extends View {
    public static float F = 1.0f;
    public int A;
    public boolean B;
    public Rect C;
    public boolean D;
    public final float[] E;

    /* renamed from: d */
    public ImageView.ScaleType f379536d;

    /* renamed from: e */
    public final Matrix f379537e;

    /* renamed from: f */
    public final Matrix f379538f;

    /* renamed from: g */
    public Matrix f379539g;

    /* renamed from: h */
    public final Rect f379540h;

    /* renamed from: i */
    public Rect f379541i;

    /* renamed from: m */
    public final Rect f379542m;

    /* renamed from: n */
    public final Rect f379543n;

    /* renamed from: o */
    public final Rect f379544o;

    /* renamed from: p */
    public Rect f379545p;

    /* renamed from: q */
    public Rect f379546q;

    /* renamed from: r */
    public final q f379547r;

    /* renamed from: s */
    public Runnable f379548s;

    /* renamed from: t */
    public float f379549t;

    /* renamed from: u */
    public float f379550u;

    /* renamed from: v */
    public float f379551v;

    /* renamed from: w */
    public float f379552w;

    /* renamed from: x */
    public float f379553x;

    /* renamed from: y */
    public boolean f379554y;

    /* renamed from: z */
    public int f379555z;

    public f(Context context, q qVar) {
        Rect rect;
        super(context);
        this.f379536d = ImageView.ScaleType.CENTER_INSIDE;
        this.f379551v = 1.0f;
        this.f379554y = true;
        this.f379555z = -1;
        this.A = -1;
        this.B = false;
        this.D = false;
        this.E = new float[9];
        this.f379547r = qVar;
        Matrix matrix = new Matrix();
        this.f379537e = matrix;
        this.f379538f = new Matrix();
        Rect rect2 = new Rect();
        this.f379540h = rect2;
        this.f379541i = new Rect();
        this.f379543n = new Rect();
        Rect rect3 = new Rect();
        this.f379542m = rect3;
        Rect rect4 = new Rect();
        this.f379544o = rect4;
        Bitmap bitmap = ((n) qVar).f339134f;
        if (bitmap != null) {
            rect3.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            rect2.set(rect3);
            rect4.set(rect3);
        }
        if (e() || (rect = ((n) qVar).f339130b.f383237f) == null) {
            return;
        }
        rect2.set(0, 0, rect.width(), rect.height());
        matrix.postTranslate(0.0f, rect.top);
    }

    public void a() {
        float fHeight;
        int iWidth;
        float fMax;
        float f16;
        int iWidth2;
        float f17;
        int iWidth3;
        m2.j("MicroMsg.BaseBoardView", "adaptImage execute guess only by first time", null);
        Rect rawImageRect = getRawImageRect();
        Matrix matrix = this.f379537e;
        if (c(matrix) % 180.0f == 0.0f) {
            fHeight = rawImageRect.width() * 1.0f;
            iWidth = rawImageRect.height();
        } else {
            fHeight = rawImageRect.height() * 1.0f;
            iWidth = rawImageRect.width();
        }
        float f18 = fHeight / iWidth;
        float fWidth = (getBoardRect().width() * 1.0f) / getBoardRect().height();
        float fWidth2 = f18 < fWidth ? getBoardRect().width() / f18 : getBoardRect().height();
        ImageView.ScaleType scaleType = this.f379536d;
        if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fWidth3 = (f18 < fWidth ? getBoardRect().width() : getBoardRect().width()) / f18;
            if (c(matrix) % 180.0f == 0.0f) {
                f17 = fWidth3 * 1.0f;
                iWidth3 = rawImageRect.height();
            } else {
                f17 = fWidth3 * 1.0f;
                iWidth3 = rawImageRect.width();
            }
            fMax = f17 / iWidth3;
        } else {
            fMax = scaleType == ImageView.ScaleType.CENTER_CROP ? Math.max((getBoardRect().width() * 1.0f) / rawImageRect.width(), (getBoardRect().height() * 1.0f) / rawImageRect.height()) : 1.0f;
        }
        if (c(matrix) % 180.0f == 0.0f) {
            f16 = fWidth2 * 1.0f;
            iWidth2 = rawImageRect.height();
        } else {
            f16 = fWidth2 * 1.0f;
            iWidth2 = rawImageRect.width();
        }
        float f19 = f16 / iWidth2;
        matrix.postScale(fMax, fMax, rawImageRect.centerX(), rawImageRect.centerY());
        RectF curImageRect = getCurImageRect();
        int iCenterX = (int) curImageRect.centerX();
        int iCenterY = (int) curImageRect.centerY();
        int iCenterX2 = getBoardRect().centerX() - iCenterX;
        int boardRectCenterY = getBoardRectCenterY() - iCenterY;
        if (f18 < fWidth) {
            boardRectCenterY = (int) ((fMax - 1.0f) * iCenterY);
        }
        matrix.postTranslate(iCenterX2, boardRectCenterY);
        Matrix matrix2 = this.f379538f;
        matrix2.set(matrix);
        this.f379552w = d(matrix2) * 3.0f;
        this.f379553x = d(matrix2) * F;
        if (this.f379552w < f19) {
            this.f379552w = f19 * 1.2f;
        }
    }

    public void b(e eVar, float f16, boolean z16) {
        float fHeight;
        float fWidth;
        float fWidth2;
        float f17;
        float fWidth3;
        m2.j("MicroMsg.BaseBoardView", "adaptImageWithAnim", null);
        RectF curImageRect = getCurImageRect();
        int iCenterX = (int) curImageRect.centerX();
        int iCenterY = (int) curImageRect.centerY();
        int iCenterX2 = getBoardRect().centerX() - iCenterX;
        this.B = !z16;
        int boardRectCenterY = getBoardRectCenterY() - iCenterY;
        float f18 = f16 % 180.0f;
        if (f18 == 0.0f) {
            fHeight = curImageRect.width() * 1.0f;
            fWidth = curImageRect.height();
        } else {
            fHeight = curImageRect.height() * 1.0f;
            fWidth = curImageRect.width();
        }
        float f19 = fHeight / fWidth;
        if (f19 < (getBoardRect().width() * 1.0f) / getBoardRect().height()) {
            getBoardRect().width();
            fWidth2 = getBoardRect().height();
        } else {
            getBoardRect().height();
            fWidth2 = getBoardRect().width() / f19;
        }
        if (f18 == 0.0f) {
            f17 = fWidth2 * 1.0f;
            fWidth3 = curImageRect.height();
        } else {
            f17 = fWidth2 * 1.0f;
            fWidth3 = curImageRect.width();
        }
        float f26 = iCenterX2;
        float f27 = boardRectCenterY;
        d dVar = new d(this, f17 / fWidth3, f26, f27, iCenterX, iCenterY, f16, z16);
        dVar.f379534i = eVar;
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scale", 0.0f, 166.0f), PropertyValuesHolder.ofFloat("deltaX", 0.0f, f26), PropertyValuesHolder.ofFloat("deltaY", 0.0f, f27), PropertyValuesHolder.ofFloat("rotation", 0.0f, f16));
        dVar.f379528c = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new b(dVar));
        dVar.f379528c.addListener(new c(dVar));
        dVar.f379528c.setInterpolator(new LinearInterpolator());
        dVar.f379528c.setDuration(166L);
        dVar.f379528c.start();
    }

    public float c(Matrix matrix) {
        float[] fArr = this.E;
        matrix.getValues(fArr);
        double d16 = fArr[1];
        matrix.getValues(fArr);
        return Math.round(Math.atan2(d16, fArr[0]) * 57.29577951308232d);
    }

    public float d(Matrix matrix) {
        float[] fArr = this.E;
        matrix.getValues(fArr);
        float f16 = fArr[3];
        matrix.getValues(fArr);
        float f17 = fArr[0];
        return (float) Math.sqrt((f17 * f17) + (f16 * f16));
    }

    public abstract boolean e();

    public boolean f() {
        return false;
    }

    public void g(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f379549t = motionEvent.getX();
            this.f379550u = motionEvent.getY();
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.f379549t) >= 3.0f || Math.abs(motionEvent.getY() - this.f379550u) >= 3.0f) {
                    this.D = true;
                    removeCallbacks(this.f379548s);
                    if (((n) getPresenter()).f339129a.f352475w) {
                        ((n) getPresenter()).f339129a.setFooterVisible(false);
                        ((n) getPresenter()).f339129a.setActionBarVisible(false);
                    }
                }
                this.f379549t = motionEvent.getX();
                this.f379550u = motionEvent.getY();
                return;
            }
            return;
        }
        removeCallbacks(this.f379548s);
        long j16 = this.D ? 700L : 0L;
        gk.a aVarM = ((n) getPresenter()).f().m();
        if (aVarM == gk.a.EMOJI_AND_TEXT || aVarM == gk.a.STICKER) {
            ((n) getPresenter()).f339129a.c(true);
            if (((n) getPresenter()).f339129a.f352475w) {
                ((n) getPresenter()).f339129a.setFooterVisible(false);
                ((n) getPresenter()).f339129a.setActionBarVisible(false);
            } else {
                s65.h hVar = ((n) getPresenter()).f339129a;
                ChatFooterPanel chatFooterPanel = hVar.f352468p;
                if (!(chatFooterPanel != null && (chatFooterPanel.getVisibility() == 0 || hVar.getTextEditView().getVisibility() == 0))) {
                    ((n) getPresenter()).f339129a.setFooterVisible(true);
                    ((n) getPresenter()).f339129a.setActionBarVisible(true);
                }
            }
            x65.c baseFooterView = ((n) getPresenter()).f339129a.getBaseFooterView();
            baseFooterView.f421163r = baseFooterView.f421164s;
            baseFooterView.requestLayout();
            baseFooterView.invalidate();
        } else {
            a aVar = new a(this);
            this.f379548s = aVar;
            postDelayed(aVar, j16);
        }
        this.D = false;
    }

    public Rect getAliveRect() {
        return this.f379540h;
    }

    public Rect getBoardRect() {
        if (this.f379541i == null) {
            this.f379541i = new Rect();
        }
        return this.f379541i;
    }

    public int getBoardRectCenterY() {
        if (this.f379555z == -1 || this.B) {
            return this.f379541i.centerY();
        }
        if (this.A == -1) {
            RectF curValidImageRect = getCurValidImageRect();
            this.A = (int) (((curValidImageRect.bottom - curValidImageRect.top) / 2.0f) + this.f379555z);
        }
        return this.A;
    }

    public RectF getCurImageRect() {
        RectF rectF = new RectF(getRawImageRect());
        this.f379537e.mapRect(rectF);
        return rectF;
    }

    public float getCurScale() {
        return d(this.f379537e);
    }

    public RectF getCurValidImageRect() {
        RectF rectF = new RectF(getValidImageRect());
        this.f379537e.mapRect(rectF);
        return rectF;
    }

    public Rect getFinalGenerateBitmapOutputRect() {
        return this.C;
    }

    public Rect getImageBitmapRect() {
        return this.f379544o;
    }

    public float getInitScale() {
        if (e()) {
            return this.f379551v;
        }
        return 1.0f;
    }

    public Matrix getMainMatrix() {
        return this.f379537e;
    }

    public float getMaxScale() {
        return this.f379552w;
    }

    public float getMinScale() {
        return this.f379553x;
    }

    public q getPresenter() {
        return this.f379547r;
    }

    public Rect getRawBoardRect() {
        return this.f379543n;
    }

    public Rect getRawImageRect() {
        return this.f379542m;
    }

    public Rect getRawLayoutRect() {
        if (this.f379546q == null) {
            this.f379546q = ((n) getPresenter()).f339130b.f383240i;
        }
        return this.f379546q;
    }

    public Rect getValidImageRect() {
        Rect rect = this.f379545p;
        return rect != null ? rect : this.f379542m;
    }

    public void h(MotionEvent motionEvent) {
    }

    public void i() {
        q qVar = this.f379547r;
        if (qVar != null) {
            this.A = -1;
            n nVar = (n) qVar;
            n9 n9Var = nVar.f339130b;
            this.f379555z = n9Var.f383243l;
            F = n9Var.f383244m;
            Bitmap bitmap = nVar.f339134f;
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Rect rect = this.f379542m;
                rect.set(0, 0, width, height);
                this.f379540h.set(rect);
                this.f379544o.set(rect);
            }
            if (nVar.f339151w) {
                this.f379537e.reset();
                a();
            }
        }
    }

    public void j(Rect rect) {
        this.f379542m.set(rect);
        this.f379540h.set(rect);
        m2.j("MicroMsg.BaseBoardView", "[resetImageRect] rect %s", rect.flattenToString());
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        m2.j("changelcai", "[onLayout] %s=%s=%s=%s=%s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        if (z16) {
            this.f379541i.set(i16, i17, i18, i19);
            this.f379543n.set(this.f379541i);
        }
        n nVar = (n) getPresenter();
        m2.j("MicroMsg.DrawingPresenter", "[onLayout],%s", Boolean.valueOf(nVar.f339151w));
        nVar.c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (((n) getPresenter()).m()) {
            g(motionEvent);
        }
        if (((n) getPresenter()).u(motionEvent) || !e()) {
            return true;
        }
        if (!((n) getPresenter()).f339136h) {
            return false;
        }
        h(motionEvent);
        return true;
    }

    public void setFinalGenerateBitmapOutputRect(Rect rect) {
        this.C = rect;
    }

    public void setForceMatrix(Matrix matrix) {
        this.f379539g = matrix;
    }

    public void setInitScale(float f16) {
        this.f379551v = f16;
    }

    public void setOneFingerMoveEnable(boolean z16) {
        this.f379554y = z16;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        this.f379536d = scaleType;
    }

    public void setTouchEnable(boolean z16) {
    }

    public void setValidImageRect(Rect rect) {
        this.f379545p = rect;
    }
}
